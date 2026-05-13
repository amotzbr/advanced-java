
public class OperatorToken implements  Token {
    private char operator;
    public OperatorToken(char operator){
        this.operator=operator;
    }

    public char getOperator() {
        return operator;
    }

    @Override
    public String toString() {
        return Character.toString(operator);
    }
}
