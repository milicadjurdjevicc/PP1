// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class BoolConst extends TypeConstant {

    private Boolean boolConstVal;

    public BoolConst (Boolean boolConstVal) {
        this.boolConstVal=boolConstVal;
    }

    public Boolean getBoolConstVal() {
        return boolConstVal;
    }

    public void setBoolConstVal(Boolean boolConstVal) {
        this.boolConstVal=boolConstVal;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("BoolConst(\n");

        buffer.append(" "+tab+boolConstVal);
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [BoolConst]");
        return buffer.toString();
    }
}
