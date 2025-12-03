// 6.	Write a class called Account with the following properties and methods:
// Properties: String name, int acc_no, double balance
// 	Methods:  void deposit (double amt)
// void withdraw (double amt), 
// void transfer (Account acc1, Account acc2, double amt)
// Assume that an account needs to have a minimum balance of 500. If an attempt is made to withdraw or transfer, which results in balance going below 500, throw a user defined exception called MinimumBalanceException. Use throw and throws wherever necessary.

// Custom Exception Class
class MinimumBalanceException extends Exception {
    public MinimumBalanceException(String message) {
        super(message);
    }
}

// Account Class
class Account {
    private String name;
    private int acc_no;
    private double balance;

    // Constructor
    public Account(String name, int acc_no, double balance) {
        this.name = name;
        this.acc_no = acc_no;
        this.balance = balance;
    }

    // Deposit Method
    void deposit(double amt) {
        balance += amt;
        System.out.println("Deposited: " + amt + ". Updated Balance: " + balance);
    }

    // Withdraw Method
    void withdraw(double amt) throws MinimumBalanceException {
        if (balance - amt < 500) {
            throw new MinimumBalanceException("Withdrawal denied! Minimum balance ₹500 must be maintained.");
        }
        balance -= amt;
        System.out.println("Withdrawn: " + amt + ". Updated Balance: " + balance);
    }

    // Transfer Method
    void transfer(Account acc1, Account acc2, double amt) throws MinimumBalanceException {
        if (acc1.balance - amt < 500) {
            throw new MinimumBalanceException("Transfer denied! Minimum balance ₹500 must be maintained.");
        }

        acc1.balance -= amt;
        acc2.balance += amt;

        System.out.println("Transferred ₹" + amt + " from " + acc1.name + " to " + acc2.name);
        System.out.println(acc1.name + " Balance: " + acc1.balance);
        System.out.println(acc2.name + " Balance: " + acc2.balance);
    }

    // Display account details
    void display() {
        System.out.println("Account Holder: " + name);
        System.out.println("Account Number: " + acc_no);
        System.out.println("Current Balance: ₹" + balance);
        System.out.println("----------------------");
    }
}

// Main Class to Test
class g6 {
    public static void main(String[] args) {
        Account a1 = new Account("Arman", 101, 5000);
        Account a2 = new Account("Meenal", 102, 3000);

        a1.display();
        a2.display();

        try {
            a1.withdraw(4500);
        } catch (MinimumBalanceException e) {
            System.out.println(e.getMessage());
        }

        try {
            a1.transfer(a1, a2, 4000);
        } catch (MinimumBalanceException e) {
            System.out.println(e.getMessage());
        }

        a1.deposit(1000);

        try {
            a1.transfer(a1, a2, 2000);
        } catch (MinimumBalanceException e) {
            System.out.println(e.getMessage());
        }

        a1.display();
        a2.display();
    }
}
