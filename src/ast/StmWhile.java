package ast;

public class StmWhile extends Stm{

    Exp condition;

    StmBody body;

    public StmWhile(Exp condition, StmBody body) {
        this.condition = condition;
        this.body = body;
    }

    @Override

    public void compile() {

        String startL = AST.freshName("loop_start");
        emit(startL + ":");


        condition.compile();

        String endL = AST.freshName("loop_end");
        emit("push " + endL);
        emit("jump_z");

        body.compile();

        emit("push " + startL);
        emit("jump");
        emit( endL + ":");

       /* String startL = AST.freshName("LOOP_START");
        String endL = AST.freshName("LOOP_END");
        emit(startL + ":");
        //emit("push" + startL);
        condition.compile();
        emit("test_z", endL);
        body.compile();
        emit("jump", startL);
        emit(endL + ":"); */



    }
}
