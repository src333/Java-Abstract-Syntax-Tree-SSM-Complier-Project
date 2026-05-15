package ast;

public class StmIf extends Stm {
    private Exp condition;
    private StmBody trueBody;
    private StmBody falseBody;

    public StmIf(Exp condition, StmBody trueBody , StmBody falseBody) {
        this.condition = condition;
        this.trueBody = trueBody;
        this.falseBody = falseBody;
    }

    @Override

    public void compile() {

        condition.compile();
        String startIf = AST.freshName("false_branch");
        emit("push " + startIf);
        emit("jump_z");
        trueBody.compile();
        String endIf = AST.freshName("ifend");
        emit("push " + endIf);
        emit("jump");
        emit(startIf + ":");
        falseBody.compile();
        emit(endIf + ":");




    }
}
