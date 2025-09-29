package edu.und.compiler.lexicalAnalyzer;

import org.apache.commons.math3.util.Pair;


import java.util.*;

public class GetSymMod {
    String identifierRegEx = "^[a-z|A-Z]+[0-9a-zA-Z]*";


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


    public List<Pair<String, String>> parseLine(String inputLine) {
        List<Pair<String, String>> outputLineTokens = new ArrayList<>();
        String potentialToken = "";
        for (int i = 0; i < inputLine.length(); i++) {
            String currentChar = String.valueOf(inputLine.charAt(i));
            if (currentChar.equals("/") && String.valueOf(inputLine.charAt(i + 1)).equals("/")) {
                break;
            } else if (conditionalOperatorMap.get(currentChar) != null) {
                potentialToken = currentChar;
                int nextCharIndex = i + 1;

                potentialToken = potentialToken.concat(String.valueOf(inputLine.charAt(nextCharIndex)));
                String operatorKey = conditionalOperatorMap.get(potentialToken);
                if (operatorKey != null) {
                    outputLineTokens.add(new Pair<>(operatorKey, potentialToken));
                    i += 1;
                } else {
                    outputLineTokens.add(new Pair<>(conditionalOperatorMap.get(currentChar), currentChar));
                }
            } else if (currentChar.equals("'")) {
                int nextIndexOfQuote = inputLine.indexOf('\'', i + 1);
                potentialToken = inputLine.substring(i, nextIndexOfQuote + 1);
                i = nextIndexOfQuote;
                outputLineTokens.add(new Pair<>("quotestring", potentialToken));
                potentialToken = "";
            } else {
                if (currentChar.equals(" ")) {
                    String keywordKey = keywordMap.get(potentialToken);
                    if (keywordKey != null) {
                        outputLineTokens.add(new Pair<>(keywordKey, potentialToken));
                    } else {
                        if (potentialToken.trim().matches(identifierRegEx)) {
                            outputLineTokens.add(new Pair<>("identifier", potentialToken));
                        }
                    }
                    potentialToken = "";
                }

                String separatingToken = separatingOperatorMap.get(currentChar);
                if (separatingToken == null) {
                    potentialToken = potentialToken.concat(currentChar);
                } else {
                    if (i + 1 < inputLine.length()) {
                        String operatorKey = separatingOperatorMap.get(currentChar + inputLine.charAt(i + 1));
                        if (operatorKey != null) {
                            outputLineTokens.add(new Pair<>(operatorKey, currentChar + inputLine.charAt(i + 1)));
                            i += 1;
                            continue;
                        }
                    }

                    String keywordKey = keywordMap.get(potentialToken);
                    if (keywordKey != null) {
                        outputLineTokens.add(new Pair<>(keywordKey, potentialToken));
                        outputLineTokens.add(new Pair<>(separatingToken, currentChar));
                        continue;
                    }
                    if (potentialToken.trim().matches(identifierRegEx)) {
                        outputLineTokens.add(new Pair<>("identifier", potentialToken));
                        potentialToken = "";
                    }
                    outputLineTokens.add(new Pair<>(separatingToken, currentChar));
                }

                if (inputLine.length() - 1 == i) {
                    String keywordKey = keywordMap.get(potentialToken);
                    if (keywordKey != null) {
                        outputLineTokens.add(new Pair<>(keywordKey, potentialToken));
                    }
                }
            }
        }
        return outputLineTokens;
    }
}
