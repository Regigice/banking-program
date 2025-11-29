import java.util.Scanner;
public class Main {

     static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args){


        // Java banking program for beginners


        double balance = 0;
        boolean isRunning = true;
        int choice;


        while(isRunning){


            System.out.println("BANKING PROGRAM");
            System.out.println("************");

            System.out.println("1: show balance");
            System.out.println("2: Deposit");
            System.out.println("3: withdraw");
            System.out.println("4: exit");
            System.out.println("************");

            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            if(choice == 1){
                showBalance(balance);
            }

            else if (choice == 2 ){
                balance = balance + Deposit();
            }
            else if (choice == 3){
                balance = balance - withdraw(balance);
            }
            else if (choice == 4){
                isRunning = false;
            }
            else{
                System.out.println("INVALID CHOICE");
            }
        }

    System.out.println("thank you! have a nice day");


    scanner.close();

    }

    static void showBalance( double balance){

        System.out.println("************");
        System.out.printf("$%.2f\n", balance);
    }

    static double Deposit(){

        double amount;

        System.out.print("Enter an ammount to be deposited: ");
        amount = scanner.nextDouble();

        if(amount <0 ){
            System.out.println("ammount cant be negative ");
            return 0;
        }

        else{
            return amount;
        }


    }

    static double withdraw(double balance){


        double amount;

        System.out.print("Enter amount to be withdrawn: ");
        amount =  scanner.nextDouble();

        if(amount > balance){

            System.out.println("insufficient funds");
            return 0;
        }

        else if(amount < 0 ){

            System.out.println("Amount cant be negative");
            return 0;
        }

        else{

            return amount;


        }
    }




}
