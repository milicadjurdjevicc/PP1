package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;

import rs.ac.bg.etf.pp1.ast.AbstractClassDecl;
import rs.ac.bg.etf.pp1.ast.AccessDesignator;
import rs.ac.bg.etf.pp1.ast.ActParsList;
import rs.ac.bg.etf.pp1.ast.AddOp;
import rs.ac.bg.etf.pp1.ast.AddOperation;
import rs.ac.bg.etf.pp1.ast.ArrayAccessDesignator;
import rs.ac.bg.etf.pp1.ast.AssignAction;
import rs.ac.bg.etf.pp1.ast.BoolConst;
import rs.ac.bg.etf.pp1.ast.BoolFactor;
import rs.ac.bg.etf.pp1.ast.BreakStatement;
import rs.ac.bg.etf.pp1.ast.CaseConstant;
import rs.ac.bg.etf.pp1.ast.CaseStart;
import rs.ac.bg.etf.pp1.ast.CaseStatement;
import rs.ac.bg.etf.pp1.ast.CharConst;
import rs.ac.bg.etf.pp1.ast.CharFactor;
import rs.ac.bg.etf.pp1.ast.ClassDecl;
import rs.ac.bg.etf.pp1.ast.Colon;
import rs.ac.bg.etf.pp1.ast.ContinueStatement;
import rs.ac.bg.etf.pp1.ast.DDesignator;
import rs.ac.bg.etf.pp1.ast.DecrementAction;
import rs.ac.bg.etf.pp1.ast.Designator;
import rs.ac.bg.etf.pp1.ast.DivOp;
import rs.ac.bg.etf.pp1.ast.ElseStart;
import rs.ac.bg.etf.pp1.ast.EndCondition;
import rs.ac.bg.etf.pp1.ast.EqualOp;
import rs.ac.bg.etf.pp1.ast.ExprReturnStatement;
import rs.ac.bg.etf.pp1.ast.ForActionStmt;
import rs.ac.bg.etf.pp1.ast.ForCond;
import rs.ac.bg.etf.pp1.ast.ForInitializerStmt;
import rs.ac.bg.etf.pp1.ast.ForStatement;
import rs.ac.bg.etf.pp1.ast.FunctionCallAction;
import rs.ac.bg.etf.pp1.ast.FunctionFactor;
import rs.ac.bg.etf.pp1.ast.GreaterOp;
import rs.ac.bg.etf.pp1.ast.IdentDesignator;
import rs.ac.bg.etf.pp1.ast.IfElseStatement;
import rs.ac.bg.etf.pp1.ast.IfStart;
import rs.ac.bg.etf.pp1.ast.IncrementAciton;
import rs.ac.bg.etf.pp1.ast.LDesignator;
import rs.ac.bg.etf.pp1.ast.LengthDesignator;
import rs.ac.bg.etf.pp1.ast.LessEqualOp;
import rs.ac.bg.etf.pp1.ast.LessOp;
import rs.ac.bg.etf.pp1.ast.Lparen;
import rs.ac.bg.etf.pp1.ast.MethodDecl;
import rs.ac.bg.etf.pp1.ast.MethodName;
import rs.ac.bg.etf.pp1.ast.MinusOp;
import rs.ac.bg.etf.pp1.ast.MulOp;
import rs.ac.bg.etf.pp1.ast.MulOperation;
import rs.ac.bg.etf.pp1.ast.MullOp;
import rs.ac.bg.etf.pp1.ast.MultipleFactCondition;
import rs.ac.bg.etf.pp1.ast.MultiplePrintArgument;
import rs.ac.bg.etf.pp1.ast.MultipleTermCondition;
import rs.ac.bg.etf.pp1.ast.NewArrayFactor;
import rs.ac.bg.etf.pp1.ast.NewSimpleFactor;
import rs.ac.bg.etf.pp1.ast.NoForAction;
import rs.ac.bg.etf.pp1.ast.NoForCondition;
import rs.ac.bg.etf.pp1.ast.NoForInitializer;
import rs.ac.bg.etf.pp1.ast.NotEqualOp;
import rs.ac.bg.etf.pp1.ast.NumConst;
import rs.ac.bg.etf.pp1.ast.NumFactor;
import rs.ac.bg.etf.pp1.ast.OneActualPar;
import rs.ac.bg.etf.pp1.ast.OnlyIfStatement;
import rs.ac.bg.etf.pp1.ast.OrOp;
import rs.ac.bg.etf.pp1.ast.PrintStatement;
import rs.ac.bg.etf.pp1.ast.Question;
import rs.ac.bg.etf.pp1.ast.ReadStatement;
import rs.ac.bg.etf.pp1.ast.RelOp;
import rs.ac.bg.etf.pp1.ast.Rparen;
import rs.ac.bg.etf.pp1.ast.SignedTerm;
import rs.ac.bg.etf.pp1.ast.SimpleFactCondition;
import rs.ac.bg.etf.pp1.ast.SinglePrintArgument;
import rs.ac.bg.etf.pp1.ast.SingleTermCondition;
import rs.ac.bg.etf.pp1.ast.StartParams;
import rs.ac.bg.etf.pp1.ast.SwitchStart;
import rs.ac.bg.etf.pp1.ast.SwitchStatement;
import rs.ac.bg.etf.pp1.ast.TernaryExpr;
import rs.ac.bg.etf.pp1.ast.VisitorAdaptor;
import rs.ac.bg.etf.pp1.ast.VoidReturnStatement;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;
import rs.etf.pp1.symboltable.concepts.Scope;

