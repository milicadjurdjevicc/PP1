// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class MultipleFactCondition extends CondFact {

    private NonternaryExpr NonternaryExpr;
    private RelOp RelOp;
    private NonternaryExpr NonternaryExpr1;

    public MultipleFactCondition (NonternaryExpr NonternaryExpr, RelOp RelOp, NonternaryExpr NonternaryExpr1) {
        this.NonternaryExpr=NonternaryExpr;
        if(NonternaryExpr!=null) NonternaryExpr.setParent(this);
        this.RelOp=RelOp;
        if(RelOp!=null) RelOp.setParent(this);
        this.NonternaryExpr1=NonternaryExpr1;
        if(NonternaryExpr1!=null) NonternaryExpr1.setParent(this);
    }

    public NonternaryExpr getNonternaryExpr() {
        return NonternaryExpr;
    }

    public void setNonternaryExpr(NonternaryExpr NonternaryExpr) {
        this.NonternaryExpr=NonternaryExpr;
    }

    public RelOp getRelOp() {
        return RelOp;
    }

    public void setRelOp(RelOp RelOp) {
        this.RelOp=RelOp;
    }

    public NonternaryExpr getNonternaryExpr1() {
        return NonternaryExpr1;
    }

    public void setNonternaryExpr1(NonternaryExpr NonternaryExpr1) {
        this.NonternaryExpr1=NonternaryExpr1;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(NonternaryExpr!=null) NonternaryExpr.accept(visitor);
        if(RelOp!=null) RelOp.accept(visitor);
        if(NonternaryExpr1!=null) NonternaryExpr1.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(NonternaryExpr!=null) NonternaryExpr.traverseTopDown(visitor);
        if(RelOp!=null) RelOp.traverseTopDown(visitor);
        if(NonternaryExpr1!=null) NonternaryExpr1.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(NonternaryExpr!=null) NonternaryExpr.traverseBottomUp(visitor);
        if(RelOp!=null) RelOp.traverseBottomUp(visitor);
        if(NonternaryExpr1!=null) NonternaryExpr1.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MultipleFactCondition(\n");

        if(NonternaryExpr!=null)
            buffer.append(NonternaryExpr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(RelOp!=null)
            buffer.append(RelOp.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(NonternaryExpr1!=null)
            buffer.append(NonternaryExpr1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MultipleFactCondition]");
        return buffer.toString();
    }
}
