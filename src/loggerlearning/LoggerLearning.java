package loggerlearning;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggerLearning {

    private static final Logger logger = Logger.getLogger(LoggerLearning.class.getName());
    public static void main(String[] args) {
        logger.log(Level.INFO,"This is application Testing");
        LoggerLearning l = new LoggerLearning();
        l.helper();
    }

    private void helper(){
        logger.log(Level.INFO,"This is info from helper method");
    }
}
