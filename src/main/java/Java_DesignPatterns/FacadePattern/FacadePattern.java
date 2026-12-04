/*
Problem: Write a Java program for facade pattern.
*/

package Java_DesignPatterns.FacadePattern;

import java.util.*;

class AccountService{
    void checkAccount(String acc){
        System.out.println("Checking account : " + acc);
    }
}

class BalanceService{
    void checkAccount(String acc){
        System.out.println("Checking account : " + acc);
    }
}

class TransferService{
    void checkAccount(String acc){
        System.out.println("Checking account : " + acc);
    }
}
public class FacadePattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

    }
}