package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Scope;
import rs.etf.pp1.symboltable.concepts.Struct;
import rs.etf.pp1.symboltable.visitors.DumpSymbolTableVisitor;

public class MyDumpVisitor extends DumpSymbolTableVisitor {
	
	private List<String> visitedClasses = new ArrayList<String>();

	private String findClassName(Struct structNode) {
		Scope progScope = Tab.currentScope;
		while (progScope.getOuter() != null) progScope = progScope.getOuter();
		Collection<Obj> progObj = progScope.getLocals().symbols();
		Collection<Obj> globalObjs = new ArrayList<>();
		for (Obj obj : progObj) {
			if (obj.getKind() == Obj.Prog) globalObjs = obj.getLocalSymbols();
		}
		for (Obj obj : globalObjs) {
			if (obj.getKind() == Obj.Type && obj.getType() == structNode) {
				return obj.getName();
			}
		}
		return "Class []";
	}
	
	@Override
	public void visitStructNode(Struct structToVisit) {
		switch (structToVisit.getKind()) {
		case Struct.None:
			output.append("notype");
			break;
		case Struct.Int:
			output.append("int");
			break;
		case Struct.Char:
			output.append("char");
			break;
		case Struct.Array:
			output.append("Arr of ");
			
			switch (structToVisit.getElemType().getKind()) {
			case Struct.None:
				output.append("notype");
				break;
			case Struct.Int:
				output.append("int");
				break;
			case Struct.Char:
				output.append("char");
				break;
			case Struct.Class:
				output.append(findClassName(structToVisit.getElemType()));
				break;
			}
			break;
		case Struct.Bool:
			output.append("bool");
			break;
		case Struct.Class:
			String className = findClassName(structToVisit);
			if (!visitedClasses.contains(className)) {
				visitedClasses.add(className);
				output.append("Class [");
				if (structToVisit.getMembers().size()>0) output.append("\n");
				for (Obj obj : structToVisit.getMembers()) {
					output.append("     ");
					obj.accept(this);
					if (obj.getKind()!=Obj.Meth) output.append("\n");
				}
				output.append("   ]");
				
			}
			else {
				output.append(className);
			}
			break;
		case Struct.Enum:
			String enumName = findClassName(structToVisit);
			if (!visitedClasses.contains(enumName)) {
				output.append("Enum [\n");
				for (Obj obj : structToVisit.getMembers()) {
					output.append("\t" + obj.getName() + "=" + obj.getAdr() + "\n");
				}
				output.append("\t]");
				visitedClasses.add(enumName);
			}
			else {
				output.append(enumName);
			}
			break;
		}
		

	}
	
	@Override
	public void visitObjNode(Obj objToVisit) {
		switch (objToVisit.getKind()) {
		case Obj.Con:  output.append("Con "); break;
		case Obj.Var:  output.append("Var "); break;
		case Obj.Type: output.append("\n   Type "); break;
		case Obj.Meth: output.append("Meth "); break;
		case Obj.Fld:  output.append("Fld "); break;
		case Obj.Prog: output.append("Prog "); break;
		}
		
		output.append(objToVisit.getName());
		output.append(": ");
		
		objToVisit.getType().accept(this);
		
		output.append(", ");
		output.append(objToVisit.getAdr());
		output.append(", ");
		output.append(objToVisit.getLevel() + " ");
		
				
		if (objToVisit.getKind() == Obj.Prog || objToVisit.getKind() == Obj.Meth) {
			output.append("\n");
			nextIndentationLevel();
		}
		

		for (Obj o : objToVisit.getLocalSymbols()) {
			output.append(currentIndent.toString());
			o.accept(this);
			output.append("\n");
		}
		
		if (objToVisit.getKind() == Obj.Prog || objToVisit.getKind() == Obj.Meth) 
			previousIndentationLevel();

		
	}
		

}
