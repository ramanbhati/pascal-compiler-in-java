package edu.und.compiler;

import edu.und.compiler.lexicalAnalyzer.GetSymMod;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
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
            Map<String, String> outputLineMap = getSymMod.parseLine(line);

            try {
                FileOutputStream fos = new FileOutputStream("output.txt", true);
                for (Map.Entry<String, String> entry: outputLineMap.entrySet()) {
                    String textToAppend = String.format("%s         %s\n", entry.getKey(), entry.getValue());
                    fos.write(textToAppend.getBytes());
                }
                fos.close();
            } catch (IOException e) {
                System.err.println("Error appending to file: " + e.getMessage());
            }
        }
        return "";
    }
}