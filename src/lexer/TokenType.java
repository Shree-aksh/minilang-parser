package src.lexer;

public enum TokenType {
    // Keywords
    LET, PRINT,
    // Identifiers & literals
    IDENT, NUMBER,
    // Operators
    PLUS, MINUS, STAR, SLASH,
    EQUAL,
    // Symbols
    LPAREN, RPAREN, SEMICOLON,

    EOF
}

