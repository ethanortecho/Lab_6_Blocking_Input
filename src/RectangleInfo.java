import java.util.Scanner;

public class RectangleInfo {
    public static void main(String[] args) {
        double width = 0;
        double height = 0;
        Scanner in = new Scanner(System.in);
        boolean validWidth = false;
        boolean validHeight = false;

        do{
            System.out.print("Enter width: ");
            if (in.hasNextDouble()){
                width = in.nextDouble();
                validWidth = true;
            }
            else{
                System.out.print("Please enter a valid width: ");
            }

        }
        while(!validWidth);

        do{
            System.out.print("Enter height: ");
            if (in.hasNextDouble()){
                height = in.nextDouble();
                validHeight = true;
            }
            else{
                System.out.print("Please enter a valid height: ");
            }

        }
        while(!validHeight);

        double rectangleArea = width * height;
        double rectanglePerimeter = 2 *(width + height );
        double rectangleDiagonal = Math.sqrt(Math.pow(width, 2) + Math.pow(height, 2));

        System.out.println("Rectangle Area: " + rectangleArea);
        System.out.println("Rectangle Perimeter: " + rectanglePerimeter);
        System.out.println("Rectangle Diagonal: " + rectangleDiagonal);


    }
}
