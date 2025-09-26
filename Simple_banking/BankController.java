package Simple_banking;


public class BankController {
    private BankService bankService;
    private ConsoleView view;

    public BankController(BankService bankService, ConsoleView view) {
        this.bankService = bankService;
        this.view = view;
    }

    public void createAccount(String accountNumber, String accountHolder, double initialBalance) {
        bankService.createAccount(accountNumber, accountHolder, initialBalance);
        view.displayMessage("Account created successfully.");
    }

    public void displayAccount(String accountNumber) {
        BankAccount account = bankService.getAccount(accountNumber);
        view.displayAccount(account);
    }

    public void deposit(String accountNumber, double amount) {
        try {
            bankService.deposit(accountNumber, amount);
            view.displayMessage("Deposit successful.");
        } catch (Exception e) {
            view.displayMessage("Error: " + e.getMessage());
        }
    }

    public void withdraw(String accountNumber, double amount) {
        try {
            bankService.withdraw(accountNumber, amount);
            view.displayMessage("Withdrawal successful.");
        } catch (Exception e) {
            view.displayMessage("Error: " + e.getMessage());
        }
    }

    public void displayAllAccounts() {
        view.displayAllAccounts(bankService.getAllAccounts());
    }
}