// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class OnlyIfStmt extends IfStatement {

    private OnlyIfStatement OnlyIfStatement;

    public OnlyIfStmt (OnlyIfStatement OnlyIfStatement) {
        this.OnlyIfStatement=OnlyIfStatement;
        if(OnlyIfStatement!=null) OnlyIfStatement.setParent(this);
    }

    public OnlyIfStatement getOnlyIfStatement() {
        return OnlyIfStatement;
    }

    public void setOnlyIfStatement(OnlyIfStatement OnlyIfStatement) {
        this.OnlyIfStatement=OnlyIfStatement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(OnlyIfStatement!=null) OnlyIfStatement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(OnlyIfStatement!=null) OnlyIfStatement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(OnlyIfStatement!=null) OnlyIfStatement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("OnlyIfStmt(\n");

        if(OnlyIfStatement!=null)
            buffer.append(OnlyIfStatement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [OnlyIfStmt]");
        return buffer.toString();
    }
}
