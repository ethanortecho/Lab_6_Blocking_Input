import java.util.Scanner;

public class CtoFConverter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String trash = "";
        boolean valid = false;
        do {
            System.out.print("Enter a temperature in Celsius: ");

            if (in.hasNextInt()){
                int celsius = in.nextInt();
                int fahrenheit = (((9/2) * celsius) + 32);
                System.out.println(celsius + " degree Celsius " + "equals " + fahrenheit + " Fahrenheit");
                valid = true;
            }
            else {
                trash = in.nextLine();
                System.out.println("\nYou entered" +"'"+ trash + "'" + "Please enter a valid Temperature");
            };


        }while (!valid);








    }

}