public class CodeGenerator extends VisitorAdaptor {

	private int mainPc = -1;
	private int nvars = 0;
	private boolean charOutput = false;

	private boolean inCondition = false;
	private Stack<Boolean> inConditionStack = new Stack<>();

	// kada and uslovi nisu ispunjeni, da se preusmere da provere dalje or uslove
	private List<Integer> pendingFalseCondition = new ArrayList<>();
	private Stack<List<Integer>> pendingFalseStack = new Stack<>();
	// u then grani se preskace else grana
	private int pendingThen = -1;
	private Stack<Integer> pendingThenStack = new Stack<>();
	// zadnji or uslov koji nisu ispunjeni da preskoce then granu
	private List<Integer> pendingTrueCondition = new ArrayList<>();
	private Stack<List<Integer>> pendingTrueStack = new Stack<>();

	// adrese na koje se skace u foru i sa kojih se skace
	private int forCondAddr = -1;
	private Stack<Integer> forCondStack = new Stack<>();
	private int forActAddr = -1;
	private Stack<Integer> forActAddrStack = new Stack<>();
	private int pendingForEnd = -1;
	private Stack<Integer> pendingForEndStack = new Stack<>();
	private int pendingForStat = -1;
	private Stack<Integer> pendingForStatStack = new Stack<>();

	// break skok koji ceka da se u njega upise
	private List<Integer> pendingBreak = new ArrayList<>();
	private Stack<List<Integer>> pendingBreakStack = new Stack<>();

	// referenca za menjanje skoka nakon case statementa
	private int lastCaseJump = -1;
	private Stack<Integer> lastCaseStack = new Stack<>();
	// adrese koje cekaju kraj switcha
	private int pendingNextCase = -1;
	private Stack<Integer> pendingNextStack = new Stack<>();

	// za pristup objektima klase
	private Obj currentField = null;

	private boolean classMethod = false;
	private Stack<Boolean> classMethodStack = new Stack<>();

	private HashMap<String, List<Integer>> pendingNewClass = new HashMap<String, List<Integer>>();

	private Obj findClassName(Struct structNode) {
		Scope progScope = Tab.currentScope;
		while (progScope.getOuter() != null)
			progScope = progScope.getOuter();
		Collection<Obj> progObj = progScope.getLocals().symbols();
		Collection<Obj> globalObjs = new ArrayList<>();
		for (Obj obj : progObj) {
			if (obj.getKind() == Obj.Prog)
				globalObjs = obj.getLocalSymbols();
		}
		for (Obj obj : globalObjs) {
			if (obj.getKind() == Obj.Type && obj.getType() == structNode) {
				return obj;
			}
		}
		return null;
	}

