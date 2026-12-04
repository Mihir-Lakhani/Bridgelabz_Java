package TDD;

/*
 * Problem: Check whether a given number is even.
 * Write tests for even, odd, zero, and negative numbers.
 */
public class EvenNumberChecker {
    public boolean isEven(int number) {
        // An even number leaves no remainder when divided by 2.
        return number % 2 == 0;
    }
}
