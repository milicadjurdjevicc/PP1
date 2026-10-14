package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Stack;

import org.apache.log4j.Logger;

import rs.ac.bg.etf.pp1.ast.Abstract;
import rs.ac.bg.etf.pp1.ast.AbstractClassDecl;
import rs.ac.bg.etf.pp1.ast.AbstractClassName;
import rs.ac.bg.etf.pp1.ast.AbstractMethodDecl;
import rs.ac.bg.etf.pp1.ast.AbstractMethodName;
import rs.ac.bg.etf.pp1.ast.AccessDesignator;
import rs.ac.bg.etf.pp1.ast.ActParsList;
import rs.ac.bg.etf.pp1.ast.ActualParams;
import rs.ac.bg.etf.pp1.ast.AddOperation;
import rs.ac.bg.etf.pp1.ast.ArrayAccessDesignator;
import rs.ac.bg.etf.pp1.ast.ArrayVariable;
import rs.ac.bg.etf.pp1.ast.AssignAction;
import rs.ac.bg.etf.pp1.ast.AssignEnum;
import rs.ac.bg.etf.pp1.ast.BoolConst;
import rs.ac.bg.etf.pp1.ast.BoolFactor;
import rs.ac.bg.etf.pp1.ast.BreakStatement;
import rs.ac.bg.etf.pp1.ast.CaseStatement;
import rs.ac.bg.etf.pp1.ast.CharConst;
import rs.ac.bg.etf.pp1.ast.CharFactor;
import rs.ac.bg.etf.pp1.ast.ClassDecl;
import rs.ac.bg.etf.pp1.ast.ClassFlds;
import rs.ac.bg.etf.pp1.ast.ConstDecl;
import rs.ac.bg.etf.pp1.ast.Constant;
import rs.ac.bg.etf.pp1.ast.ContinueStatement;
import rs.ac.bg.etf.pp1.ast.DDesignator;
import rs.ac.bg.etf.pp1.ast.DecrementAction;
import rs.ac.bg.etf.pp1.ast.DerivedClassName;
import rs.ac.bg.etf.pp1.ast.DesignatorFact;
import rs.ac.bg.etf.pp1.ast.EnumDecl;
import rs.ac.bg.etf.pp1.ast.EnumName;
import rs.ac.bg.etf.pp1.ast.EqualOp;
import rs.ac.bg.etf.pp1.ast.ExprFactor;
import rs.ac.bg.etf.pp1.ast.ExprReturnStatement;
import rs.ac.bg.etf.pp1.ast.ForCond;
import rs.ac.bg.etf.pp1.ast.ForStart;
import rs.ac.bg.etf.pp1.ast.ForStatement;
import rs.ac.bg.etf.pp1.ast.FormPar;
import rs.ac.bg.etf.pp1.ast.FormalParsList;
import rs.ac.bg.etf.pp1.ast.FunctionCallAction;
import rs.ac.bg.etf.pp1.ast.FunctionFactor;
import rs.ac.bg.etf.pp1.ast.IdentDesignator;
import rs.ac.bg.etf.pp1.ast.IncrementAciton;
import rs.ac.bg.etf.pp1.ast.LDesignator;
import rs.ac.bg.etf.pp1.ast.LengthDesignator;
import rs.ac.bg.etf.pp1.ast.MethodDecl;
import rs.ac.bg.etf.pp1.ast.MethodName;
import rs.ac.bg.etf.pp1.ast.MulOperation;
import rs.ac.bg.etf.pp1.ast.MultipleCondition;
import rs.ac.bg.etf.pp1.ast.MultipleFactCondition;
import rs.ac.bg.etf.pp1.ast.MultipleTermCondition;
import rs.ac.bg.etf.pp1.ast.NTExpr;
import rs.ac.bg.etf.pp1.ast.NewArrayFactor;
import rs.ac.bg.etf.pp1.ast.NewSimpleFactor;
import rs.ac.bg.etf.pp1.ast.NoActualParams;
import rs.ac.bg.etf.pp1.ast.NoForCondition;
import rs.ac.bg.etf.pp1.ast.NoFormPars;
import rs.ac.bg.etf.pp1.ast.NonternaryExpr;
import rs.ac.bg.etf.pp1.ast.NotEqualOp;
import rs.ac.bg.etf.pp1.ast.NumConst;
import rs.ac.bg.etf.pp1.ast.NumFactor;
import rs.ac.bg.etf.pp1.ast.OneActualPar;
import rs.ac.bg.etf.pp1.ast.Program;
import rs.ac.bg.etf.pp1.ast.ProgramName;
import rs.ac.bg.etf.pp1.ast.ReadStatement;
import rs.ac.bg.etf.pp1.ast.SignedTerm;
import rs.ac.bg.etf.pp1.ast.SimpleClassName;
import rs.ac.bg.etf.pp1.ast.SimpleEnum;
import rs.ac.bg.etf.pp1.ast.SimpleFactCondition;
import rs.ac.bg.etf.pp1.ast.SingleCondition;
import rs.ac.bg.etf.pp1.ast.SingleFactor;
import rs.ac.bg.etf.pp1.ast.SinglePrintArgument;
import rs.ac.bg.etf.pp1.ast.SingleTerm;
import rs.ac.bg.etf.pp1.ast.SingleTermCondition;
import rs.ac.bg.etf.pp1.ast.SingleVariable;
import rs.ac.bg.etf.pp1.ast.SwitchStart;
import rs.ac.bg.etf.pp1.ast.SwitchStatement;
import rs.ac.bg.etf.pp1.ast.SyntaxNode;
import rs.ac.bg.etf.pp1.ast.TExpr;
import rs.ac.bg.etf.pp1.ast.TernaryExpr;
import rs.ac.bg.etf.pp1.ast.Type;
import rs.ac.bg.etf.pp1.ast.TypeReturn;
import rs.ac.bg.etf.pp1.ast.VarDecl;
import rs.ac.bg.etf.pp1.ast.VisitorAdaptor;
import rs.ac.bg.etf.pp1.ast.VoidReturn;
import rs.ac.bg.etf.pp1.ast.VoidReturnStatement;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Scope;
import rs.etf.pp1.symboltable.concepts.Struct;

public class SemanticAnalyzer extends VisitorAdaptor {

	private Struct boolType = null;

	// vrednosti koje metoda dobija u fppos
	public static int DEFINED = 1;
	public static int ABSTRACT = 2;
	public static int DEFINEDNOW = 3;

	public Boolean errorDetected = false;
	private int nvars;

	// parsiranje tipova
	private Obj currentType = null;
	private Struct currentReturnType = null;

