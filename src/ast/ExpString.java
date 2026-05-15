package ast;

public class ExpString extends Exp {
    public final String name;

    public ExpString(String name) {
        this.name = name;
    }

    @Override
    public void compile() {
        emit("push " + name);
        emit("load"); // need to create one without load
        AST.recordVariable(name);
    }

}
