/*
 * Problem: Model a library and one of its members.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SelfProblems;

public class LibraryMembers {
    static class Member {
        String name;
        Member(String name) { this.name = name; }
    }

    static class Library {
        Member member;
        Library(Member member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("Library contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        Member first = new Member("Kiran");
        Library second = new Library(first);
        second.show();
    }
}
