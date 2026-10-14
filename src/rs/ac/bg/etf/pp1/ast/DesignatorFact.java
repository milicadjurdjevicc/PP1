// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class DesignatorFact extends Factor {

    private DDesignator DDesignator;

    public DesignatorFact (DDesignator DDesignator) {
        this.DDesignator=DDesignator;
        if(DDesignator!=null) DDesignator.setParent(this);
    }

    public DDesignator getDDesignator() {
        return DDesignator;
    }

    public void setDDesignator(DDesignator DDesignator) {
        this.DDesignator=DDesignator;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DDesignator!=null) DDesignator.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DDesignator!=null) DDesignator.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DDesignator!=null) DDesignator.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesignatorFact(\n");

        if(DDesignator!=null)
            buffer.append(DDesignator.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DesignatorFact]");
        return buffer.toString();
    }
}
