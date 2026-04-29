package org.example;
import java.util.Scanner;

public class tictactoe_uc3 {


        public static void main(String[] args) {
            int slot = getUserSlot();
            System.out.println("Slot entered: " + slot);
        }

        static int getUserSlot() {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter slot number (1-9): ");
            int Slot = sc.nextInt();

            return Slot;
        }

}
