/*
Problem: Calculate the average of Sam's marks.
*/

public class AvgOfSamMarks {
    // Run the example and print its result.
    public static void main(String[] args){

        String name = "Sam";

        int Maths_marks = 94;

        int Phy_marks = 95;

        int Chem_marks = 96;

        double Avg_marks = (Maths_marks + Phy_marks + Chem_marks)/3.0;

        System.out.println(name + "'s average mark in PCM is " + Avg_marks);
    }
}
