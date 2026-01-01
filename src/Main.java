package src;

import src.lexer.Lexer;
import src.lexer.Token;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String program = """
            let x = 10;
            let y = x + 5 * 2;
            print(y);
        """;

        Lexer lexer = new Lexer(program);
        List<Token> tokens = lexer.tokenize();

        for (Token t : tokens) {
            System.out.println(t);
        }
    }
}

