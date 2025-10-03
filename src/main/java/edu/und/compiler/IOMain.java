package edu.und.compiler;

import edu.und.compiler.lexicalAnalyzer.Lexer;
import org.apache.commons.math3.util.Pair;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;

public class IOMain {
    private static final Logger logger = Logger.getLogger(IOMain.class.getName());

    public static void main(String[] args) {
        // provide the support of entire file rather than one single code line
        try {
            String pascalCode = parseInputFile(args[0]);
            logger.info("input code: " + pascalCode);
        } catch (Exception e) {
            logger.severe("could not handle the input stream" + e.getMessage());
        }

    }

    public static String parseInputFile(String filePath) throws IOException {
        String line;
        String FILE_PATH = "bad_output.txt";
        Lexer lexer = new Lexer();
        new FileOutputStream(FILE_PATH).close();
        BufferedReader reader =
                new BufferedReader(new FileReader(filePath));
        int lineNo = 1;
        while ((line = reader.readLine()) != null) {
            try {
                FileOutputStream fos = new FileOutputStream(FILE_PATH, true);
                try {
                    List<Pair<String, String>> outputListTokens = lexer.parseLine(line, lineNo);
                    int totalWidth = 60;
                    outputListTokens.forEach(token -> {
                        int padding = totalWidth - token.getFirst().length() - token.getSecond().length();
                        String textToAppend = String.format("%-" + (token.getFirst().length() + padding) + "s%s%n", token.getFirst(), token.getSecond());
                        try {
                            fos.write(textToAppend.getBytes());
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });
                } catch (IllegalArgumentException e) {
                    fos.write(e.getMessage().getBytes());
                    throw e;
                }
                fos.close();
            } catch (IOException e) {
                System.err.println("Error appending to file: " + e.getMessage());
            }
            lineNo += 1;
        }
        return "";
    }
}