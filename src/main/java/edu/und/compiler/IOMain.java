package edu.und.compiler;

import edu.und.compiler.lexicalAnalyzer.GetSymMod;
import org.apache.commons.math3.util.Pair;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
        GetSymMod getSymMod = new GetSymMod();
        BufferedReader reader =
                new BufferedReader(new FileReader(filePath));
        while ((line = reader.readLine()) != null) {
            List<Pair<String, String>> outputListTokens = getSymMod.parseLine(line);

            try {
                FileOutputStream fos = new FileOutputStream("output.txt", true);
                outputListTokens.forEach(token -> {
                    String textToAppend = String.format("%s         %s\n", token.getFirst(), token.getSecond());
                    try {
                        fos.write(textToAppend.getBytes());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
                fos.close();
            } catch (IOException e) {
                System.err.println("Error appending to file: " + e.getMessage());
            }
        }
        return "";
    }
}