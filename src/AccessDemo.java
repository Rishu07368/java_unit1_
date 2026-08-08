class Account {
    public String name;
    private double balance;
    protected String type;
    String branch;

    public void setBalance(double b) { balance = b; }
    public double getBalance() { return balance; }
}

public class AccessDemo {
    public static void main(String[] args) {
        Account a = new Account();
        a.name = "Rahul";
        a.type = "Savings";
        a.branch = "Main";
        a.setBalance(1000);
        System.out.println(a.getBalance());
    }
}
