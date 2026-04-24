import java.util.Scanner;
public class ATM {
    private double Balance;

    // Constructor to initialise the balance
    public ATM(double InitialBalance){
        this.Balance = InitialBalance;
    }

    // Method to handle deposit of Money
    public void Deposit(double Amount){
        if (Amount > 0){
            Balance += Amount;
            System.out.println("Deposit Successful! New Balance is: $" + Balance);
        }
        else{
            System.out.println("Invalid Deposit Amount!");
        }
    }

    // Method to handle withdrawal of money
    public void Withdraw(double Amount){
        if (Amount > 0 && Amount < Balance){
            Balance -= Amount;
            System.out.println("Withdrawal Successful! New Balance is: $" + Balance);
        }
        else if(Amount > Balance){
            System.out.println("Insufficient Fund!");
        }
        else{
            System.out.println("Invalid Withdrawal Amount!");
        }
    }
    
    // Method to check Balance
    public void CheckBalance(){
        System.out.println("Your Current Balance is: $" + Balance);
    }

    // Main Method to handle the ATM System
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        ATM atm = new ATM(10000);
        while (true){
            // Display the Menu Options
            System.out.println("===== ATM System Menu =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.println("Enter your choice: ");

            int choice = obj.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Enter the Amount to Deposit: ");
                    double amountDeposit = obj.nextDouble();
                    atm.Deposit(amountDeposit);
                    break;
                case 2:
                    System.out.println("Enter the Amount to Withdraw: ");
                    double amountWithdraw = obj.nextDouble();
                    atm.Withdraw(amountWithdraw);
                    break;
                case 3:
                    atm.CheckBalance();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM System!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice! Please try again!");
            }
        }
    }
}