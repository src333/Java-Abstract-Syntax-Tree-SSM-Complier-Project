package ast;

public class StmAssign extends Stm {

    private String variableName;
    private Exp expression1;

    public StmAssign(String variabeName, Exp expression1) {
        this.variableName = variabeName;
        this.expression1 = expression1;
    }

    public Exp getExpression1() {
        return expression1;
    }

    @Override
    public void compile() {
        expression1.compile();
        emit( "push " + variableName);
        emit( "store");
        AST.recordVariable(variableName);
    }
}