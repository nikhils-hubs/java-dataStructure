package concepts;
import java.util.Scanner;
public class BankingProgram {

    static Scanner scanner = new Scanner(System.in);
    static int Amount;
    static int PIN;
    static void Display(){
        System.out.println("\n Hello Welcome to the HDFC Bank Portal");
        System.out.println("1. Check Balance");
        System.out.println("2. Create Deposit");
        System.out.println("3. WithDraw Money");
        System.out.println("4. Create New Account");
    }
    static void CreateDeposit(){
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Your AccountNumber: ");
        int accNum = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter the amount: ");
        Amount = Integer.parseInt(scanner.nextLine());
        System.out.print("Amount " + Amount + " Sucessfully deposit in account Number "+ accNum + " on name of "+ name);
    }
    static void  CheckBalance(){
        System.out.print("Enter Account Holder Name ");
        String name = scanner.nextLine();
        System.out.print("Enter Your AccountNumber: ");
        int accNum = Integer.parseInt(scanner.nextLine());
        System.out.print("Acoount Balance at name "+ name + " and "+ accNum + " is " + Amount);
    }
    static void CreateAccount(){
        System.out.println("Fill The from!! Press Enter to continue ");
        System.out.print("Enter Your 8 digit Social Security Number: ");
        int socialSec = Integer.parseInt(scanner.nextLine());;
        System.out.print("Enter your full Name: ");
        String newName = scanner.nextLine();
        System.out.print("Which type of Account you Want (Saving/Current): ");
        String accType = scanner.nextLine();
        System.out.print("Create 4 digit pin: ");
        PIN = Integer.parseInt(scanner.nextLine());
        System.out.println("Congrats Now your are a AccountHolder on Hdfc bank your acc number is 8946473738");
    }
    static void WithDrawMoney(){
        System.out.print("Enter Your AccountNumber: ");
        int accNum = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter the amount: ");
        int amOunt =  Integer.parseInt(scanner.nextLine());;
        System.out.print("Enter the Pin: ");
        int pin = Integer.parseInt(scanner.nextLine());;
        if (PIN == pin ) {
            System.out.println(amOunt + " is credited");
        }
        else {
            System.out.println("Incorrect Pin !!");
        }
    }
    public static void main(String[] args) {
       Display();
       System.out.print("Enter the vaild value: ");
       int value = Integer.parseInt(scanner.nextLine());
       switch(value){
        case 1 -> CheckBalance();
        case 2 -> CreateDeposit();
        case 3 -> WithDrawMoney();
        case 4 -> CreateAccount();
        default -> System.out.println("Invaild Value entered please Press 8 to restart");
        case 8 -> Display();
       }
       main(args);

       
        
    }
}
