package ast;

public class StmAssignStr extends Stm {

    private String variableName;
    private ExpString expression1;

    public StmAssignStr(String variabeName, ExpString expression1) {
        this.variableName = variabeName;
        this.expression1 = expression1;
    }

    @Override
    public void compile() {
        emit("push " + variableName);
        emit("dup");
        expression1.compile();
        emit("swap");
        emit("store");
        for (char cha : expression1.name.toCharArray()){
            emit("push 1");
            emit("add");
            emit("dup");
            emit("push " + (int) cha);
            emit("swap");
            emit("store");
        }
        recordVariable(variableName);
    }
}
