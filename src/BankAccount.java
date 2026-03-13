public class BankAccount {
    private String owner;
    private Double balance;
    private String accountNumber;
    private static int totalAccounts = 0;
    private static String bankName;
    static {
        bankName = "Java Bank";
        System.out.println("Банковская система инициализирована");
    }

    {
        totalAccounts++;
        System.out.println("Создание счёта #" + totalAccounts);
    }

    public BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        this.balance = initialBalance;

        accountNumber = "AC_" + totalAccounts;
    }

    public void deposit(double amount) {
        if (amount > 0 && amount <= balance) {
            balance += amount;
            System.out.println("Сумма на счёту: " + amount);
        } else {
            System.out.println("Сумма пополнения должна быть положительной");
        }
    }
    public void withdraw(double amount){
        if (amount > balance) {
            System.out.println("Ошибка: нет денег");
        } else {
            balance -= amount;
            System.out.println("Снято со счёта: " + amount);
        }


    }
    public static int getTotalAccounts(){
        return totalAccounts;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %.2f rubles",accountNumber,owner,balance );
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("Алиса", 1000);
        BankAccount a2 = new BankAccount("Борис", 500);

        System.out.println(a1);
        System.out.println(a2);

        a1.deposit(600);
        System.out.println("После пополнения"+a1);

        a1.withdraw(1000);
        System.out.println("После снятия"+a1);
    }

}