	private void putDesignator(Designator designator) {
		if (designator instanceof IdentDesignator) {
			if (designator.obj.getType().getKind() == Struct.Class) {
				// ovde pronadji objekat koji opisuje klasu kao tip

			}
			if (designator.obj.getKind() == Obj.Meth) {

			} else {
				Code.load(designator.obj);
			}
		} else if (designator instanceof ArrayAccessDesignator) {
			// ident je vec stavljlen na stek kad se on redukovao u designator
			// expr je isto vec stavljen
			// sada treba samo da se pozove pristup nizu, ali argumentima promeni redosled

			// moras da proveris za tip niza
			if (designator.obj.getType().getKind() == Struct.Char) {
				Code.put(Code.baload);
			} else {
				Code.put(Code.aload);
			}
		} else if (designator instanceof AccessDesignator) {
			if (designator.obj.getKind() == Obj.Fld) {
				Code.put(Code.getfield);
				Code.put2(currentField.getAdr());
				currentField = null;
			}
		}
	}

	private void storeDesignator(Designator designator) {
		if (designator instanceof IdentDesignator) {
			Code.store(designator.obj);
		} else if (designator instanceof ArrayAccessDesignator) {
			if (designator.obj.getType().getKind() == Struct.Char) {
				Code.put(Code.bastore);
			} else {
				Code.put(Code.astore);
			}
		} else if (designator instanceof AccessDesignator) {
			// proveri sta je na steku i kojim redom, pa pozovi funkciju za putfield
			// trebalo bi da je na steku klasa, pa vrednost, a field je sacuvano ovde u
			// klasi
			Code.put(Code.putfield);
			Code.put2(currentField.getAdr());
			currentField = null;
		}
	}

	public void init(int nvars) {

		this.nvars = nvars;
		// ubaci kod za len, chr i ord
		// oni postoje u tabu

		// len
		int lenPc = Code.pc;
		Code.put(Code.enter);
		Code.put(1);
		Code.put(1);
		Code.put(Code.load_n);
		Code.put(Code.arraylength);
		Code.put(Code.exit);
		Code.put(Code.return_);
		Tab.lenObj.setAdr(lenPc);

		// ord
		int ordPc = Code.pc;
		Code.put(Code.enter);
		Code.put(1);
		Code.put(1);
		Code.put(Code.load_n);
		Code.put(Code.exit);
		Code.put(Code.return_);
		Tab.ordObj.setAdr(ordPc);

		// chr
		int chrPc = Code.pc;
		Code.put(Code.enter);
		Code.put(1);
		Code.put(1);
		Code.put(Code.load_n);
		Code.put(Code.exit);
		Code.put(Code.return_);
		Tab.chrObj.setAdr(chrPc);

	}

	public int getMainPc() {
		return mainPc;
	}

	public int getNvars() {
		return nvars;
	}

	public void visit(MethodName methodName) {
		if (methodName.obj.getFpPos() != SemanticAnalyzer.ABSTRACT) {
			if ("main".equalsIgnoreCase(methodName.getMethName())) {
				mainPc = Code.pc;
				// ovde dohvati sve klase i popuni tvf, pa tek onda radi ostalo
				Scope globalScope = Tab.currentScope;
				while (globalScope.getOuter() != null)
					globalScope = globalScope.getOuter();
				Collection<Obj> globalObjs = globalScope.getLocals().symbols();
				Collection<Obj> all = new ArrayList<>();
				// ovde ce da stoji vec izbrojano koliko ima globalnih promenljivih (izbrojano u
				// semantic analyzer)
				int dataSP = nvars;
				for (Obj obj : globalObjs) {
					if (obj.getKind() == Obj.Prog)
						all = obj.getLocalSymbols();
				}
				for (Obj clas : all) {
					if (clas.getKind() != Obj.Type || clas.getType().getKind() != Struct.Class)
						continue;
					// kazi preko adr polja gde jde tvf
					clas.setAdr(dataSP);
					// sada dohvati sve metode te klase
					Collection<Obj> methods = clas.getType().getMembers();
					for (Obj m : methods) {
						if (m.getKind() != Obj.Meth)
							continue;
						// dohvati ime metode i radi loadConst i putStatic za svako slovo
						String name = m.getName();
						for (int i = 0; i < name.length(); i++) {
							Code.loadConst(name.charAt(i));
							Code.put(Code.putstatic);
							Code.put2(dataSP++);
						}
						// onda stavi -1
						Code.loadConst(-1);
						Code.put(Code.putstatic);
						Code.put2(dataSP++);
						// i na kraju stavi adresu metode
						Code.loadConst(m.getAdr());
						Code.put(Code.putstatic);
						Code.put2(dataSP++);
					}
					List<Integer> pendingClass = pendingNewClass.get(clas.getName());
					while (pendingClass!=null && !pendingClass.isEmpty()) {
						int pc = Code.pc;
						Code.pc = pendingClass.remove(0);
						Code.put4(clas.getAdr());
						Code.pc = pc;
					}
				}
				Code.loadConst(-2);
				Code.put(Code.putstatic);
				Code.put2(dataSP++);
				nvars = dataSP;
			}
			methodName.obj.setAdr(Code.pc);

			// Generate the entry
			Code.put(Code.enter);
			Code.put(methodName.obj.getLevel());
			Code.put(methodName.obj.getLocalSymbols().size());
		}

	}

