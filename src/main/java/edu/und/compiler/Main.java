package edu.und.compiler;

import edu.und.compiler.lexicalAnalyzer.InputStreamHandler;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        // provide the support of entire file rather than one single code line
        try {
            InputStreamHandler inputStreamHandler = new InputStreamHandler();
        } catch (Exception e) {
            logger.severe("could not handle the input stream" + e.getMessage());
        }

    }
}