package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        public static void main(String[] args) {
            RealEstate re1 = new RealEstate("Budapest", 1000, 80, 3, RealEstate.Genre.FAMILYHOUSE);
            System.out.println("RealEstate Test:");
            System.out.println(re1);

            re1.makeDiscount(10);
            System.out.println("After 10% discount: " + re1);

            Panel panel1 = new Panel("Debrecen", 1200, 60, 2, RealEstate.Genre.CONDOMINIUM, 1, true);
            Panel panel2 = new Panel("Debrecen", 1200, 60, 2, RealEstate.Genre.CONDOMINIUM, 10, false);

            System.out.println("\nPanel Tests:");
            System.out.println(panel1);
            System.out.println(panel2);

            System.out.println("Has same amount? " + panel1.hasSameAmount(panel2));
            System.out.println("Room price for panel1: " + panel1.roomPrice());
        }
}