	public void visit(VoidReturnStatement statement) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}

	public void visit(MethodDecl methodDecl) {
		if (methodDecl.obj.getType().getKind() == Struct.None) {
			Code.put(Code.exit);
			Code.put(Code.return_);
		} else {
			Code.put(Code.trap);
			Code.put(1);
		}
	}

	public void visit(ExprReturnStatement statement) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}

	public void visit(NumConst constant) {
		Code.loadConst(constant.getNumConstVal());
	}

	public void visit(CharConst constant) {
		Code.loadConst(constant.getCharConstVal());
	}

	public void visit(BoolConst constant) {
		Code.loadConst(constant.getBoolConstVal() ? 1 : 0);
	}

	public void visit(NumFactor factor) {
		Code.loadConst(factor.getN1());
	}

	public void visit(CharFactor factor) {
		Code.loadConst(factor.getC1());
	}

	public void visit(BoolFactor factor) {
		Code.loadConst(factor.getB1() ? 1 : 0);
	}

	public void visit(SinglePrintArgument arg) {
		Code.loadConst(0);
		if (arg.getExpr().obj.getType().getKind() == Struct.Char) {
			charOutput = true;
		}
	}

	public void visit(MultiplePrintArgument arg) {
		Code.loadConst(arg.getN2());
		if (arg.getExpr().obj.getType().getKind() == Struct.Char) {
			charOutput = true;
		}
	}

	public void visit(PrintStatement statement) {
		if (charOutput) {
			Code.put(Code.bprint);
		} else {
			Code.put(Code.print);
		}
		charOutput = false;
	}

	// DESIGNATOR

	public void visit(IdentDesignator designator) {
		if (designator.obj.getKind() == Obj.Fld) {
			Code.put(Code.load);
			Code.put(0);
		} else if (designator.obj.getKind() == Obj.Meth && designator.obj.getFpPos() == 1) {
			Code.put(Code.load);
			Code.put(0);
		}
	}

	public void visit(AccessDesignator designator) {
		// stavi na stek ono sto je u vec ranije prepoznato u designator, ali ne sto je
		// u ident i zameni
		if (designator.getDesignator().obj.getType().getKind() != Struct.Enum) {
			putDesignator(designator.getDesignator());
			// sacuvaj designator koji je posle tacke da bi ga prosledila kao argument za
			// dohvatanje/postavljanje
			currentField = designator.obj;
		} else {
			Code.load(designator.obj);
		}
	}

	public void visit(ArrayAccessDesignator designator) {
		if (designator.getDesignator() instanceof AccessDesignator) {
			Code.put(Code.dup_x1);
			Code.put(Code.pop);
		}
		putDesignator(designator.getDesignator());
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
	}

	public void visit(DDesignator designator) {
		// sada stavi to na stek
		putDesignator(designator.getDesignator());
	}

	public void visit(LDesignator designator) {
	}

	public void visit(AssignAction statement) {
		// expr na desnoj strani je vec na steku
		// sada ti samo stavi store za levu stranu
		storeDesignator(statement.getLDesignator().getDesignator());
	}

	public void visit(AddOperation expression) {
		AddOp operation = expression.getAddOp();
		if (operation instanceof MinusOp) {
			Code.put(Code.sub);
		} else {
			Code.put(Code.add);
		}
	}

	public void visit(MulOperation expression) {
		MulOp operation = expression.getMulOp();
		if (operation instanceof MullOp) {
			Code.put(Code.mul);
		} else if (operation instanceof DivOp) {
			Code.put(Code.div);
		} else {
			Code.put(Code.rem);
		}
	}

	public void visit(SignedTerm expression) {
		Code.loadConst(-1);
		Code.put(Code.mul);
	}

	public void visit(ReadStatement statement) {
		// prvo procitaj, pa onda to smesti u tvoj LDesignator
		if (statement.getLDesignator().getDesignator().obj.getType().getKind() == Struct.Char) {
			Code.put(Code.bread);
		} else {
			Code.put(Code.read);
		}
		storeDesignator(statement.getLDesignator().getDesignator());
	}

	public void visit(NewArrayFactor factor) {
		// proveri type da li je char
		// stavi na stek broj u zagradama, pa pozovi newarray sa odgovarajucim b
		int b = factor.getType().struct.getKind() != Struct.Char ? 1 : 0;
		Code.put(Code.newarray);
		Code.put(b);
	}

	public void visit(NewSimpleFactor factor) {
		// stavi na stek velicinu koliko klasi treba
		int size = factor.getType().struct.getNumberOfFields() * 4;
		Code.put(Code.new_);
		Code.put2(size);
		// sada dodaj adresu iz klase koja ti treba
		Code.put(Code.dup);
		Obj clas = findClassName(factor.getType().struct);
		Code.put(Code.const_);
		if (clas.getAdr() == 0) {
			if (pendingNewClass.containsKey(clas.getName())) {
				List<Integer> c = pendingNewClass.get(clas.getName());
				c.add(Code.pc);
				pendingNewClass.put(clas.getName(), c);
			}
			else {
				List<Integer> c = new ArrayList<>();
				c.add(Code.pc);
				pendingNewClass.put(clas.getName(), c);
			}
		}
		Code.put4(clas.getAdr());
		Code.put(Code.putfield);
		Code.put2(0);
	}

	public void visit(LengthDesignator designator) {
		putDesignator(designator.getDesignator());
		Code.put(Code.arraylength);
	}

	public void visit(FunctionFactor factor) {
		// sracunak razliku
		// argumenti su vec na steku, samo pozovi funkciju
		if (factor.getDDesignator().getDesignator().obj.getFpPos() > 0) {
			// stavi na stek adresu tvf klase
			Code.put(Code.getfield);
			Code.put2(0);
			// sada stavi u kod invokevirtual i slovo po slovo metode
			Code.put(Code.invokevirtual);
			String methodName = factor.getDDesignator().obj.getName();
			for (int i = 0; i < methodName.length(); i++) {
				Code.put4(methodName.charAt(i));
			}
			Code.put4(-1);
			classMethod = classMethodStack.pop();
		} else {
			Code.put(Code.call);
			int diff = factor.getDDesignator().obj.getAdr() - Code.pc + 1;
			Code.put2(diff);
		}
	}

	public void visit(FunctionCallAction statement) {
		if (statement.getDDesignator().getDesignator().obj.getFpPos() > 0) {
			// stavi na stek adresu tvf klase
			Code.put(Code.getfield);
			Code.put2(0);
			// sada stavi u kod invokevirtual i slovo po slovo metode
			Code.put(Code.invokevirtual);
			String methodName = statement.getDDesignator().obj.getName();
			for (int i = 0; i < methodName.length(); i++) {
				Code.put4(methodName.charAt(i));
			}
			Code.put4(-1);
			classMethod = classMethodStack.pop();
		} else {
			Code.put(Code.call);
			int diff = statement.getDDesignator().obj.getAdr() - Code.pc + 1;
			Code.put2(diff);
		}
	}

	public void visit(IncrementAciton ia) {

		if (ia.getLDesignator().obj.getKind() == Obj.Elem) {
			Code.put(Code.dup2);
			Code.put(Code.aload);
		} else if (ia.getLDesignator().obj.getKind() == Obj.Fld) {
			Code.put(Code.dup);
			Code.put(Code.getfield);
			Code.put2(currentField.getAdr());
		} else {
			Code.load(ia.getLDesignator().obj);
		}
		Code.loadConst(1);
		Code.put(Code.add);
		storeDesignator(ia.getLDesignator().getDesignator());
	}

	public void visit(DecrementAction da) {
		if (da.getLDesignator().obj.getKind() == Obj.Elem) {
			Code.put(Code.dup2);
			Code.put(Code.aload);
		} else if (da.getLDesignator().obj.getKind() == Obj.Fld) {
			Code.put(Code.dup);
			Code.put(Code.getfield);
			Code.put2(currentField.getAdr());
		} else {
			Code.load(da.getLDesignator().obj);
		}
		Code.loadConst(1);
		Code.put(Code.sub);
		storeDesignator(da.getLDesignator().getDesignator());
	}

	// CONDITION

	public void visit(SimpleFactCondition condition) {
		// dohvati da li je tacan ili ne i kazi da li da skace
		// ako je expr trebalo bi da je vec na steku, videcemo da li ce biti ovako
		if (!inCondition) {
			inCondition = true;
			pendingTrueStack.push(pendingTrueCondition);
			pendingFalseStack.push(pendingFalseCondition);
			pendingThenStack.push(pendingThen);
			pendingTrueCondition = new ArrayList<>();
			pendingFalseCondition = new ArrayList<>();
			pendingThen = -1;
		}
		Code.loadConst(1);
		Code.putFalseJump(Code.eq, 0);
		pendingFalseCondition.add(Code.pc - 2);
	}

	public void visit(MultipleFactCondition condition) {
		// expr su vec na steku, samo da dohvatim relop i da vidim kakav skok da napisem
		if (!inCondition) {
			inCondition = true;
			pendingTrueStack.push(pendingTrueCondition);
			pendingFalseStack.push(pendingFalseCondition);
			pendingThenStack.push(pendingThen);
			pendingTrueCondition = new ArrayList<>();
			pendingFalseCondition = new ArrayList<>();
			pendingThen = -1;
		}
		RelOp op = condition.getRelOp();
		if (op instanceof EqualOp) {
			Code.putFalseJump(Code.eq, 0);
		} else if (op instanceof NotEqualOp) {
			Code.putFalseJump(Code.ne, 0);
		} else if (op instanceof LessOp) {
			Code.putFalseJump(Code.lt, 0);
		} else if (op instanceof LessEqualOp) {
			Code.putFalseJump(Code.le, 0);
		} else if (op instanceof GreaterOp) {
			Code.putFalseJump(Code.gt, 0);
		} else {
			Code.putFalseJump(Code.ge, 0);
		}
		pendingFalseCondition.add(Code.pc - 2);
	}

	public void visit(OrOp or) {
		Code.putJump(0);
		pendingTrueCondition.add(Code.pc - 2);
		// svima koji su u pendingFalse kazi da skoce na trenutnu adresu
		while (!pendingFalseCondition.isEmpty()) {
			int addr = pendingFalseCondition.remove(0);
			Code.fixup(addr);
		}
	}

	public void visit(SingleTermCondition condition) {
		while (!pendingTrueCondition.isEmpty()) {
			int addr = pendingTrueCondition.remove(0);
			Code.fixup(addr);
		}
	}

	public void visit(MultipleTermCondition condition) {
		while (!pendingTrueCondition.isEmpty()) {
			int addr = pendingTrueCondition.remove(0);
			Code.fixup(addr);
		}
	}

	public void visit(EndCondition condition) {
		inCondition = false;
	}

	// IF-ELSE

	public void visit(IfStart ifstart) {
		// stavi pendingThen na stek, za slucaj da je ovo ugnezdeno
		inCondition = true;
		pendingTrueStack.push(pendingTrueCondition);
		pendingFalseStack.push(pendingFalseCondition);
		pendingThenStack.push(pendingThen);
		pendingTrueCondition = new ArrayList<>();
		pendingFalseCondition = new ArrayList<>();
		pendingThen = -1;
	}

	public void visit(OnlyIfStatement statement) {
		while (!pendingFalseCondition.isEmpty()) {
			Code.fixup(pendingFalseCondition.remove(0));
		}
		pendingTrueCondition = pendingTrueStack.pop();
		pendingFalseCondition = pendingFalseStack.pop();
		pendingThen = pendingThenStack.pop();
	}

	public void visit(ElseStart elseStart) {
		Code.putJump(0);
		pendingThen = Code.pc - 2;
		while (!pendingFalseCondition.isEmpty()) {
			Code.fixup(pendingFalseCondition.remove(0));
		}
		// sada stavi ovde skok da then grana preskoci else

	}

	public void visit(IfElseStatement statement) {
		if (pendingThen > 0)
			Code.fixup(pendingThen);
		pendingTrueCondition = pendingTrueStack.pop();
		pendingFalseCondition = pendingFalseStack.pop();
		pendingThen = pendingThenStack.pop();
	}

	// TERNARY

	public void visit(Lparen lp) {
		inConditionStack.push(inCondition);
		inCondition = false;
	}

	public void visit(Rparen rp) {
		inCondition = inConditionStack.pop();
	}

	public void visit(Question question) {
		while (!pendingTrueCondition.isEmpty()) {
			Code.fixup(pendingTrueCondition.remove(0));
		}
		inCondition = false;
	}

	public void visit(Colon colon) {
		Code.putJump(0);
		while (!pendingFalseCondition.isEmpty()) {
			Code.fixup(pendingFalseCondition.remove(0));
		}
		pendingThen = Code.pc - 2;
	}

	public void visit(TernaryExpr expression) {
		if (pendingThen > 0)
			Code.fixup(pendingThen);
		pendingTrueCondition = pendingTrueStack.pop();
		pendingFalseCondition = pendingFalseStack.pop();
		pendingThen = pendingThenStack.pop();
	}

	// FOR

	public void visit(ForInitializerStmt forInit) {
		// zapamti adresu zbog skoka na uslove
		// ali prvo otvori novo na steku
		forActAddrStack.push(forActAddr);
		forCondStack.push(forCondAddr);
		pendingForEndStack.push(pendingForEnd);
		pendingForStatStack.push(pendingForStat);
		pendingBreakStack.push(pendingBreak);
		forActAddr = -1;
		forCondAddr = Code.pc;
		pendingForEnd = -1;
		pendingForStat = -1;
		pendingBreak = new ArrayList<>();
	}

	public void visit(NoForInitializer forInit) {
		forActAddrStack.push(forActAddr);
		forCondStack.push(forCondAddr);
		pendingForEndStack.push(pendingForEnd);
		pendingForStatStack.push(pendingForStat);
		pendingBreakStack.push(pendingBreak);
		forActAddr = -1;
		forCondAddr = Code.pc;
		pendingForEnd = -1;
		pendingForStat = -1;
		pendingBreak = new ArrayList<>();
	}

	public void visit(ForCond condition) {
		inCondition = false;
		Code.putJump(0);
		pendingForStat = Code.pc - 2;
		forActAddr = Code.pc;
	}

	public void visit(NoForCondition condition) {
		// ovde sredi fleg i stekoev za if
		pendingTrueStack.push(pendingTrueCondition);
		pendingFalseStack.push(pendingFalseCondition);
		pendingThenStack.push(pendingThen);
		pendingTrueCondition = new ArrayList<>();
		pendingFalseCondition = new ArrayList<>();
		pendingThen = -1;

		Code.putJump(0);
		pendingForStat = Code.pc - 2;
		forActAddr = Code.pc;
	}

	public void visit(ForActionStmt statement) {
		// stavi skok na uslove
		Code.putJump(forCondAddr);
		if (pendingForStat > 0)
			Code.fixup(pendingForStat);
	}

	public void visit(NoForAction statement) {
		Code.putJump(forCondAddr);
		if (pendingForStat > 0)
			Code.fixup(pendingForStat);
	}

	public void visit(ForStatement statement) {
		// dodaj jump na actions
		// popuni jumpove koji cekaju kraj fora
		// skini posle toga sa stekova sve
		Code.putJump(forActAddr);
		if (pendingForEnd > 0)
			Code.fixup(pendingForEnd);

		while (!pendingBreak.isEmpty()) {
			Code.fixup(pendingBreak.remove(0));
		}

		pendingForEnd = pendingForEndStack.pop();
		pendingForStat = pendingForStatStack.pop();
		forActAddr = forActAddrStack.pop();
		forCondAddr = forCondStack.pop();
		pendingBreak = pendingBreakStack.pop();

		// mora i false condition da se prodje
		// pa onda i da se popuje sve sa if stekova
		while (!pendingFalseCondition.isEmpty()) {
			Code.fixup(pendingFalseCondition.remove(0));
		}

		pendingTrueCondition = pendingTrueStack.pop();
		pendingFalseCondition = pendingFalseStack.pop();
		pendingThen = pendingThenStack.pop();
	}

	// CONTINUE
	public void visit(ContinueStatement statement) {
		Code.putJump(forActAddr);
	}

	// BREAK
	public void visit(BreakStatement statement) {
		Code.putJump(0);
		pendingBreak.add(Code.pc - 2);
	}

	// SWITCH

	public void visit(SwitchStart switchStart) {
		pendingNextStack.push(pendingNextCase);
		lastCaseStack.push(lastCaseJump);
		pendingBreakStack.push(pendingBreak);

		pendingBreak = new ArrayList<>();
		pendingNextCase = -1;
		lastCaseJump = -1;
	}

	public void visit(CaseStart caseStart) {
		// na vrhu steka je expr iz switcha, uradi dup i posle uporedi sa numconstant
		Code.put(Code.dup);
	}

	public void visit(CaseConstant caseConstant) {
		Code.put(Code.const_);
		Code.put4(caseConstant.getN2());
		Code.putFalseJump(Code.eq, 0);
		// ne dodaje se ovde, dodaje se da skoci na sledecu proveru
		pendingNextCase = Code.pc - 2;
		if (lastCaseJump > 0)
			Code.fixup(lastCaseJump);
	}

	public void visit(CaseStatement statement) {
		// tretiraj ga kao da je zadnji statementlist, trebad a skoci na odmah sledecu
		// instrukciju
		Code.putJump(0);
		lastCaseJump = Code.pc - 2;
		if (pendingNextCase > 0)
			Code.fixup(pendingNextCase);
	}

	public void visit(SwitchStatement statement) {
		// uradi jedan pop
		// povezi skokove gde treba
		if (pendingNextCase > 0)
			Code.fixup(pendingNextCase);
		if (lastCaseJump > 0) {
			// promeni da skace odmah ispod
			Code.fixup(lastCaseJump);
		}
		while (!pendingBreak.isEmpty()) {
			Code.fixup(pendingBreak.remove(0));
		}
		Code.put(Code.pop);

		// i vrati strukture sa steka
		pendingNextCase = pendingNextStack.pop();
		lastCaseJump = lastCaseStack.pop();
		pendingBreak = pendingBreakStack.pop();
	}

	// KLASE

	public void visit(ClassDecl classDecl) {
		// prodji kroz sve metode i ako im je pc = 0, nadji nadklasu i prekopiraj pc
		Struct parent = classDecl.getClassName().obj.getType().getElemType();
		if (parent != null) {
			Collection<Obj> parent_symbols = parent.getMembers();
			Collection<Obj> symbols = classDecl.getClassName().obj.getType().getMembers();
			for (Obj m : symbols) {
				if (m.getKind() != Obj.Meth)
					continue;
				if (m.getAdr() > 0)
					continue;
				// sada nadji u parent_symbols onu sa istim imenom i postavi adresu
				for (Obj p : parent_symbols) {
					if (p.getKind() != Obj.Meth)
						continue;
					if (p.getName().equals(m.getName())) {
						m.setAdr(p.getAdr());
					}
				}
			}
		}
	}

	public void visit(AbstractClassDecl classDecl) {
		Struct parent = classDecl.getAbstractClassName().getClassName().obj.getType().getElemType();
		if (parent == null)
			return;
		Collection<Obj> parent_symbols = parent.getMembers();
		Collection<Obj> symbols = classDecl.getAbstractClassName().getClassName().obj.getType().getMembers();
		for (Obj m : symbols) {
			if (m.getKind() != Obj.Meth)
				continue;
			if (m.getAdr() > 0)
				continue;
			// sada nadji u parent_symbols onu sa istim imenom i postavi adresu
			for (Obj p : parent_symbols) {
				if (p.getKind() != Obj.Meth)
					continue;
				if (p.getName().equals(m.getName())) {
					m.setAdr(p.getAdr());
				}
			}
		}
	}

	public void visit(StartParams startParams) {
		if (startParams.getParent() instanceof FunctionFactor) {
			FunctionFactor factorParent = (FunctionFactor) startParams.getParent();
			if (factorParent.getDDesignator().getDesignator().obj.getFpPos() > 0) {
				Code.put(Code.dup);
				classMethodStack.push(classMethod);
				classMethod = true;
			}
		} else {
			FunctionCallAction statementParent = (FunctionCallAction) startParams.getParent();
			if (statementParent.getDDesignator().getDesignator().obj.getFpPos() > 0) {
				Code.put(Code.dup);
				classMethodStack.push(classMethod);
				classMethod = true;
			}
		}
	}

	public void visit(OneActualPar par) {
		if (classMethod) {
			Code.put(Code.dup_x1);
			Code.put(Code.pop);
		}
	}

	public void visit(ActParsList par) {
		if (classMethod) {
			Code.put(Code.dup_x1);
			Code.put(Code.pop);
		}
	}

}