	// parsiranje enuma
	private int value;
	private int nextEnumValue = 0;

	// parsiranje metoda
	private int paramNumber = 0;
	private Obj currentFunction = null;
	private Obj currentParam = null;

	// parsiranje klasa
	private Obj currentClass = null;
	private Obj currentParentClass = null;
	private boolean redefined = false;
	private int currentACMDefinition = DEFINED; // AbstractClassMethodDefinition
	private Obj inheritedMethod = null;
	private int classVarNum = 0;

	// prepoznavanje == i !=, jer ostalo ne moze na klase i nizove
	private boolean classRelOp = false;

	// parsiranje designatora
	private Obj currentDesignator = null;
	private boolean enumDecl = false;

	// parsiranje poziva funkcija
	private Stack<Integer> actParamStack = new Stack<>();
	private Stack<Obj> callingStack = new Stack<>();
	private Obj callingMethod = null;
	private int actParam = 0;

	// parsiranje kontrolnih struktura;
	private int forCount = 0;
	private int switchCount = 0;
	private Stack<List<Integer>> switchCasesStack = new Stack<>();
	private List<Integer> switchCase = null;

	Logger log = Logger.getLogger(getClass());

	public void init() {
		boolType = Tab.currentScope.findSymbol("bool").getType();
	}

	public int getNvars() {
		return nvars;
	}

	private boolean assignCompatible(Obj dst, Obj src) {
		if (src.getType().equals(dst.getType()))
			return true;
		if (dst.getType().isRefType() && src.getType() == Tab.nullType)
			return true;
		if (src.getType().getKind() == Struct.Class && dst.getType().getKind() == Struct.Class) {
			Struct temp = src.getType();
			while (temp != null && !dst.getType().equals(temp)) {
				if (dst.getType().equals(temp))
					return true;
				temp = temp.getElemType();
			}
		}
		if (src.getKind() == Obj.Var && src.getType().getKind() == Struct.Enum
				&& dst.getType().getKind() == Struct.Int) {
			// dodela int = enum
			return true;
		}
		if ((src.getKind() == Obj.Con || src.getKind() == Obj.Var) && src.getType().getKind() == Struct.Enum
				&& dst.getKind() == Obj.Var && dst.getType().getKind() == Struct.Enum
				&& dst.getName().equals(src.getName())) {
			// dodela enum = enum (ali mora da bude isto ime enuma)
			return true;
		}
		if (src.getType().getKind() == Struct.Int && dst.getKind() == Obj.Var && dst.getType().getKind() == Struct.Enum
				&& enumDecl) {
			// enum = int
			return true;
		}
		// dodela nadklasa = podklasa !!
		if (src.getType().getKind() == dst.getType().getKind() && dst.getType().getKind() == Struct.Class) {
			Struct parent = src.getType().getElemType();
			while (parent != null) {
				if (parent.equals(dst.getType()))
					return true;
				parent = parent.getElemType();
			}
		}
		enumDecl = false;
		return false;
	}

	private boolean operationCompatible(Obj obj) {
		if (obj.getType().getKind() == Struct.Int)
			return true;
		if (enumDecl && (obj.getKind() == Obj.Con || obj.getKind() == Obj.Var)
				&& obj.getType().getKind() == Struct.Enum)
			return true;
		enumDecl = false;
		return false;
	}

	private Obj checkExisting(String name, SyntaxNode node) {
		Obj alreadyExisting = Tab.currentScope.findSymbol(name);
		if (alreadyExisting != null && alreadyExisting != Tab.noObj) {
			report_error("Postoji ovo ime u trenutnom scope-u", node);
			return alreadyExisting;
		}
		return null;
	}

	private void changeReturnTypeInScope(String methodName) {

		Scope oldScope = Tab.currentScope;
		Tab.closeScope();
		// zamenjuje stari scope novim
		Tab.openScope();
		Collection<Obj> oldLocals = oldScope.getLocals().symbols();
		for (Obj symbol : oldLocals) {
			if (symbol.getKind() == Obj.Meth && symbol.getName().equals(methodName)) {
				// ovde se pravi novi obj
				Obj newMethod = Tab.insert(Obj.Meth, methodName, currentReturnType);
				newMethod.setLevel(symbol.getLevel());
				newMethod.setFpPos(currentACMDefinition);
				// dodaj mu i stare parametre
				Tab.openScope();
				// ako je funkcija prekopiraj i parametre
				Collection<Obj> copiedMethodParams = symbol.getLocalSymbols();
				for (Obj param : copiedMethodParams) {
					Obj copiedParam = Tab.insert(param.getKind(), param.getName(), param.getType());
					copiedParam.setLevel(param.getLevel());
					copiedParam.setFpPos(param.getFpPos());
				}
				Tab.chainLocalSymbols(newMethod);
				Tab.closeScope();
			} else {
				// ovde samo sve kopiraj
				Obj copiedSymbol = Tab.insert(symbol.getKind(), symbol.getName(), symbol.getType());
				copiedSymbol.setLevel(symbol.getLevel());
				copiedSymbol.setFpPos(symbol.getFpPos());
				if (symbol.getKind() == Obj.Meth) {
					Tab.openScope();
					// ako je funkcija prekopiraj i parametre
					Collection<Obj> copiedMethodParams = symbol.getLocalSymbols();
					for (Obj param : copiedMethodParams) {
						Obj copiedParam = Tab.insert(param.getKind(), param.getName(), param.getType());
						copiedParam.setLevel(param.getLevel());
						copiedParam.setFpPos(param.getFpPos());
					}
					Tab.chainLocalSymbols(copiedSymbol);
					Tab.closeScope();
				}
				copiedSymbol.setLevel(symbol.getLevel());
			}
		}
	}

	private void changeParamName(String oldParamName) {
		Scope oldScope = Tab.currentScope;
		Tab.closeScope();
		Tab.openScope();
		Collection<Obj> oldLocals = oldScope.getLocals().symbols();
		for (Obj symbol : oldLocals) {
			if (symbol.getName().equals(oldParamName)) {
				// napravi novi objekat i daj mu novo ime
				currentParam = Tab.insert(symbol.getKind(), currentParam.getName(), symbol.getType());
				currentParam.setFpPos(symbol.getFpPos());
				currentParam.setLevel(symbol.getLevel());
			} else {
				Obj copiedSymbol = Tab.insert(symbol.getKind(), symbol.getName(), symbol.getType());
				copiedSymbol.setFpPos(symbol.getFpPos());
				copiedSymbol.setLevel(symbol.getLevel());
			}
		}
	}

