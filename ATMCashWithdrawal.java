package ExceptionHandling16July.AtmCash;

import java.util.Scanner;

public class ATMCashWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 10000;

        try {
            System.out.print("Enter amount to withdraw: ");
            int amount = sc.nextInt();

            if (amount <= 0 || amount % 100 != 0) {
                throw new InvalidAmountException("Invalid amount! Must be > 0 and multiple of 100.");
            }

            if (amount > balance) {
                throw new InsufficientFundsException("Insufficient balance");
            }

            balance -= amount;
            System.out.println("Withdrawal successful! Remaining balance: " + balance);

        } catch (InvalidAmountException | InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction complete.");
        }

        sc.close();
    }
}
