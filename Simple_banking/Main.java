package Simple_banking;

public class Main {

    public static void main(String[] args) {
        BankService bankService=new BankService();
        ConsoleView view=new ConsoleView();
        BankController controller=new BankController(bankService, view);
        controller.createAccount("123", "sriganth", 1000);
        controller.createAccount("456", "Aravinth", 500);
        controller.createAccount("169669", "Ravi", 1.00);
        controller.deposit("123", 200);
        controller.withdraw("456", 100);
        controller.displayAllAccounts();
        controller.withdraw(null, 300);
    }
    
}