	private void report_error(String message, SyntaxNode info) {
		errorDetected = true;
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null) ? 0 : info.getLine();
		if (line != 0)
			msg.append(" na liniji ").append(line);
		log.error(msg.toString());
	}

	private void report_info(String message, SyntaxNode info) {
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null) ? 0 : info.getLine();
		if (line != 0)
			msg.append(" na liniji ").append(line);
		log.info(msg.toString());
	}

	public void visit(ProgramName progName) {
		progName.obj = Tab.insert(Obj.Prog, progName.getName(), Tab.noType);
		Tab.openScope();
		currentParentClass = null;
	}

	public void visit(Program program) {
		if (Tab.currentScope.getnVars() > 65536) {
			report_error("Preveliki broj globalnih promenljivih", program);
		}
		// proveri da li postoji main metoda
		// i proveri da li je void i bez argumenata
		Obj mainMethod = Tab.currentScope.findSymbol("main");
		if (mainMethod == null) {
			report_error("program mora imati main metodu", program);
		} else if (mainMethod.getKind() != Obj.Meth) {
			report_error("main mora biti metoda", program);
		} else if (mainMethod.getType().getKind() != Struct.None) {
			report_error("povratni tip main metode mora biti void", program);
		} else if (mainMethod.getLevel() > 0) {
			report_error("main metoda ne sme imati parametre", program);
		}
		Tab.chainLocalSymbols(program.getProgramName().obj);
		nvars = Tab.currentScope.getnVars();
		Tab.closeScope();
	}

	public void visit(Type type) {
		Obj typeNode = Tab.find(type.getType());
		if (typeNode == Tab.noObj) {
			report_error("Nije pronadjen tip " + type.getType() + " u tabeli simbola! ", null);
			type.struct = Tab.noType;
		} else {
			if (Obj.Type == typeNode.getKind()) {
				type.struct = typeNode.getType();
			} else {
				report_error("Greska: Ime " + type.getType() + " ne predstavlja tip!", type);
				type.struct = Tab.noType;
			}
			currentType = typeNode;
		}
	}

	public void visit(Constant constant) {
		// sacuvaj tip kad obilazis SingleConstList
		// a value procitaj kad obilazis NumConstant/CharConstant/BoolConstant
		if (checkExisting(constant.getConstName(), constant) != null)
			return;
		constant.obj = Tab.insert(Obj.Con, constant.getConstName(), currentType.getType());
		constant.obj.setAdr(value);
	}

	public void visit(NumConst numConstant) {
		if (currentType.getType().getKind() == Struct.Int) {
			value = numConstant.getNumConstVal();
		} else {
			report_error("Ova konstanta mora biti tipa int", numConstant);
			value = 0;
		}
	}

	public void visit(CharConst charConstant) {
		if (currentType.getType().getKind() == Struct.Char) {
			value = charConstant.getCharConstVal();
		} else {
			report_error("Ova konstanta mora biti tipa char", charConstant);
			value = 0;
		}
	}

	public void visit(BoolConst boolConstant) {
		if (currentType.getType().getKind() == Struct.Bool) {
			if (boolConstant.getBoolConstVal())
				value = 1;
			else
				value = 0;
		} else {
			report_error("Ova konstanta mora biti tipa bool", boolConstant);
			value = 0;
		}
	}

	public void visit(ConstDecl constDecl) {
		currentType = null;
		currentParentClass = null;
	}

	public void visit(VarDecl varDecl) {
		if (currentClass == null)
			currentParentClass = null;
		currentType = null;
	}

	public void visit(SingleVariable singleVariable) {
		if (checkExisting(singleVariable.getVarName(), singleVariable) != null) {
			singleVariable.obj = new Obj(Obj.Var, null, Tab.noType);
			return;
		}
		if (currentClass != null && currentFunction == null) {
			classVarNum++;
			singleVariable.obj = Tab.insert(Obj.Fld, singleVariable.getVarName(), currentType.getType());
		} else
			singleVariable.obj = Tab.insert(Obj.Var, singleVariable.getVarName(), currentType.getType());
		if (currentClass != null && currentFunction != null)
			singleVariable.obj.setLevel(2);
		currentParam = singleVariable.obj;

	}

	public void visit(ArrayVariable arrayVariable) {
		// napravi novi struct za niz i na njega treba da se pokaze
		if (checkExisting(arrayVariable.getVarName(), arrayVariable) != null) {
			arrayVariable.obj = new Obj(Obj.Var, null, Tab.noType);
			return;
		}
		Struct currentTypeArray = new Struct(Struct.Array);
		currentTypeArray.setElementType(currentType.getType());
		if (currentClass != null && currentFunction == null) {
			classVarNum++;
			arrayVariable.obj = Tab.insert(Obj.Fld, arrayVariable.getVarName(), currentTypeArray);
		} else
			arrayVariable.obj = Tab.insert(Obj.Var, arrayVariable.getVarName(), currentTypeArray);
		if (currentClass != null && currentFunction != null)
			arrayVariable.obj.setLevel(2);
		currentType = arrayVariable.obj;
		currentParam = arrayVariable.obj;
		if (currentClass == null)
			currentParentClass = null;
	}

	public void visit(EnumDecl enumDecl) {
		nextEnumValue = 0;
		enumDecl.getEnumName().obj.getType().setMembers(Tab.currentScope.getLocals());
		Tab.closeScope();
		currentParentClass = null;
	}

	public void visit(EnumName enumName) {
		if (checkExisting(enumName.getEnumName(), enumName) != null)
			return;
		enumName.obj = Tab.insert(Obj.Type, enumName.getEnumName(), new Struct(Struct.Enum));
		Tab.openScope();
		currentParentClass = null;
	}

	public void visit(SimpleEnum simpleEnum) {
		if (checkExisting(simpleEnum.getEnumName(), simpleEnum) != null)
			return;
		simpleEnum.obj = Tab.insert(Obj.Con, simpleEnum.getEnumName(), Tab.intType);
		simpleEnum.obj.setAdr(nextEnumValue++);
		currentParentClass = null;
	}

	public void visit(AssignEnum assignEnum) {
		if (checkExisting(assignEnum.getEnumName(), assignEnum) != null)
			return;
		assignEnum.obj = Tab.insert(Obj.Con, assignEnum.getEnumName(), Tab.intType);
		nextEnumValue = assignEnum.getEnumValue();
		assignEnum.obj.setAdr(nextEnumValue++);
		currentParentClass = null;
	}

	public void visit(VoidReturn voidReturn) {
		currentReturnType = Tab.noType;
		if (currentClass == null)
			currentParentClass = null;
	}

	public void visit(TypeReturn typeReturn) {
		currentReturnType = currentType.getType();
		if (currentClass == null)
			currentParentClass = null;
	}

	public void visit(MethodName methodName) {
		inheritedMethod = Tab.currentScope.findSymbol(methodName.getMethName());
		if (inheritedMethod != null) {
			// prvo proveri da nije redefinicija metode
			if (currentParentClass != null) {
				redefined = true;
				// proveri da li sme da redefinise (da ne pokusa apstraktna klasa da redefinise
				// konkretan metod u apstraktan)
				if (inheritedMethod.getFpPos() == DEFINED && currentACMDefinition == ABSTRACT) {
					report_error("Apstraktna klasa ne moze da redefinise konkretnu metodu kao apstraktnu", methodName);
				}
				// proveri da li je u ovoj klasi vec (re)definisana ova metoda
				if (inheritedMethod.getFpPos() == DEFINEDNOW) {
					report_error("Ne moze se vise puta (re)definisati metoda istog imena", methodName);
				}

				// proveri da li je promenjena povratna vrednost
				if (!(currentReturnType.getKind() == inheritedMethod.getType().getKind())) {
					report_error("Ne moze ovako da se redefinise povratni tip", methodName);
				} else if (currentReturnType.getKind() == Struct.Class) {
					// proveri da li je dozvoljeno da se tako redefinise
					Struct currentCheckingType = currentType.getType().getElemType();
					while (currentCheckingType != null) {
						if (currentCheckingType == inheritedMethod.getType())
							break;
						currentCheckingType = currentCheckingType.getElemType();
					}
					if (currentCheckingType == null) {
						report_error("Ne moze ovako da se redefinise povratni tip", methodName);
					}
					redefined = true;
					// razvezi objektni cvor tj ceo scope klase
					changeReturnTypeInScope(methodName.getMethName());
				}
				// svakako daj indikator da si trenutno tu
				currentFunction = inheritedMethod;
				methodName.obj = inheritedMethod;
				methodName.obj.setFpPos(currentACMDefinition);
				Tab.openScope();

			} else {
				errorDetected = true;
				report_error("Ne moze se definisati metod istog imena vise puta", methodName);
			}
		} else {
			methodName.obj = Tab.insert(Obj.Meth, methodName.getMethName(), currentReturnType);
			currentFunction = methodName.obj;
			if (currentClass != null) methodName.obj.setFpPos(currentACMDefinition);
			Tab.openScope();
		}

		if (currentClass == null)
			currentParentClass = null;
		else {
			// dodaj this kao prvi parametar
			Obj thisParam = Tab.insert(Obj.Var, "this", currentClass.getType());
			thisParam.setLevel(2);
			thisParam.setFpPos(1);
			paramNumber++;
		}
	}

	public void visit(FormPar formParam) {
		// za sada ovde nista, dodace se kada se budu radile klase (ili ce se to dodati
		// kao uslov u obilasku Variable)
		if (redefined) {
			Collection<Obj> oldParams = inheritedMethod.getLocalSymbols();
			// treba da dohvatim onaj na poziciji gde sam stigla i da povecam poziciju
			for (Obj param : oldParams) {
				// trenutno je paramNumber na 1, jer ima this a nije povecao za sledeci koji
				// obradjuje
				if (paramNumber == param.getFpPos() - 1) {
					// provera da li je isti tip
					if (!(param.getType().equals(currentType.getType()))) {
						report_error("Ne moze se menjati tip parametrima redefinisane funkcije", formParam);
					}
					// provera da li je isto ime
					if (!param.getName().equals(currentParam.getName())) {
						// treba da se preveze scope
						changeParamName(param.getName());
					}
				}

			}
		}
		// za prvi parametar funkcije (posle this u klasi) bice 2

		paramNumber++;
		currentParam.setFpPos(paramNumber);
		currentParam = null;
		if (currentClass == null)
			currentParentClass = null;
	}

	public void visit(FormalParsList formParsList) {
	}

	public void visit(NoFormPars noFormPars) {
	}

	public void visit(MethodDecl methodDecl) {
		// proveri ako je redefinisano, da li je isti broj parametara
		if (redefined && paramNumber != currentFunction.getLevel()) {
			report_error("Redefinisana metoda nema isti broj parametara kao roditeljska", methodDecl);
		}
		if (Tab.currentScope.getnVars() > 256) {
			report_error("Preveliki broj lokalnih promenljivih", methodDecl);
		}
		Tab.chainLocalSymbols(currentFunction);
		Tab.closeScope();
		currentFunction.setLevel(paramNumber);
		methodDecl.obj = currentFunction;
		if (currentClass == null)
			currentParentClass = null;
		paramNumber = 0;
		currentFunction = null;
		currentReturnType = null;
		redefined = false;
	}

	public void visit(SimpleClassName simpleClassName) {
		classVarNum = 0; 
		if (checkExisting(simpleClassName.getClassName(), simpleClassName) != null)
			return;
		// sada cemo napraviti poseban novi tip
		Struct newClassType = new Struct(Struct.Class);
		simpleClassName.obj = Tab.insert(Obj.Type, simpleClassName.getClassName(), newClassType);
		Tab.openScope();
		//napravi dummy objekat koji nema tip, ali zauzima adresu za tvf
		Tab.insert(Obj.Fld,null, Tab.noType);
		currentClass = simpleClassName.obj;
	}

	public void visit(DerivedClassName derivedClassName) {
		classVarNum = 0;
		if (checkExisting(derivedClassName.getClassName(), derivedClassName) != null)
			return;
		// sada cemo napraviti poseban novi tip
		if (currentType.getType().getKind() != Struct.Class) {
			report_error("Roditeljski tip mora da bude klasa", derivedClassName);
		}

		Struct newClassType = new Struct(Struct.Class);
		derivedClassName.obj = Tab.insert(Obj.Type, derivedClassName.getClassName(), newClassType);
		derivedClassName.obj.getType().setElementType(currentType.getType());
		Tab.openScope();
		Tab.insert(Obj.Fld, null, Tab.noType);
		currentClass = derivedClassName.obj;
		currentParentClass = currentType;
		// mozda odmah lancaj polja nadklase
		Collection<Obj> classVars = currentParentClass.getType().getMembers();
		for (Obj param : classVars) {
			if (param.getKind() != Obj.Fld)
				break;
			classVarNum++;
			Obj inheritedClassVar = Tab.insert(Obj.Fld, param.getName(), param.getType());
			inheritedClassVar.setLevel(param.getLevel());
			inheritedClassVar.setFpPos(param.getFpPos());
		}

	}

	public void visit(ClassFlds classVars) {
		// kada su prepoznate sve varijable, onda mogu da se prepisu metode iz nadklase
		if (currentParentClass != null && currentFunction == null) {
			Collection<Obj> classMethods = currentParentClass.getType().getMembers();
			for (Obj method : classMethods) {
				if (method.getKind() != Obj.Meth)
					continue;
				Obj inheritedClassMethod = Tab.insert(Obj.Meth, method.getName(), method.getType());
				inheritedClassMethod.setLevel(method.getLevel());
				// mora i parametri da se prekopiraju
				Collection<Obj> inheritedMethodParams = method.getLocalSymbols();
				// otvori sad novi scope i dodaj this
				Tab.openScope();
				int paramIndex = 0;
				for (Obj param : inheritedMethodParams) {
					if (paramIndex >= method.getLevel())
						break;
					paramIndex++;
					if (param.getKind() == Obj.Var && param.getName().equals("this")) {
						Obj thisParam = Tab.insert(Obj.Var, "this", currentClass.getType());
						thisParam.setLevel(2);
						thisParam.setFpPos(1);
					} else {
						Obj newParam = Tab.insert(Obj.Var, param.getName(), param.getType());
						newParam.setLevel(2);
						newParam.setFpPos(param.getFpPos());
					}

				}
				// sa fpos oznaci da li je implementirana ili ne (trebace za apstraktne klase)
				inheritedClassMethod.setFpPos(method.getFpPos());
				Tab.chainLocalSymbols(inheritedClassMethod);
				Tab.closeScope();
			}
		}
	}

	public void visit(ClassDecl classDecl) {
		// proveri da li su sve metode redefinisane
		currentClass.getType().setMembers(Tab.currentScope.getLocals());
		Tab.closeScope();
		Collection<Obj> symbols = currentClass.getType().getMembers();
		if (classVarNum > 65536) {
			report_error("Broj klasnih polja ne sme da bude veci od 65536", classDecl);
		}
		classVarNum = 0;
		for (Obj symbol : symbols) {
			if (symbol.getKind() != Obj.Meth)
				continue;
			if (symbol.getFpPos() == ABSTRACT) {
				report_error("Konkretna klasa ne sme da ima apstraktne metode", classDecl);
			} else {
				symbol.setFpPos(DEFINED);
			}
		}
		currentClass.setFpPos(DEFINED);
		// vrati privatna polja na staro
		currentClass = null;
		currentParentClass = null;
	}

	public void visit(AbstractClassName abstractClassName) {
		currentClass.setFpPos(ABSTRACT);
	}

	public void visit(AbstractClassDecl classDecl) {
		currentClass.getType().setMembers(Tab.currentScope.getLocals());
		Tab.closeScope();
		if (classVarNum > 65536) {
			report_error("Broj klasnig polja ne sme da bude veci od 65536", classDecl);
		}
		classVarNum = 0;
		Collection<Obj> symbols = currentClass.getType().getMembers();
		for (Obj symbol : symbols) {
			if (symbol.getKind() != Obj.Meth)
				continue;
			if (symbol.getFpPos() == DEFINEDNOW) {
				symbol.setFpPos(DEFINED);
			}
		}
		currentClass.setFpPos(ABSTRACT);
		// vrati privatna polja na staro
		currentClass = currentParentClass = null;
	}

	public void visit(AbstractMethodName abstractMethodName) {
		currentACMDefinition = ABSTRACT;
		currentFunction.setFpPos(ABSTRACT);
	}

	public void visit(Abstract a) {
		currentACMDefinition = ABSTRACT;
	}

	public void visit(AbstractMethodDecl abstractMethodDecl) {
		if (redefined && paramNumber != currentFunction.getLevel()) {
			report_error("Redefinisana metoda nema isti broj parametara kao roditeljska", abstractMethodDecl);
		}
		currentFunction.setLevel(paramNumber);
		if (Tab.currentScope.getnVars() > 256) {
			report_error("Preveliki broj lokalnih promenljivih", abstractMethodDecl);
		}
		Tab.chainLocalSymbols(currentFunction);
		Tab.closeScope();
		if (currentClass == null)
			currentParentClass = null;
		paramNumber = 0;
		currentFunction = null;
		currentReturnType = null;
		redefined = false;
		currentACMDefinition = DEFINEDNOW;
	}

	// zavrseno za ubacivanjem, sada provera

	public void visit(IdentDesignator designator) {
		// proveri da li to ime postoji u scope-u
		Scope checkingScope = Tab.currentScope;
		currentDesignator = checkingScope.findSymbol(designator.getName());
		while (checkingScope != null && currentDesignator == null) {
			currentDesignator = checkingScope.findSymbol(designator.getName());
			checkingScope = checkingScope.getOuter();
		}
		// dodatno proveri ako je u pitanju klasa i metoda da se ode do this pa potrazi
		// ime
		if ((currentDesignator == null || currentDesignator.getLevel() == 0) && currentClass != null
				&& currentFunction != null) {
			// jer je u funkciji, pa mu treba outer da ode u scope za klasu i jer se jos
			// uvek definise klasa pa nema postavljene members
			Collection<Obj> classFlds = Tab.currentScope.getOuter().values();
			for (Obj fld : classFlds) {
				if (fld.getName() == null) continue;
				if (fld.getName().equals(designator.getName()))
					if (fld.getKind() == Obj.Meth) {
						currentDesignator = fld;
					}
			}
			if (currentDesignator == null) {
				report_error("Nije pronadjen simbol " + designator.getName() + " u klasi " + currentClass.getName(),
						designator);
				designator.obj = new Obj(Obj.Var, null, Tab.noType);
				return;
			}
		}
		if (currentDesignator == null) {
			report_error("Nije pronadjen simbol " + designator.getName(), designator);
			designator.obj = new Obj(Obj.Var, null, Tab.noType);
			currentDesignator = designator.obj;
		} else {
			// kazi da si prepoznao ovo kao simbol u zavisnoti od vrste
			if (currentDesignator.getKind() == Obj.Con) {
				report_info("Prepoznato je koriscenje simbolicke konstante " + currentDesignator.getName(), designator);
			} else if (currentDesignator.getKind() == Obj.Var && checkingScope.getOuter() == null) {
				report_info("Prepoznato je koriscenje globalne promenljive " + currentDesignator.getName(), designator);
			} else if (currentDesignator.getKind() == Obj.Var && currentFunction != null
					&& currentDesignator.getFpPos() > 0) {
				report_info("Prepoznato je koriscenje formalnog parametra " + currentDesignator.getName() + " metode "
						+ currentFunction.getName(), designator);
			} else if (currentDesignator.getKind() == Obj.Var) {
				report_info("Prepoznato je koriscenje lokalne promenljive " + currentDesignator.getName(), designator);
			} else if (currentDesignator.getKind() == Obj.Fld) {
				report_info("Prepoznato je koriscenje polja " + currentDesignator.getName() + " unutrasnje klase "
						+ currentClass.getName(), designator);
			}

			// ako je metoda, inicijalizuj potrebne parametre
			if (currentDesignator.getKind() == Obj.Meth) {
				report_info("Prepoznat je poziv funkcije " + currentDesignator.getName(), designator);
				// stavi na stek prethodne
				if (callingMethod != null) {
					callingStack.push(callingMethod);
					actParamStack.push(actParam);
				}
				callingMethod = currentDesignator;
				if (currentClass != null && callingMethod.getFpPos()>0) {
					actParam = 1;
				}
			}
			designator.obj = currentDesignator;
		}
	}

	public void visit(LengthDesignator designator) {
		// proveri da je currentDesignator niz
		if (!(currentDesignator.getType().getKind() == Struct.Array)) {
			report_error("Metoda 'length' dostupna je samo za nizovske tipove", designator);
			designator.obj = new Obj(Obj.Var, null, Tab.noType);
		}
		// kazi da se ovime vraca int
		else {
			designator.obj = new Obj(Obj.Var, "length", Tab.intType);
		}
	}

	public void visit(AccessDesignator designator) {
		// ovde sa desne strane moze da bude ili metoda ili polje klase, ako je levo od
		// tacke klasa
		if (currentDesignator.getType().getKind() == Struct.Class) {
			// potrazi element klase i ako je polje kazi da se koristi
			Collection<Obj> classObjs = designator.getDesignator().obj.getType().getMembers();
			// poseban uslov ako je to trenutna klasa pa jos nema members
			if (currentClass != null && currentClass.getType() == designator.getDesignator().obj.getType()) {
				classObjs = Tab.currentScope.getOuter().values();
			}
			boolean found = false;
			for (Obj obj : classObjs) {
				if (obj.getName() == null) continue;
				if (obj.getName().equals
						(designator.getIdent())) {
					currentDesignator = obj;
					designator.obj = currentDesignator;
					found = true;
					if (obj.getKind() == Obj.Fld) {
						report_info("Prepoznato koriscenje polja " + designator.getIdent() + " unutrasnje klase "
								+ currentDesignator.getName(), designator);
					} else if (obj.getKind() == Obj.Meth) {
						if (callingMethod != null) {
							callingStack.push(callingMethod);
							actParamStack.push(actParam);
						}
						callingMethod = currentDesignator;
						actParam = 1;
						report_info("Prepoznat je poziv metode " + designator.getIdent() + " unutrasnje klase "
								+ currentDesignator.getName(), designator);
					}
				}
			}
			if (!found) {
				report_error("Ne postoji ime " + currentDesignator.getName() + "." + designator.getIdent(), designator);
				designator.obj = new Obj(Obj.Var, null, Tab.noType);
			}
		} else if (currentDesignator.getType().getKind() == Struct.Enum) {
			Collection<Obj> enumConsts = currentDesignator.getType().getMembers();
			boolean found = false;
			enumDecl = true;
			for (Obj obj : enumConsts) {
				if (obj.getName().equals(designator.getIdent())) {
					found = true;
					report_info("Prepoznato koriscenje konstante " + designator.getIdent() + " nabrajanja "
							+ currentDesignator.getName(), designator);
					currentDesignator = obj;
					designator.obj = currentDesignator;
				}
			}
			if (!found) {
				report_error("Ne postoji ime " + currentDesignator.getName() + "." + designator.getIdent(), designator);
				designator.obj = new Obj(Obj.Var, null, Tab.noType);
			}

		} else {
			report_error("Izraz " + currentDesignator.getName() + "nije klasa ili nabrajanje", designator);
			designator.obj = new Obj(Obj.Var, "", Tab.noType);
		}
	}

	public void visit(ArrayAccessDesignator designator) {
		if (!(designator.getDesignator().obj.getType().getKind() == Struct.Array)) {
			report_error("Izraz kome se pristupa mora biti niz", designator);
			designator.obj = new Obj(Obj.Var, null, Tab.noType);
		} else if (!operationCompatible(designator.getExpr().obj)) {
			report_info("\tOVO NIJE INT " + designator.getDesignator().obj.getType().getKind(), designator);
			report_error("Izraz za pristup nizu mora biti tipa int", designator);
			designator.obj = new Obj(Obj.Var, null, Tab.noType);
		} else {
			// prijavi da je prepoznat pristup elementu niza
			// postavi da je sada rightSideType jednak onome cega je ovo niz
			report_info("Prepoznato je pristupanje elementu niza " + currentDesignator.getName(), designator);
			designator.obj = new Obj(Obj.Elem, "elem", designator.getDesignator().obj.getType().getElemType());
			currentDesignator = designator.obj;
		}
	}

	public void visit(DDesignator designator) {
		designator.obj = designator.getDesignator().obj;
	}

	public void visit(LDesignator designator) {
		designator.obj = designator.getDesignator().obj;
	}

	public void visit(NumFactor factor) {
		// samo postavi tip
		factor.obj = new Obj(Obj.Con, "", Tab.intType);
		factor.obj.setAdr(factor.getN1());

	}

	public void visit(CharFactor factor) {
		factor.obj = new Obj(Obj.Con, "", Tab.charType);
		factor.obj.setAdr(factor.getC1());
	}

	public void visit(BoolFactor factor) {
		factor.obj = new Obj(Obj.Con, "", boolType);
		factor.obj.setAdr(factor.getB1() ? 0 : 1);
	}

	public void visit(NewSimpleFactor factor) {
		if (currentType.getType().getKind() != Struct.Class) {
			report_error("Tip koji se pravi sa new mora biti klasa", factor);
			factor.obj = new Obj(Obj.Var, null, Tab.noType);
		} else if (currentType.getFpPos() == ABSTRACT) {
			report_error("Ne moze se napraviti instanca apstraktne klase", factor);
			factor.obj = new Obj(Obj.Var, null, Tab.noType);
		} else {
			factor.obj = new Obj(Obj.Var, "", currentType.getType());
		}
	}

	public void visit(NewArrayFactor factor) {
		if (factor.getExpr().obj.getType().getKind() != Struct.Int) {
			report_error("Izraz u zagradama mora biti tipa int", factor);
			factor.obj = new Obj(Obj.Var, null, Tab.noType);
		} else {
			Struct arrayStruct = new Struct(Struct.Array);
			arrayStruct.setElementType(currentType.getType());
			factor.obj = new Obj(Obj.Var, "", arrayStruct);
		}
	}

	public void visit(ExprFactor factor) {
		factor.obj = factor.getExpr().obj;
	}

	public void visit(DesignatorFact factor) {
		factor.obj = factor.getDDesignator().obj;
	}

	public void visit(SingleFactor term) {
		term.obj = term.getFactor().obj;

	}

	public void visit(MulOperation term) {
		if (!(operationCompatible(term.getFactor().obj)) && !(operationCompatible(term.getTerm().obj))) {
			report_error("Cinioci moraju biti tipa int", term);
			term.obj = new Obj(Obj.Var, null, Tab.noType);
		} else {
			term.obj = new Obj(Obj.Var, null, Tab.intType);
		}
	}

	public void visit(SingleTerm expr) {
		expr.obj = expr.getTerm().obj;
	}

	public void visit(SignedTerm expr) {
		if (expr.getTerm().obj.getType().getKind() != Struct.Int) {
			report_error("Izraz nakon znaka - mora biti tipa int", expr);
			expr.obj = new Obj(Obj.Var, null, Tab.noType);
		} else {
			expr.obj = new Obj(Obj.Var, null, Tab.intType);
		}
	}

	public void visit(AddOperation expr) {
		if (!(operationCompatible(expr.getAddExpr().obj) || !(operationCompatible(expr.getTerm().obj)))) {
			report_error("Sabirci moraju biti tipa int", expr);
			expr.obj = new Obj(Obj.Var, null, Tab.noType);
		} else {
			expr.obj = new Obj(Obj.Var, null, Tab.intType);
		}
	}

	public void visit(NonternaryExpr expr) {
		expr.obj = expr.getAddExpr().obj;
	}

	public void visit(NTExpr expr) {
		expr.obj = expr.getNonternaryExpr().obj;
	}

	public void visit(TernaryExpr expr) {
		if (expr.getCondition().obj.getType().getKind() != Struct.Bool) {
			report_error("Uslov ternarnog izraza mora biti tipa bool", expr);
			expr.obj = new Obj(Obj.Var, null, Tab.noType);
		}
		if (!expr.getExpr().obj.getType().equals(expr.getExpr1().obj.getType())) {
			report_error("Oba izraza u okviru ternarnog izraza moraju biti istog tipa", expr);
			expr.obj = new Obj(Obj.Var, null, Tab.noType);
		} else {
			expr.obj = new Obj(Obj.Var, null, expr.getExpr().obj.getType());
		}
	}

	public void visit(TExpr expr) {
		expr.obj = expr.getTernaryExpr().obj;
	}

	public void visit(EqualOp op) {
		classRelOp = true;
	}

	public void visit(NotEqualOp op) {
		classRelOp = true;
	}

	public void visit(SimpleFactCondition cond) {
		cond.obj = cond.getNonternaryExpr().obj;
	}

	public void visit(MultipleFactCondition cond) {
		if (cond.getNonternaryExpr1().obj.getType().compatibleWith(cond.getNonternaryExpr().obj.getType())) {
			if (cond.getNonternaryExpr().obj.getType().isRefType() && !classRelOp) {
				report_error("Tip reference ne moze da se poredi ovim operatorom", cond);
			} else if (cond.getNonternaryExpr1().obj.getType().isRefType() && !classRelOp) {
				report_error("Tip reference ne moze da se poredi ovim operatorom", cond);
			}
		} else {
			report_error("Tipovi koji se uporedjuju moraju biti kompatibilni", cond);
		}
		cond.obj = new Obj(Obj.Var, null, boolType);
		classRelOp = false;
	}

	public void visit(SingleTermCondition cond) {
		if (cond.getCondFact().obj.getType().getKind() != Struct.Bool) {
			report_error("Uslov mora biti tipa bool", cond);
			cond.obj = new Obj(Obj.Var, null, Tab.noType);
		} else {
			cond.obj = cond.getCondFact().obj;
		}
	}

	public void visit(MultipleTermCondition cond) {
		if (cond.getCondFact().obj.getType().getKind() != Struct.Bool) {
			report_error("Uslov mora biti tipa bool", cond);
			cond.obj = new Obj(Obj.Var, null, Tab.noType);
		} else {
			cond.obj = new Obj(Obj.Var, null, boolType);
		}
	}

	public void visit(SingleCondition cond) {
		cond.obj = cond.getCondTerm().obj;
	}

	public void visit(MultipleCondition cond) {
		if (cond.getCondTerm().obj.getType().getKind() != Struct.Bool) {
			report_error("Uslov mora biti tipa bool", cond);
			cond.obj = new Obj(Obj.Var, null, Tab.noType);
		} else {
			cond.obj = new Obj(Obj.Var, null, boolType);
		}
	}

	public void visit(AssignAction statement) {
		if (statement.getLDesignator().obj.getKind() != Obj.Var && statement.getLDesignator().obj.getKind() != Obj.Fld
				&& statement.getLDesignator().obj.getKind() != Obj.Elem) {
			report_error("Dodela se moze vrsiti samo promenljivoj, elementu niza ili polju klase", statement);
		} else if (!assignCompatible(statement.getLDesignator().obj, statement.getExpr().obj)) {
			report_error("Izrazi sa leve i desne strane moraju biti kompatibilni po dodeli", statement);
		}
//		else {
//			statement.getDesignator().obj = statement.getExpr().obj;
//		}
	}

	public void visit(NoActualParams params) {
		// samo proveri da funkcija koju treba pozvati zapravo ne prima parametre
		if (callingMethod.getLevel() != actParam) {
			report_error("Metoda " + callingMethod.getName() + " prima " + callingMethod.getLevel()
					+ " parametara, umesto " + actParam, params);
		}
	}

	public void visit(OneActualPar param) {
		Collection<Obj> formals = callingMethod.getLocalSymbols();
		// ako je rekurzija, ili se poziva metoda preko objekta klase u definiciji te
		// metode
		if (callingMethod == currentFunction)
			formals = Tab.currentScope.values();
		for (Obj par : formals) {
			if (par.getFpPos() == actParam + 1) {
				if (!assignCompatible(par, param.getExpr().obj)) {
					report_error("Stvarni argument " + param.getExpr().obj.getName() + " poziva metode "
							+ callingMethod.getName() + " nije dobrog tipa", param);
				}
			}
		}
		actParam++;
	}

	public void visit(ActParsList param) {
		Collection<Obj> formals = callingMethod.getLocalSymbols();
		// ako je rekurzija, ili se poziva metoda preko objekta klase u definiciji te
		// metode
		if (callingMethod == currentFunction)
			formals = Tab.currentScope.values();
		for (Obj par : formals) {
			if (par.getFpPos() == actParam + 1) {
				if (!assignCompatible(par, param.getExpr().obj)) {
					report_error("Stvarni argument " + param.getExpr().obj.getName() + " poziva metode "
							+ callingMethod.getName() + " nije dobrog tipa", param);
				}
			}
		}
		actParam++;
	}

	public void visit(ActualParams param) {

	}

	public void visit(FunctionFactor factor) {
		if (callingMethod == currentFunction) {
			// ovde je drugacija provera, ide sa paramNumber
			if (actParam != paramNumber) {
				
				report_error("1 Broj formalnih i stvarnih parametara u pozivu metode " + callingMethod.getName()
						+ " nije jednak", factor);
			}
		} else {
			if (actParam != callingMethod.getLevel()) {
				report_error("2 Broj formalnih i stvarnih parametara u pozivu metode " + callingMethod.getName()
						+ " nije jednak", factor);
			}
		}
		factor.obj = new Obj(Obj.Var, null, callingMethod.getType());
		if (!callingStack.empty()) {
			actParam = actParamStack.pop();
			callingMethod = callingStack.pop();
		} else {
			callingMethod = null;
			actParam = 0;
		}
	}

	public void visit(FunctionCallAction statement) {
		if (callingMethod == currentFunction) {
			// ovde je drugacija provera, ide sa paramNumber
			if (actParam != paramNumber) {
				report_error("3 Broj formalnih i stvarnih parametara u pozivu metode " + callingMethod.getName()
						+ " nije jednak", statement);
			}
		} else {
			if (actParam != callingMethod.getLevel()) {
				report_error("4 Broj formalnih i stvarnih parametara u pozivu metode " + callingMethod.getName()
						+ " nije jednak", statement);
			}
		}
		statement.getDDesignator().obj = callingMethod;
		if (!callingStack.empty()) {
			actParam = actParamStack.pop();
			callingMethod = callingStack.pop();
		} else {
			callingMethod = null;
			actParam = 0;
		}
	}

	public void visit(IncrementAciton statement) {
		if (statement.getLDesignator().obj.getKind() != Obj.Var && statement.getLDesignator().obj.getKind() != Obj.Elem
				&& statement.getLDesignator().obj.getKind() != Obj.Fld) {
			report_error("Moze se inkrementirati samo promenljiva, element niza ili polje unutrasnje klase", statement);
		} else if (statement.getLDesignator().obj.getType().getKind() != Struct.Int) {
			report_error("Izraz koji se inkrementira mora biti tipa int", statement);
		}
	}

	public void visit(DecrementAction statement) {
		if (statement.getLDesignator().obj.getKind() != Obj.Var && statement.getLDesignator().obj.getKind() != Obj.Elem
				&& statement.getLDesignator().obj.getKind() != Obj.Fld) {
			report_error("Moze se dekrementirati samo promenljiva, element niza ili polje unutrasnje klase", statement);
		} else if (statement.getLDesignator().obj.getType().getKind() != Struct.Int) {
			report_error("Izraz koji se dekrementira mora biti tipa int", statement);
		}
	}

	public void visit(ForCond condition) {
		condition.obj = condition.getCondition().obj;
	}

	public void visit(NoForCondition condition) {
		condition.obj = new Obj(Obj.Con, null, boolType);
	}

	public void visit(ForStart statement) {
		forCount++;
	}

	public void visit(ForStatement statement) {
		forCount--;
	}

	public void visit(ContinueStatement statement) {
		if (forCount <= 0) {
			report_error("Iskaz continue se mora naci unutar for petlje", statement);
		}
	}

	public void visit(ReadStatement statement) {
		if (statement.getLDesignator().obj.getKind() != Obj.Var && statement.getLDesignator().obj.getKind() != Obj.Elem
				&& statement.getLDesignator().obj.getKind() != Obj.Fld) {
			report_error("Moze se citati samo promenljiva, element niza ili polje objekta", statement);
		} else if (statement.getLDesignator().obj.getType().getKind() != Struct.Int
				&& statement.getLDesignator().obj.getType().getKind() != Struct.Char
				&& statement.getLDesignator().obj.getType().getKind() != Struct.Bool) {
			report_error("Izraz koji se dekrementira mora biti tipa int, char ili bool", statement);
		}
	}

	public void visit(ExprReturnStatement statement) {
		if (currentFunction == null) {
			report_error("Iskaz return se mora naci unutar definicije metode", statement);
		}
		if (!assignCompatible(currentFunction, statement.getExpr().obj)) {
			report_error("Metoda " + currentFunction.getName() + " ne moze da vrati izraz ovog tipa", statement);
		}
	}

	public void visit(VoidReturnStatement statement) {
		if (currentFunction == null) {
			report_error("Iskaz return se mora naci unutar definicije metode", statement);
		} else if (currentFunction.getType().getKind() != Struct.None) {
			report_error("Tekuca metoda mora imati povratnu vrednost", statement);
		}
	}

	public void visit(BreakStatement statement) {
		if (forCount + switchCount <= 0) {
			report_error("Iskaz break se mora naci unutar for petlje ili switch iskaza", statement);
		}
	}

	public void visit(SwitchStart statement) {
		if (switchCase != null) {
			// stavi stari na stek
			switchCasesStack.push(switchCase);
		}
		switchCase = new ArrayList<>();
		switchCount++;
		if (statement.getExpr().obj.getType().getKind() != Struct.Int) {
			report_error("Izraz u selekciji switch iskaza mora biti tipa int", statement);
		}
	}

	public void visit(SwitchStatement statement) {
		switchCount--;
		if (!switchCasesStack.empty()) {
			switchCase = switchCasesStack.pop();
		} else {
			switchCase = null;
		}
	}

	public void visit(CaseStatement statement) {
		if (switchCase.contains(statement.getCaseConstant().getN2())) {
			report_error("Konstanta " + statement.getCaseConstant().getN2()
					+ " ne moze se naci dva puta u okviru istog switch", statement);
		} else {
			switchCase.add(statement.getCaseConstant().getN2());
		}
	}

	public void visit(SinglePrintArgument arg) {
		if (arg.getExpr().obj.getType().getKind() != Struct.Int && arg.getExpr().obj.getType().getKind() != Struct.Char
				&& arg.getExpr().obj.getType().getKind() != Struct.Bool) {
			report_error("Moze se stampati samo izraz tipa int, char ili bool", arg);
		}
	}

}
