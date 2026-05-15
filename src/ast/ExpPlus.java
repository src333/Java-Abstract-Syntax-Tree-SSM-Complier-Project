package ast;

public class ExpPlus extends Exp{

    private Exp one1;
    private Exp two2;

    public ExpPlus(Exp one1, Exp two2) {
        this.one1 = one1;
        this.two2 = two2;
    }

    @Override
    public void compile() {
        one1.compile();
        two2.compile();
        emit("add");
    }
}