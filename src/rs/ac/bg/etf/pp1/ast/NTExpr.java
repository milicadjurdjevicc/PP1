// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class NTExpr extends Expr {

    private NonternaryExpr NonternaryExpr;

    public NTExpr (NonternaryExpr NonternaryExpr) {
        this.NonternaryExpr=NonternaryExpr;
        if(NonternaryExpr!=null) NonternaryExpr.setParent(this);
    }

    public NonternaryExpr getNonternaryExpr() {
        return NonternaryExpr;
    }

    public void setNonternaryExpr(NonternaryExpr NonternaryExpr) {
        this.NonternaryExpr=NonternaryExpr;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(NonternaryExpr!=null) NonternaryExpr.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(NonternaryExpr!=null) NonternaryExpr.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(NonternaryExpr!=null) NonternaryExpr.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("NTExpr(\n");

        if(NonternaryExpr!=null)
            buffer.append(NonternaryExpr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [NTExpr]");
        return buffer.toString();
    }
}
