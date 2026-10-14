// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class SingleEnumConst extends EnumConstList {

    private EnumConstant EnumConstant;

    public SingleEnumConst (EnumConstant EnumConstant) {
        this.EnumConstant=EnumConstant;
        if(EnumConstant!=null) EnumConstant.setParent(this);
    }

    public EnumConstant getEnumConstant() {
        return EnumConstant;
    }

    public void setEnumConstant(EnumConstant EnumConstant) {
        this.EnumConstant=EnumConstant;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(EnumConstant!=null) EnumConstant.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumConstant!=null) EnumConstant.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumConstant!=null) EnumConstant.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("SingleEnumConst(\n");

        if(EnumConstant!=null)
            buffer.append(EnumConstant.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [SingleEnumConst]");
        return buffer.toString();
    }
}
