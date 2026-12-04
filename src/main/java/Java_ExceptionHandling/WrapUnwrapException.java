/*
Problem: Show how the wrap unwrap exception case works in Java.
*/

package Java_ExceptionHandling;

public class WrapUnwrapException {

    static void readNumber() throws DataProcessingException {
        // Run this work while handling possible errors.
        try {
            Integer.parseInt("not-a-number");
        // Handle the error and show what went wrong.
        } catch (NumberFormatException e) {
            throw new DataProcessingException("Could not read the number", e);
        }
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        try {
            readNumber();
        } catch (DataProcessingException e) {
            System.out.println(e.getMessage());
            System.out.println("Original error: " + e.getCause().getClass().getSimpleName());
        }
    }
}

class DataProcessingException extends Exception {
    DataProcessingException(String message, Throwable cause) {

        super(message, cause);

    }
}
