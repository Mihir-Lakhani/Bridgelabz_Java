/*
Problem: Check adult eligibility and reject ages outside the valid range.
*/

package Java_JUNIT5_Practice_AgeValidator;


class AgeValidator {

    // Adults are at least 18 years old.
    boolean isAdult(int age){

        validateAge(age);

        return (age >= 18);
    }

    // Count the years left before age 18.
    int yearsUntilAdult(int age){

        if (isAdult(age)){
            return 0;

        }
        return (18 - age);
    }

    // Reject negative ages and ages above 120.
    void validateAge(int age){
        if (age < 0 || age > 120){
            throw new IllegalArgumentException("Age is Invalid");
        }
    }

}