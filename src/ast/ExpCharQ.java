package ast;

public class ExpCharQ extends Exp{
    public final String name;

    public ExpCharQ(String name) {
        this.name = name;
    }

    @Override
    public void compile() {
        emit("push " + 63);


    }
}
