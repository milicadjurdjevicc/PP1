// generated with ast extension for cup
// version 0.8
// 27/1/2026 17:36:37


package rs.ac.bg.etf.pp1.ast;

public class FunctionCallAction extends DesignatorStatement {

    private DDesignator DDesignator;
    private StartParams StartParams;
    private ActPars ActPars;

    public FunctionCallAction (DDesignator DDesignator, StartParams StartParams, ActPars ActPars) {
        this.DDesignator=DDesignator;
        if(DDesignator!=null) DDesignator.setParent(this);
        this.StartParams=StartParams;
        if(StartParams!=null) StartParams.setParent(this);
        this.ActPars=ActPars;
        if(ActPars!=null) ActPars.setParent(this);
    }

    public DDesignator getDDesignator() {
        return DDesignator;
    }

    public void setDDesignator(DDesignator DDesignator) {
        this.DDesignator=DDesignator;
    }

    public StartParams getStartParams() {
        return StartParams;
    }

    public void setStartParams(StartParams StartParams) {
        this.StartParams=StartParams;
    }

    public ActPars getActPars() {
        return ActPars;
    }

    public void setActPars(ActPars ActPars) {
        this.ActPars=ActPars;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DDesignator!=null) DDesignator.accept(visitor);
        if(StartParams!=null) StartParams.accept(visitor);
        if(ActPars!=null) ActPars.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DDesignator!=null) DDesignator.traverseTopDown(visitor);
        if(StartParams!=null) StartParams.traverseTopDown(visitor);
        if(ActPars!=null) ActPars.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DDesignator!=null) DDesignator.traverseBottomUp(visitor);
        if(StartParams!=null) StartParams.traverseBottomUp(visitor);
        if(ActPars!=null) ActPars.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FunctionCallAction(\n");

        if(DDesignator!=null)
            buffer.append(DDesignator.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StartParams!=null)
            buffer.append(StartParams.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ActPars!=null)
            buffer.append(ActPars.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FunctionCallAction]");
        return buffer.toString();
    }
}
