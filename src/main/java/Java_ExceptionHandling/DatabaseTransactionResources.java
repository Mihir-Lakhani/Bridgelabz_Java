/*
Problem: Show how database transaction resources works with exception handling.
Input: Sample values created in the main method.
Work: Follow the behavior required by an interface.
Result: The answer is printed in the console.
*/

package Java_ExceptionHandling;

public class DatabaseTransactionResources {

    static class DatabaseConnection implements AutoCloseable {
        DatabaseConnection() {
            System.out.println("Database connection opened");
        }

        @Override
        public void close() {
            System.out.println("Database connection closed");
        }
    }

    static class DatabaseTransaction implements AutoCloseable {
        DatabaseTransaction() {
            System.out.println("Transaction started");
        }

        @Override
        public void close() {
            System.out.println("Transaction ended");
        }
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        // Run this work while handling possible errors.
        try (DatabaseConnection connection = new DatabaseConnection();
             DatabaseTransaction transaction = new DatabaseTransaction()) {
            System.out.println("Updating account balance");
            throw new RuntimeException("Update failed");
        // Handle the error and show what went wrong.
        } catch (RuntimeException e) {
            System.out.println("Handled: " + e.getMessage());
        }
    }
}
