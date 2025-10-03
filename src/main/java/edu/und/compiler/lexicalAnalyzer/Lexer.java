package edu.und.compiler.lexicalAnalyzer;

import org.apache.commons.math3.util.Pair;

import java.util.*;

public class Lexer {
    String identifierRegEx = "^[a-z|A-Z]+[0-9a-zA-Z]*";
    String numberRegex = "^[0-9]*$";

    private List<Pair<String, String>> OUTPUT_LINE_TOKENS = new ArrayList<>();

    Map<String, String> reservedKeywordMap = new HashMap<>(){{
        put("and", "andsym");
        put("array", "arraysym");
        put("begin", "beginsym");
        put("char", "charsym");
        put("div", "divsym");
        put("do", "dosym");
        put("else", "elsesym");
        put("end", "endsym");
        put("function", "functionsym");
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
        put("{", "comment");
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

    public List<Pair<String, String>> parseLine(String inputLine, int lineNo) {
        String potentialToken = "";
        OUTPUT_LINE_TOKENS = new ArrayList<>();
        int colNo = 1;
        for (int i = 0; i < inputLine.length(); i++) {
            String currentChar = String.valueOf(inputLine.charAt(i));

            String conditionalCurrentChar = conditionalOperatorMap.get(currentChar);
            String separatingCurrentChar = separatingOperatorMap.get(currentChar);
            potentialToken = potentialToken.trim();

            if ((currentChar.equals("{")) || (currentChar.equals("/") && String.valueOf(inputLine.charAt(i + 1)).equals("/"))) {
                checkPotentialTokenForMatch(potentialToken,  lineNo, colNo);
                potentialToken = "";
                break;
            } else if (conditionalCurrentChar != null || separatingCurrentChar != null || currentChar.equals(" ") || currentChar.equals("'")) {
                checkPotentialTokenForMatch(potentialToken, lineNo, colNo);
                potentialToken = "";
                if (conditionalCurrentChar != null) {
                    int nextCharIndex = i + 1;
                    String combinedConditionalChars = currentChar.concat(String.valueOf(inputLine.charAt(nextCharIndex)));
                    String operatorKey = conditionalOperatorMap.get(combinedConditionalChars);
                    if (operatorKey != null) {
                        OUTPUT_LINE_TOKENS.add(new Pair<>("✅" + operatorKey, combinedConditionalChars));
                        i += 1;
                    } else {
                        OUTPUT_LINE_TOKENS.add(new Pair<>("✅" + conditionalOperatorMap.get(currentChar), currentChar));
                    }
                    potentialToken = "";
                }
                if (separatingCurrentChar != null) {
                    String operatorKey = "";
                    if (i + 1 < inputLine.length()) {
                        operatorKey = separatingOperatorMap.get(currentChar + inputLine.charAt(i + 1));
                    }
                    if (operatorKey != null && !operatorKey.isEmpty()) {
                        OUTPUT_LINE_TOKENS.add(new Pair<>("✅" + operatorKey, currentChar + inputLine.charAt(i + 1)));
                        i += 1;
                    } else {
                        OUTPUT_LINE_TOKENS.add(new Pair<>("✅" + separatingCurrentChar, currentChar));
                    }
                    potentialToken = "";
                }
                if (currentChar.equals("'")) {
                    int nextIndexOfQuote = inputLine.indexOf('\'', i + 1);
                    OUTPUT_LINE_TOKENS.add(new Pair<>("✅quotestring", inputLine.substring(i, nextIndexOfQuote + 1)));
                    i = nextIndexOfQuote;
                    potentialToken = "";
                }
            } else {
                potentialToken = potentialToken.concat(currentChar);
                if (i == inputLine.length() - 1) {
                    checkPotentialTokenForMatch(potentialToken, lineNo, colNo);
                }
            }
            colNo += 1;
        }
        return OUTPUT_LINE_TOKENS;
    }

    private void checkPotentialTokenForMatch(String potentialToken, int lineNo, int colNo) {
        if (potentialToken.isEmpty()) {
            return;
        }
        potentialToken = potentialToken.trim();
        String reservedKeywordKey = reservedKeywordMap.get(potentialToken);
        if (reservedKeywordKey != null) {
            OUTPUT_LINE_TOKENS.add(new Pair<>("✅" + reservedKeywordKey, potentialToken));
        } else if (potentialToken.matches(identifierRegEx)) {
            OUTPUT_LINE_TOKENS.add(new Pair<>("✅identifier", potentialToken));
        } else if (potentialToken.matches(numberRegex)) {
            OUTPUT_LINE_TOKENS.add(new Pair<>("✅number", potentialToken));
        } else {
            int colIndex = colNo - potentialToken.length();
            OUTPUT_LINE_TOKENS.add(new Pair<>("⛔️error in line " + lineNo + " col " + colIndex + ", invalid identifier: ", potentialToken));
        }
    }
}
