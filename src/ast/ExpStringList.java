package ast;
import java.util.List;

public class ExpStringList extends Exp {
    public final String name;

    public ExpStringList(String name) {
        this.name = name;
    }

    @Override
    public void compile() {
        emit("push " + name);
        AST.recordVariable(name);


    }

}