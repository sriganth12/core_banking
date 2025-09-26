package Simple_banking;
import java.util.*;
public class ConsoleView {
    public void displayAccount(BankAccount account){
        if(account!=null){
            System.out.println("Account Number: "+account.getAccountNumber());
            System.out.println("Account Holder: "+account.getAccountHolder());
            System.out.println("Balance: "+account.getBalance());

        }
        else{
            System.out.println("Account not found.");
        }
    }

    public void displayAllAccounts(List<BankAccount> accounts){
        for(BankAccount account:accounts){
            displayAccount(account);
            System.out.println("-----------------------");
        }
    }
    
    public void displayMessage(String message){
        System.out.println(message);
    }
}
