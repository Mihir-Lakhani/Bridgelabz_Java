/*
Problem: Return the same Singleton object on every request.
*/

package Java_DesignPatterns.Singleton;


public class Main {

    // Run the example and print its result.
    public static void main(String[] args){

        Singleton first = Singleton.getInstance();
        Singleton second = Singleton.getInstance();
        // Both variables should point to one object.
        System.out.println(first == second);


    }

}

class Singleton {

    private static Singleton instance;

    private Singleton(){

    }

    // Return instance.
    public static Singleton getInstance(){
        if (instance == null){
            instance = new Singleton();
        }
        return instance;
    }

}
