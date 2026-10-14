// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class IfElseStmt extends IfStatement {

    private IfElseStatement IfElseStatement;

    public IfElseStmt (IfElseStatement IfElseStatement) {
        this.IfElseStatement=IfElseStatement;
        if(IfElseStatement!=null) IfElseStatement.setParent(this);
    }

    public IfElseStatement getIfElseStatement() {
        return IfElseStatement;
    }

    public void setIfElseStatement(IfElseStatement IfElseStatement) {
        this.IfElseStatement=IfElseStatement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(IfElseStatement!=null) IfElseStatement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(IfElseStatement!=null) IfElseStatement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(IfElseStatement!=null) IfElseStatement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("IfElseStmt(\n");

        if(IfElseStatement!=null)
            buffer.append(IfElseStatement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [IfElseStmt]");
        return buffer.toString();
    }
}
