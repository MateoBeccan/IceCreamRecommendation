import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;


        //  Initialize an object the class IceCreamRecommendation
        IceCreamRecommendation iceCreamRecommendation = new IceCreamRecommendation();



        //  Create a menu based system to
        //          utilize the object of the IceCreamRecommendation class for:
        //          1. To list the sales
        //          2. To add the sales. When adding the sales:
        //               a. list the flavours available
        //               b. Then get the input for the flavour
        //               c. If an invalid flavour number is entered do not store. Give a message
        //               d. if the flavour is valid, store it and give a message.
        //          3. List the top three flavours by calling the method to list
        //             the top three flavours
        //          4. Input the age of the customer and suggest the recommended ice
        //             cream flavour.
        //          5. Exit the program by exit(0)
        //      When getting input using Scanner, ensure that the buffer is cleared
        //      and does not skip input.
        // If a character string is entered in the menu options, an error message is displayed so that the program does not crash.
        while (choice != 5) {
            System.out.println("1. List the sales");
            System.out.println("2. Add the sales");
            System.out.println("3. List the top three flavours");
            System.out.println("4. Recommend a flavour");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice");
                continue;
            }
            switch (choice) {
                case 1:
                    iceCreamRecommendation.listSales();
                    break;
                case 2:
                    System.out.print("Enter the flavour: ");
                    String flavour = scanner.nextLine();
                    System.out.print("Enter the number of items sold: ");
                    int numberOfItems = Integer.parseInt(scanner.nextLine());
                    iceCreamRecommendation.addSale(flavour, numberOfItems);
                    break;
                case 3:
                    String[] topThreeFlavours = iceCreamRecommendation.getTopThreeFlavours();
                    for (String topThreeFlavour : topThreeFlavours) {
                        System.out.println(topThreeFlavour);
                    }
                    break;
                case 4:
                    System.out.print("Enter the age: ");
                    int age = Integer.parseInt(scanner.nextLine());
                    System.out.println(iceCreamRecommendation.recommendFlavour(age));
                    break;
                case 5:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }


    }
}