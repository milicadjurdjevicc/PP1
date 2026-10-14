// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class PrintStatement implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private PrintArgument PrintArgument;

    public PrintStatement (PrintArgument PrintArgument) {
        this.PrintArgument=PrintArgument;
        if(PrintArgument!=null) PrintArgument.setParent(this);
    }

    public PrintArgument getPrintArgument() {
        return PrintArgument;
    }

    public void setPrintArgument(PrintArgument PrintArgument) {
        this.PrintArgument=PrintArgument;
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
        if(PrintArgument!=null) PrintArgument.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(PrintArgument!=null) PrintArgument.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(PrintArgument!=null) PrintArgument.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("PrintStatement(\n");

        if(PrintArgument!=null)
            buffer.append(PrintArgument.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [PrintStatement]");
        return buffer.toString();
    }
}
