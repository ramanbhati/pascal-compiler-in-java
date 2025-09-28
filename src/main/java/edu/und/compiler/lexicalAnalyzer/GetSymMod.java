package edu.und.compiler.lexicalAnalyzer;

import java.util.HashMap;
import java.util.Map;

public class GetSymMod {
    String identifierRegEx = "^[a-zA-Z]+[0-9a-zA-Z]*";
    String quotedStringRegex = "'[a-zA-Z0-9 ]*'";
    String numberRegex = "[0-9]+";
    String commentRegex = "{[\\w\\s\\D]*}";
    String litcharRegex = "^[a-z]$";


    Map<String, String> keywordMap = new HashMap<>(){{
        put("and", "andsym");
        put("array", "arraysym");
        put("begin", "beginsym");
        put("char", "charsym");
        put("div", "divsym");
        put("do", "dosym");
        put("else", "elsesym");
        put("end", "endsym");
        put("if", "ifsym");
        put("integer", "integersym");
        put("mod", "modsym");
        put("not", "notsym");
        put("or", "orsym");
        put("of", "ofsym");
        put("procedure", "proceduresym");
        put("program", "programsym");
        put("read", "readsym");
        put("readln", "readlnsym");
        put("then", "thensym");
        put("var", "varsym");
        put("while", "whilesym");
        put("write", "writesym");
        put("writeln", "writelnsym");
    }};

    Map<String, String> separatingOperatorMap = new HashMap<>() {{
        put(":=", "assign");
        put(":", "colon");
        put(";", "semicolon");
        put(",", "comma");
        put("=", "equal");
        put("(", "lparen");
        put("[.", "lbrack");
        put(")", "rparen");
        put(".]", "rbrack");
        put(".", "period");
    }};

    Map<String, String> conditionalOperatorMap = new HashMap<>(){{
        put("+", "plus");
        put("-", "minus");
        put("*", "times");
        put("<", "less");
        put("<=", "lessequal");
        put("<>", "notequal");
        put(">", "greater");
        put(">=", "greaterequal");
    }};


    public Map<String, String> parseLine(String inputLine) {
        Map<String, String> outputLineMap = new HashMap<>();
        String potentialToken = "";
        for (int i = 0; i < inputLine.length(); i++) {
            String currentChar = String.valueOf(inputLine.charAt(i));
            if (currentChar.equals(" ")) {
                potentialToken = "";
            } else if (conditionalOperatorMap.get(currentChar) != null) {
                potentialToken = currentChar;
                int nextCharIndex = i + 1;

                potentialToken = potentialToken.concat(String.valueOf(inputLine.charAt(nextCharIndex)));
                String operatorKey = conditionalOperatorMap.get(potentialToken);
                if (operatorKey != null) {
                    outputLineMap.put(operatorKey, potentialToken);
                    i += 1;
                } else {
                    outputLineMap.put(conditionalOperatorMap.get(currentChar), currentChar);
                }
            } else if (currentChar.equals("'")) {
                int nextIndexOfQuote = inputLine.indexOf('\'', i + 1);
                potentialToken = inputLine.substring(i, nextIndexOfQuote + 1);
                i = nextIndexOfQuote;
                outputLineMap.put("quotestring", potentialToken);
                potentialToken = "";
            } else {
                String separatingToken = separatingOperatorMap.get(currentChar);
                if (separatingToken == null) {
                    potentialToken = potentialToken.concat(currentChar);
                    String keywordKey = keywordMap.get(potentialToken);
                    if (keywordKey != null) {
                        outputLineMap.put(keywordKey, potentialToken);
                    }
                } else {
                    if (potentialToken.matches(identifierRegEx)) {
                        outputLineMap.put("identifier", potentialToken);
                        potentialToken = "";
                    }
                    outputLineMap.put(separatingToken, currentChar);
                }
            }
        }
        return outputLineMap;
    }
}
