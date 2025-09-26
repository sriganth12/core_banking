package Simple_banking;
import java.util.ArrayList;
import java.util.List;
public class BankService {
    private List<BankAccount> accounts=new ArrayList<>();
    public void createAccount(String accountNumber,String accountHolder,double initialBalance){
        BankAccount account=new BankAccount(accountNumber, accountHolder, initialBalance);
        accounts.add(account);
    }
    public BankAccount getAccount(String accountNumber){
        for(BankAccount account : accounts){
            if(account.getAccountNumber().equals(accountNumber)){
                return account;
            }
        }
        return null;
    }
    public void deposit(String accountNumber, double amount){
        BankAccount account=getAccount(accountNumber);
        if(account!=null){
            account.setBalance(account.getBalance()+amount);
        }
        else{
            throw new RuntimeException("Account not found");

        }
    }
    public void withdraw(String accountNumber,double amount){
        BankAccount account=getAccount(accountNumber);
        if(account!=null){
            if(account.getBalance()<=amount){
                throw new RuntimeException("insufficient fund");
            }
            else{
                account.setBalance(account.getBalance()-amount);
            }
        }
        else{
            throw new RuntimeException("Account not found");
        }
    }
    public List<BankAccount> getAllAccounts(){
        return new ArrayList<>(accounts);
    }
}
