package ast;

public class StmPrintStr extends Stm{

    public final Exp exp;

    public StmPrintStr(Exp exp) {
        this.exp = exp;
    }

    @Override
    public void compile() {
        exp.compile();
        emit("push 4", "sysc");
    }
}
