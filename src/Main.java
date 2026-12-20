import Models.ClothingProduct;
import Models.ElectronicProduct;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter product name: ");
        String productName = input.nextLine();

        System.out.print("Enter product code: ");
        String productCode = input.nextLine();
        if (productCode.toUpperCase().contains("PRD")) {
            System.out.print("Enter product price: ");
            double price = input.nextDouble();
            if (productName.contains("Lap")) {
                System.out.print("Enter product warranty: ");
                byte warranty = input.nextByte();

                ElectronicProduct laptop = new ElectronicProduct(productName, productCode, price, warranty);
                System.out.println(laptop.toString());
            } else {
                System.out.print("Enter product size: ");
                String size = input.nextLine();
                System.out.print("Enter product material: ");
                String material = input.nextLine();

                ClothingProduct tShirt = new ClothingProduct(productName, productCode, price, size, material);
                System.out.println(tShirt.toString());
            }
        } else {
            System.out.print("Product code must start with PRD !!");
        }

    }
}