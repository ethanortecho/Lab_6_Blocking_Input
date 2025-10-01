import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);


        double gallons = 0;
        boolean validGallons = false;
        do {
            System.out.print("Enter number of gallons of gas in tank: ");
            if (in.hasNextDouble()) {
                gallons = in.nextDouble();
                validGallons = true;

            } else {
                System.out.println("Invalid input, please try again: ");
            }
        }
        while (!validGallons);


        double fuelEfficiency = 0;
        boolean validFuelEfficiency = false;
        do {
            System.out.print("Enter your fuel efficiency: ");
            if (in.hasNextDouble()) {
                fuelEfficiency = in.nextDouble();
                validFuelEfficiency = true;

            } else {
                System.out.println("Invalid input, please try again: ");
            }
        }
        while (!validFuelEfficiency);

        double pricePerGallon = 0;
        boolean validPricePerGallon = false;
        do {
            System.out.print("Enter price per gallon: ");
            if (in.hasNextDouble()) {
                pricePerGallon = in.nextDouble();
                validPricePerGallon = true;

            } else {
                System.out.println("Invalid input, please try again: ");
            }
        }
        while (!validPricePerGallon);

        double costFor100Miles = (100 / fuelEfficiency) * pricePerGallon;
        double distanceFullTank = gallons * fuelEfficiency;
        System.out.printf("Cost to drive 100 miles: $%.2f%n", costFor100Miles);
        System.out.printf("Distance car can go with a full tank: %.2f miles%n", distanceFullTank);



    }
}
