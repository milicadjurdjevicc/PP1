// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class ForStart implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private ForInitializer ForInitializer;
    private ForCondition ForCondition;
    private ForAction ForAction;

    public ForStart (ForInitializer ForInitializer, ForCondition ForCondition, ForAction ForAction) {
        this.ForInitializer=ForInitializer;
        if(ForInitializer!=null) ForInitializer.setParent(this);
        this.ForCondition=ForCondition;
        if(ForCondition!=null) ForCondition.setParent(this);
        this.ForAction=ForAction;
        if(ForAction!=null) ForAction.setParent(this);
    }

    public ForInitializer getForInitializer() {
        return ForInitializer;
    }

    public void setForInitializer(ForInitializer ForInitializer) {
        this.ForInitializer=ForInitializer;
    }

    public ForCondition getForCondition() {
        return ForCondition;
    }

    public void setForCondition(ForCondition ForCondition) {
        this.ForCondition=ForCondition;
    }

    public ForAction getForAction() {
        return ForAction;
    }

    public void setForAction(ForAction ForAction) {
        this.ForAction=ForAction;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ForInitializer!=null) ForInitializer.accept(visitor);
        if(ForCondition!=null) ForCondition.accept(visitor);
        if(ForAction!=null) ForAction.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ForInitializer!=null) ForInitializer.traverseTopDown(visitor);
        if(ForCondition!=null) ForCondition.traverseTopDown(visitor);
        if(ForAction!=null) ForAction.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ForInitializer!=null) ForInitializer.traverseBottomUp(visitor);
        if(ForCondition!=null) ForCondition.traverseBottomUp(visitor);
        if(ForAction!=null) ForAction.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ForStart(\n");

        if(ForInitializer!=null)
            buffer.append(ForInitializer.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForCondition!=null)
            buffer.append(ForCondition.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForAction!=null)
            buffer.append(ForAction.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ForStart]");
        return buffer.toString();
    }
}
