import java.util.Scanner;

public class ATMproject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 50000;
        int withdraw, deposit, enteredpin, newpin, confirmpin, existingpin = 8421;

        while (true) {
            System.out.println("* State Bank of Hyderabad *");
            System.out.println("Please Insert Your Card...........");
            System.out.println("1.Check Balence");
            System.out.println("2.Cash Withdraw");
            System.out.println("3.Deposit ");
            System.out.println("4.Change Pin");
            System.out.println("5.Exit");
            System.out.print("Select a Transaction : ");
            int Transaction = sc.nextInt();

            switch (Transaction) {
                case 1:
                        System.out.println("Enter The Pin");
                        enteredpin = sc.nextInt();
                        if (enteredpin == existingpin && enteredpin >= 1000 && enteredpin <= 9999) {
                            System.out.println("Current Balance : " + balance);
                        }
                        else{
                            System.out.println("Incorrect Pin. Try again");
                        }
                    System.out.println();
                    break;

                case 2:
                    System.out.println("Enter The Pin");
                    enteredpin = sc.nextInt();
                    if (enteredpin == existingpin && enteredpin >= 1000 && enteredpin <= 9999) {
                        System.out.println("Enter the Amount");
                        withdraw = sc.nextInt();
                        if (withdraw < balance && withdraw % 100 == 0) {
                            balance = balance - withdraw;
                            System.out.println("Please Collect Your Cash");
                            System.out.println("Cuurent balence:" + balance);
                        } else {
                            System.out.println("Invalid Amount");
                        }
                        System.out.println("Transaction has Completed Successfully");
                        System.out.println("Thank You For Banking With us");
                        System.out.println();
                    } else {
                        System.out.println("Incorrect Pin. Try again");
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.println("Enter The Pin");
                    enteredpin = sc.nextInt();
                    if (enteredpin == existingpin && enteredpin >= 1000 && enteredpin <= 9999) {
                        System.out.println("Enter the Amount");
                        System.out.print("Enter 100 Notes.. : ");
                        int Hundreadnotes = sc.nextInt();
                        System.out.print("Enter 200 Notes.. : ");
                        int TwoHunderadnotes = sc.nextInt();
                        System.out.print("Enter 500 Notes.. : ");
                        int FiveHundreadnotes = sc.nextInt();
                        deposit = (Hundreadnotes * 100) + (TwoHunderadnotes * 200) + (FiveHundreadnotes * 500);
                        if (deposit > 0 && deposit % 100 == 0) {
                            balance = balance + deposit;
                            System.out.println("Money is Deposited Succesfully");
                            System.out.println("Current Balence:" +balance);
                        } else {
                            System.out.println("Invalid Amount");
                        }
                        System.out.println("Transaction has Completed Successfully");
                        System.out.println("Thank You For Banking With Us");
                    } else {
                        System.out.println("Incorrect Pin. Try again");
                    }
                    System.out.println();
                    break;

                case 4:
                    System.out.println("Enter The Current Pin");
                    enteredpin = sc.nextInt();
                    if (enteredpin == existingpin && enteredpin >= 1000 && enteredpin <= 9999) {
                        System.out.print("Enter new PIN: ");
                        newpin = sc.nextInt();
                        System.out.print("Confirm new PIN: ");
                        confirmpin = sc.nextInt();
                        if (newpin == confirmpin) {
                            existingpin = newpin;
                            System.out.println("PIN changed successfully.");
                        } else {
                            System.out.println("New PIN does not match. Try again.");
                        }
                    } else {
                        System.out.println("Incorrect PIN. Try again.");
                    }
                    System.out.println();
                    break;

                case 5:
                    System.out.println("**** Please collect your card ******");
                    System.exit(0);
            }
        }
    }
}

