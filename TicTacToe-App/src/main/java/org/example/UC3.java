package org.example;
import java.util.Scanner;

public class UC3 {
    public static void main(String[] args){
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
    }
    static int getUserSlot() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter slot between 1 and 9: ");
        int userSlot = input.nextInt();
        return userSlot;
    }
}
