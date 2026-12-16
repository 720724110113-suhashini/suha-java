
class Account {

    double balance;
    String name;

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    // Transfer with two parameters
    void transfer(double amount, Account receiver) {
        transfer(amount, receiver, "Normal Transfer");
    }

    // Transfer with transaction message
    void transfer(double amount, Account receiver, String message) {

        if (amount > 0 && balance >= amount) {
            balance = balance - amount;
            receiver.balance = receiver.balance + amount;

            System.out.println(message + " Successful");
        } else {
            System.out.println("Transfer Failed");
        }
    }

    // Transfer with boolean option
    void transfer(double amount, Account receiver, boolean instant) {

        if (instant) {
            transfer(amount, receiver, "Instant Transfer");
        } else {
            transfer(amount, receiver, "Regular Transfer");
        }
    }

    // Transfer with different parameter order
    void transfer(Account receiver, double amount) {
        transfer(amount, receiver);
    }

    void display() {
        System.out.println(name + " Balance: " + balance);
    }

    public static void main(String[] args) {

        Account acc1 = new Account("Rahul", 5000);
        Account acc2 = new Account("Arun", 2000);

        acc1.transfer(1000, acc2);

        acc1.transfer(500, acc2, "Online Transfer");

        acc1.transfer(200, acc2, true);

        acc1.transfer(acc2, 300);

        System.out.println("Final Balances:");

        acc1.display();
        acc2.display();
    }
}

