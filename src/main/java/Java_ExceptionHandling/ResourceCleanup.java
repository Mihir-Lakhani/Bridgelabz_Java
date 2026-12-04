/*
Problem: Show how resource cleanup works with exception handling.
*/

package Java_ExceptionHandling;

public class ResourceCleanup {

    static class SimpleConnection implements AutoCloseable {
        SimpleConnection() {
            System.out.println("Connection opened");
        }

        void runTask() {
            System.out.println("Task started");
            throw new RuntimeException("Task failed");
        }

        @Override
        public void close() {
            System.out.println("Connection closed");
        }
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        // Run this work while handling possible errors.
        try (SimpleConnection connection = new SimpleConnection()) {
            connection.runTask();
        // Handle the error and show what went wrong.
        } catch (RuntimeException e) {
            System.out.println("Handled: " + e.getMessage());
        }
    }
}
