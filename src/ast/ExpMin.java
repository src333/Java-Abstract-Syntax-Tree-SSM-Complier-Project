package ast;

public class ExpMin extends Exp{

    private Exp e1;
    private Exp e2;

    public ExpMin(Exp e1, Exp e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    @Override
    public void compile() {
        e1.compile();
        e2.compile();
        emit("sub");
    }
}
