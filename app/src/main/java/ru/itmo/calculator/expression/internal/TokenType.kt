package ru.itmo.calculator.expression.internal

enum class TokenType {
    PLUS,
    MINUS,
    STAR,
    SLASH,
    MODULO,
    EXPONENT,
    SQUARE_ROOT,
    ASSIGN,
    LN,
    LOG,

    EQUAL_EQUAL,
    NOT_EQUAL,
    GREATER,
    GREATER_EQUAL,
    LESS,
    LESS_EQUAL,
    BAR_BAR,
    AMP_AMP,

    COMMA,
    
    LEFT_PAREN,
    RIGHT_PAREN,

    NUMBER,
    IDENTIFIER,

    EOF

}