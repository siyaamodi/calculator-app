import java.util.InputMismatchException;
import java.util.Scanner;
//contains the logic for arithmetic operations
class Calculator {

    //Private field to store the result
    private double result;

   //Method to add a number to the result
    public void add(double number) {

        result += number;
    }
    //Method to subtract a number from a result
    public void subtract(double number) {

        result -= number;
    }
    //Method to multiply a number in the result
    public void multiply(double number) {

        result *= number;
    }
//Method to divide a result by a number
    public void divide(double number)
            throws ArithmeticException {   //throw exception if we try to divide by 0
        if (number == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        result /= number;
    }
//Method to get a current result
    public double getResult() {

        return result;
    }
//Method to reset the result=0
    public void reset() {

        result = 0;
    }
}
public class CalculatorApp {

    //Method to check invalid choice or not
    private static int getValidChoice() {
        Scanner sc=new Scanner(System.in);
     int choice;
     while(true){
    try{
        System.out.print("Enter your choice:");
     choice=sc.nextInt();                         // takes input
     break;                                      //exit loop if input is valid
    }
    catch(InputMismatchException e){               //Handle non-integer input
        System.out.println("Invalid choice! please enter a number between 1-7");
        sc.nextLine();                   // Clear buffer
    }
}
return choice;
    }

    //Method to check invalid number or not
    private static double getValidNumber() {
        Scanner sc=new Scanner(System.in);
    double number;
    while(true) {
        try {
            System.out.print("Enter the number :");
            number = sc.nextInt();                    // takes input
            break;                                 //exit loop if input is valid
        }
        catch(InputMismatchException e){                 //Handle non-integer input
            System.out.println("Invalid input! Please enter a number.");
            sc.nextLine();                                      // Clear buffer
        }
    }
    return number;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();        //Creating an object of Calculator class

        boolean exit = false;

        while (!exit) {                   //Main menu loop
            System.out.println("\nWelcome Your Java Calculator");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Show Result");
            System.out.println("6. Reset");
            System.out.println("7. Exit");

                 //Get and check menu from the user input
            int choice = getValidChoice();

            switch (choice) {
                case 1:
                    calc.add(getValidNumber());     //Perform addition
                    break;
                case 2:
                    calc.subtract(getValidNumber());    //Perform subtraction
                    break;
                case 3:
                    calc.multiply(getValidNumber());      //Perform multiplication
                    break;
                case 4:
                    double num = getValidNumber();          //Perform division with exception handling
                    try {
                        calc.divide(num);
                    } catch (ArithmeticException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Current Result: " + calc.getResult());     //Get a current result
                    break;
                case 6:
                    calc.reset();                                       //Reset the result
                    System.out.println("Calculator are reset.");
                    break;
                case 7:                                            //Exit the program
                    exit = true;
                    System.out.println("Exiting... Thank you!");
                    break;
                default:                                                //input choice lies between 1-7
                    System.out.println("Invalid choice! Please enter number between 1–7.");
            }
        }
        scanner.close();
    }

}
