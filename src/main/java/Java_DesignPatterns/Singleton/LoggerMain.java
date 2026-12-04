/*
Problem: Show how the singleton pattern works with a small example.
Input: Sample values created in the main method.
Work: Create objects and call their methods.
Result: The answer is printed in the console.
*/

package Java_DesignPatterns.Singleton;

import java.util.*;


class Logger{

    private static Logger instance;
    private static String message;
    private Logger(){

    }

    // Return instance.
    static Logger getInstance(){
        if (instance == null){
            instance = new Logger();
        }
        return instance;
    }

    void log(String message){
        Logger.message = message;
    }

    // Return message.
    public static String getMessage() {
        return message;
    }
}

public class LoggerMain {
    // Run the example and print its result.
    public static void main(String[] args) {

        Logger newLog = Logger.getInstance();
        newLog.log("Hello this is the first instance");
        System.out.println(Logger.getMessage());
    }
}