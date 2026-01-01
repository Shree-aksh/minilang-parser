package src.lexer;

import java.util.ArrayList;
import java.util.List;

public class Lexer {

    private final String source;
    private int pos = 0;
    private final List<Token> tokens = new ArrayList<>();

    public Lexer(String source) {
        this.source = source;
    }

    public List<Token> tokenize() {
        while (!isAtEnd()) {
            char c = advance();

            switch (c) {
                case '+': tokens.add(new Token(TokenType.PLUS, "+")); break;
                case '-': tokens.add(new Token(TokenType.MINUS, "-")); break;
                case '*': tokens.add(new Token(TokenType.STAR, "*")); break;
                case '/': tokens.add(new Token(TokenType.SLASH, "/")); break;
                case '=': tokens.add(new Token(TokenType.EQUAL, "=")); break;
                case '(': tokens.add(new Token(TokenType.LPAREN, "(")); break;
                case ')': tokens.add(new Token(TokenType.RPAREN, ")")); break;
                case ';': tokens.add(new Token(TokenType.SEMICOLON, ";")); break;

                case ' ':
                case '\n':
                case '\t':
                    break; // ignore whitespace

                default:
                    if (Character.isDigit(c)) {
                        number(c);
                    } else if (Character.isLetter(c)) {
                        identifier(c);
                    } else {
                        throw new RuntimeException("Unexpected character: " + c);
                    }
            }
        }

        tokens.add(new Token(TokenType.EOF, ""));
        return tokens;
    }

    // -------- helper methods --------

    private void number(char first) {
        StringBuilder sb = new StringBuilder();
        sb.append(first);

        while (!isAtEnd() && Character.isDigit(peek())) {
            sb.append(advance());
        }

        tokens.add(new Token(TokenType.NUMBER, sb.toString()));
    }

    private void identifier(char first) {
        StringBuilder sb = new StringBuilder();
        sb.append(first);

        while (!isAtEnd() && Character.isLetterOrDigit(peek())) {
            sb.append(advance());
        }

        String text = sb.toString();

        if (text.equals("let")) {
            tokens.add(new Token(TokenType.LET, text));
        } else if (text.equals("print")) {
            tokens.add(new Token(TokenType.PRINT, text));
        } else {
            tokens.add(new Token(TokenType.IDENT, text));
        }
    }

    private char advance() {
        return source.charAt(pos++);
    }

    private char peek() {
        return source.charAt(pos);
    }

    private boolean isAtEnd() {
        return pos >= source.length();
    }
}
