// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class ReadStatement implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private LDesignator LDesignator;

    public ReadStatement (LDesignator LDesignator) {
        this.LDesignator=LDesignator;
        if(LDesignator!=null) LDesignator.setParent(this);
    }

    public LDesignator getLDesignator() {
        return LDesignator;
    }

    public void setLDesignator(LDesignator LDesignator) {
        this.LDesignator=LDesignator;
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
        if(LDesignator!=null) LDesignator.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(LDesignator!=null) LDesignator.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(LDesignator!=null) LDesignator.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ReadStatement(\n");

        if(LDesignator!=null)
            buffer.append(LDesignator.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ReadStatement]");
        return buffer.toString();
    }
}
