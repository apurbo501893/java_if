import java.util.ArrayList;
import java.util.List;

// ---------- Account Interface ----------
interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    double calculateInterest();
    void viewBalance();
}

// ---------- SavingsAccount ----------
class SavingsAccount implements Account {
    private String accountNumber;
    private String holderName;
    private double balance;
    private double interestRate; // annual rate, e.g. 0.05 for 5%
    private static final double MIN_BALANCE = 500.0;

    public SavingsAccount(String accountNumber, String holderName, double balance, double interestRate) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.interestRate = interestRate;
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited " + amount + " to Savings Account " + accountNumber);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (balance - amount < MIN_BALANCE) {
            System.out.println("Withdrawal denied: minimum balance of " + MIN_BALANCE + " must be maintained.");
            return;
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + " from Savings Account " + accountNumber);
    }

    @Override
    public double calculateInterest() {
        return balance * interestRate;
    }

    @Override
    public void viewBalance() {
        System.out.println("Savings Account " + accountNumber + " (" + holderName + ") Balance: " + balance);
    }

    // Unique method for SavingsAccount
    public void applyInterest() {
        double interest = calculateInterest();
        balance += interest;
        System.out.println("Interest of " + interest + " applied to Savings Account " + accountNumber);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}

// ---------- CurrentAccount ----------
class CurrentAccount implements Account {
    private String accountNumber;
    private String holderName;
    private double balance;
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String holderName, double balance, double overdraftLimit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited " + amount + " to Current Account " + accountNumber);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (balance - amount < -overdraftLimit) {
            System.out.println("Withdrawal denied: overdraft limit of " + overdraftLimit + " exceeded.");
            return;
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + " from Current Account " + accountNumber);
    }

    @Override
    public double calculateInterest() {
        // Current accounts typically do not earn interest
        return 0.0;
    }

    @Override
    public void viewBalance() {
        System.out.println("Current Account " + accountNumber + " (" + holderName + ") Balance: " + balance);
    }

    // Unique method for CurrentAccount
    public void checkOverdraftStatus() {
        if (balance < 0) {
            System.out.println("Account " + accountNumber + " is using overdraft. Amount used: " + (-balance));
        } else {
            System.out.println("Account " + accountNumber + " is not in overdraft.");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}

// ---------- Bank ----------
class Bank {
    private String bankName;
    private List<Account> accounts;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added to " + bankName);
    }

    public void showAllBalances() {
        System.out.println("\n--- " + bankName + ": All Account Balances ---");
        for (Account acc : accounts) {
            acc.viewBalance();
        }
    }

    public void applyInterestToAll() {
        System.out.println("\n--- Applying interest to all eligible accounts ---");
        for (Account acc : accounts) {
            double interest = acc.calculateInterest();
            System.out.println("Calculated interest: " + interest);
        }
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}

// ---------- Main / Demo ----------
public class BankingSystem {
    public static void main(String[] args) {
        Bank bank = new Bank("SMUCT Bank");

        SavingsAccount sav = new SavingsAccount("SAV001", "Apurbo", 1000.0, 0.05);
        CurrentAccount cur = new CurrentAccount("CUR001", "Apurbo", 2000.0, 500.0);

        bank.addAccount(sav);
        bank.addAccount(cur);

        sav.deposit(500);
        sav.withdraw(200);
        sav.applyInterest();

        cur.deposit(300);
        cur.withdraw(2700); // tests overdraft
        cur.checkOverdraftStatus();

        bank.showAllBalances();
        bank.applyInterestToAll();
    }
}