import java_cup.runtime.Symbol;

%%

%class Lexer
%unicode
%cup
%line
%column

%{

// This is helpers to create tokens with line info
private Symbol symbol(int type) {
  return new Symbol(type, yyline+1, yycolumn+1);
}
private Symbol symbol(int type, Object value) {
  return new Symbol(type, yyline+1, yycolumn+1, value);
}

%}

%%

// ignore whitespace and comments
[\t\r\n ]+                { }
"//".*                    { }

// using keywords
"config"                  { return symbol(sym.CONFIG); }
"base_url"                { return symbol(sym.BASE_URL); }
"header"                  { return symbol(sym.HEADER); }
"let"                     { return symbol(sym.LET); }
"test"                    { return symbol(sym.TEST); }
"GET"                     { return symbol(sym.GET); }
"POST"                    { return symbol(sym.POST); }
"PUT"                     { return symbol(sym.PUT); }
"DELETE"                  { return symbol(sym.DELETE); }
"expect"                  { return symbol(sym.EXPECT); }
"status"                  { return symbol(sym.STATUS); }
"body"                    { return symbol(sym.BODY); }
"contains"                { return symbol(sym.CONTAINS); }

// Symbols
"{"                       { return symbol(sym.LBRACE); }
"}"                       { return symbol(sym.RBRACE); }
"="                       { return symbol(sym.EQ); }
";"                       { return symbol(sym.SEMI); }

// Literals
[0-9]+                    { return symbol(sym.NUMBER, Integer.parseInt(yytext())); }
\"([^\"\\]|\\.)*\"        {
                            String text = yytext();
                            String unquoted = text.substring(1, text.length() - 1);
                            return symbol(sym.STRING, unquoted);
                          }

[A-Za-z_][A-Za-z0-9_]*    { return symbol(sym.IDENT, yytext()); }

// error handling
.                         { throw new Error("Unexpected character: " + yytext() +
                                            " at line " + (yyline+1)); }
