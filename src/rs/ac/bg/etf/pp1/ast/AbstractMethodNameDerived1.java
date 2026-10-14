// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class AbstractMethodNameDerived1 extends AbstractMethodName {

    private Abstract Abstract;
    private ReturnType ReturnType;
    private MethodName MethodName;

    public AbstractMethodNameDerived1 (Abstract Abstract, ReturnType ReturnType, MethodName MethodName) {
        this.Abstract=Abstract;
        if(Abstract!=null) Abstract.setParent(this);
        this.ReturnType=ReturnType;
        if(ReturnType!=null) ReturnType.setParent(this);
        this.MethodName=MethodName;
        if(MethodName!=null) MethodName.setParent(this);
    }

    public Abstract getAbstract() {
        return Abstract;
    }

    public void setAbstract(Abstract Abstract) {
        this.Abstract=Abstract;
    }

    public ReturnType getReturnType() {
        return ReturnType;
    }

    public void setReturnType(ReturnType ReturnType) {
        this.ReturnType=ReturnType;
    }

    public MethodName getMethodName() {
        return MethodName;
    }

    public void setMethodName(MethodName MethodName) {
        this.MethodName=MethodName;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Abstract!=null) Abstract.accept(visitor);
        if(ReturnType!=null) ReturnType.accept(visitor);
        if(MethodName!=null) MethodName.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Abstract!=null) Abstract.traverseTopDown(visitor);
        if(ReturnType!=null) ReturnType.traverseTopDown(visitor);
        if(MethodName!=null) MethodName.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Abstract!=null) Abstract.traverseBottomUp(visitor);
        if(ReturnType!=null) ReturnType.traverseBottomUp(visitor);
        if(MethodName!=null) MethodName.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("AbstractMethodNameDerived1(\n");

        if(Abstract!=null)
            buffer.append(Abstract.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ReturnType!=null)
            buffer.append(ReturnType.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(MethodName!=null)
            buffer.append(MethodName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [AbstractMethodNameDerived1]");
        return buffer.toString();
    }
}
