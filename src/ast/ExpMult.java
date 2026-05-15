package ast;

public class ExpMult extends Exp {
    private Exp one1;
    private Exp two2;

    public ExpMult(Exp one1, Exp two2) {
        this.one1 = one1;
        this.two2 = two2;
    }

    public ExpMult(Exp one1) {
        this.one1 = one1;
    }


    @Override
    public void compile() {
        one1.compile();
        two2.compile();
        emit("mul");

    }
}