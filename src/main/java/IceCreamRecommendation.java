import java.util.HashMap;

/*
    This class is used to store the sales
    of ice cream flavors in a collection.
    The collection is then used to recommend
    the three most popular flavor to the user.
    The collection is sorted in descending order
    by the number of sales as soon as an item is added.
    Each entry in the collection for sales
    consists of the flavour and the number of items sold.
 */
public class IceCreamRecommendation {

    //   Declare a HashMap to  store the permitted flavours. Do not initialize it here.
    //         Do not initialize it here.
    //         The permitted flavours are:
    //         Vanilla, Strawberry, Chocolate, Mint and Coffee.
    //         The age range is passed as a parameter to the method to recommend a flavour based on age passed.
    //         If the age is not within the range, the method should return "Invalid Age".
    //         The method should return the preferred flavour based on the age passed.
    //         The method should not modify the collection.
    private HashMap<String, String> permittedFlavours;





    //      // Declare a HashMap to store the sales of different flavours
    //    //        Do not initialize it here. We will initialize it later in the constructor4
    private HashMap<String, Integer> sales;


    public IceCreamRecommendation() {
        // Initialize the collection for permitted flavours with 5 flavours Vanilla,
        //         Strawberry, Chocolate, Mint and Coffee.
        //         Place the permitted flavours collection within preferred flavours for age limits
        //         When Age Range: 1- 20 then preferred flavour is Chocolate
        //         When Age Range: 21-30 then preferred flavour is Vanilla
        //         When Age Range: 30-50 then preferred flavour is Strawberry
        //         When Age Range: 50-60 then preferred flavour is Mint
        //         When Age Range: 60+   then  preferred flavour is Coffee
        //         The age range is passed as a parameter to the method to recommend a flavour based on age passed.
        //         If the age is not within the range, the method should return "Invalid Age".
        //         The method should return the preferred flavour based on the age passed.
        //         The method should not modify the collection.
        permittedFlavours = new HashMap<String, String>();
        permittedFlavours.put("Vanilla", "1-20");
        permittedFlavours.put("Strawberry", "21-30");
        permittedFlavours.put("Chocolate", "30-50");
        permittedFlavours.put("Mint", "50-60");
        permittedFlavours.put("Coffee", "60+");



        // Initialize the collection for sales to an empty collection
        sales = new HashMap<String, Integer>();



    }


    //  Create a method to add data for a sale with flavour and number of items sold
    //         The method should add the data to the collection
    //         The method should also sort the collection in descending order by the number of sales
    //         The method should not modify the collection if the flavour is not permitted
   // The method must transform the string with its first letter in uppercase and the rest in lowercase.
    // The method must be case-sensitive for the entered string.
    public void addSale(String flavour, int numberOfItems) {
        flavour = flavour.substring(0, 1).toUpperCase() + flavour.substring(1).toLowerCase();
        if (permittedFlavours.containsKey(flavour)) {
            if (sales.containsKey(flavour)) {
                sales.put(flavour, sales.get(flavour) + numberOfItems);
            } else {
                sales.put(flavour, numberOfItems);
            }
        } else {
            System.out.println("Invalid flavour");
        }
    }






    //  Create a method to extract the top three flavours from the items in the collection
    //  and return them as an array of strings.
    //  The method should return an array of strings with the top three flavours.
    //  If there are less than three flavours, the method should return all the flavours.
    //  The method should also sort the collection in descending order by the number of sales.
    //  The method should not modify the collection.
    public String[] getTopThreeFlavours() {
        String[] topThreeFlavours = new String[3];
        int i = 0;
        for (String flavour : sales.keySet()) {
            if (i == 3) {
                break;
            }
            topThreeFlavours[i] = flavour;
            i++;
        }
        return topThreeFlavours;
    }



    //  Create a method to recommend a flavour based on age passed
    //        The method should return the preferred flavour based on the age passed.
    //         The method should not modify the collection.
    public String recommendFlavour(int age) {
        if (age >= 1 && age <= 20) {
            return "Chocolate";
        } else if (age >= 21 && age <= 30) {
            return "Vanilla";
        } else if (age >= 31 && age <= 50) {
            return "Strawberry";
        } else if (age >= 51 && age <= 60) {
            return "Mint";
        } else if (age >= 61) {
            return "Coffee";
        } else {
            return "Invalid Age";
        }
    }



    //  Create a method to list all the sales in the collection
    //         The method should print the sales in the collection
    //         The method should not modify the collection.
    // If the list sales option is entered and it is empty, a message will be displayed saying that it is empty.
    public void listSales() {
        if (sales.isEmpty()) {
            System.out.println("No sales recorded");
        } else {
            for (String flavour : sales.keySet()) {
                System.out.println(flavour + ": " + sales.get(flavour));
            }
        }
    }
}
