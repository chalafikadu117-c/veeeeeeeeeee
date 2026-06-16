import java.util.*;
import java.io.*;
class Language {

    private static int langChoice = 1;

    public static void chooseLanguage(Scanner sc) {

        System.out.println("===== Select Language / ቋንቋ / Afaan =====");
        System.out.println("1. English");
        System.out.println("2. አማርኛ");
        System.out.println("3. Afaan Oromo");
        System.out.print("Choice: ");

        try {
            langChoice = sc.nextInt();
        }

        catch (InputMismatchException e) {
            System.out.println("Invalid input. English selected.");
            langChoice = 1;
        }
    }

    public static String get(String key) {

        if (langChoice == 2) {

            switch (key) {

                case "welcome":
                    return "===== የATM ባንኪንግ ሲስተም =====";

                case "insertCard":
                    return "ካርድ ያስገቡ:";

                case "invalidCard":
                    return "የተሳሳተ ካርድ";

                case "enterPin":
                    return "PIN ያስገቡ:";

                case "menu":
                    return "\n1. ቀሪ ሂሳብ 2. ገንዘብ ማውጣት 3. ማስተላለፍ 4. ታሪክ 5. ውጣ";

                case "success":
                    return "ግብይቱ ተሳክቷል!";

                case "cash":
                    return "ገንዘብዎን ይውሰዱ";

                case "exit":
                    return "ካርድዎን ይውሰዱ";

                case "continue":
                    return "ሌላ ግብይት? (1/0)";
            }
        }

        if (langChoice == 3) {

            switch (key) {

                case "welcome":
                    return "===== ATM BANKING SYSTEM =====";

                case "insertCard":
                    return "Kaardii galchi:";

                case "invalidCard":
                    return "Kaardiin sirrii miti";

                case "enterPin":
                    return "PIN galchi:";

                case "menu":
                    return "\n1. Hafeera 2. Baasi 3. Dabarsi 4. Seenaa 5. Ba'i";

                case "success":
                    return "Milkaa'eera!";

                case "cash":
                    return "Maallaqa kee fudhadhu";

                case "exit":
                    return "Kaardii kee fudhadhu";

                case "continue":
                    return "Tajaajila biraa? (1/0)";
            }
        }

        switch (key) {

            case "welcome":
                return "===== ATM BANKING SYSTEM =====";

            case "insertCard":
                return "Insert Card (Enter Account Number):";

            case "invalidCard":
                return "Invalid card.";

            case "enterPin":
                return "Enter PIN:";

            case "menu":
                return "\n1. Balance Inquiry 2. Cash Withdrawal 3. Money Transfer 4. Transaction History 5. Exit";

            case "success":
                return "Transaction successful!";

            case "cash":
                return "Please collect your cash.";

            case "exit":
                return "Please take your card.";

            case "continue":
                return "Another transaction? (1=Yes / 0=No)";
        }

        return "";
    }
}
class Account {

    private int accNo;
    private int pin;
    private double balance;

    private boolean locked = false;
    private int failedAttempts = 0;

    private ArrayList<String> history = new ArrayList<>();

    public Account(int accNo, int pin, double balance) {

        this.accNo = accNo;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean verifyPIN(int inputPin) {

        if (locked) {

            System.out.println("Account locked!");
            return false;
        }

        if (pin == inputPin) {

            failedAttempts = 0;
            return true;
        }

        failedAttempts++;

        System.out.println("Incorrect PIN!");

        if (failedAttempts >= 3) {

            locked = true;
            System.out.println("Account blocked!");
        }

        return false;
    }

    public double getBalance() {
        return balance;
    }
    private void saveToFile(String text) {

        try {

            FileWriter fw = new FileWriter("transactions.txt", true);

            fw.write("Account " + accNo + ": " + text + "\n");

            fw.close();
        }

        catch (IOException e) {

            System.out.println("File writing error.");
        }
    }

    public boolean withdraw(double amount) {

        if (amount % 100 != 0 || amount > balance) {

            System.out.println("Transaction failed.");
            return false;
        }

        balance -= amount;

        String record = "Withdraw: " + amount;

        history.add(record);

        saveToFile(record);

        return true;
    }

    public boolean transfer(Account receiver, double amount) {

        double fee = 5;

        if (receiver == null || amount + fee > balance) {

            System.out.println("Transaction failed.");
            return false;
        }

        balance -= (amount + fee);

        receiver.balance += amount;

        String senderRecord = "Transferred: " + amount;
        String receiverRecord = "Received: " + amount;

        history.add(senderRecord);

        receiver.history.add(receiverRecord);

        saveToFile(senderRecord);

        receiver.saveToFile(receiverRecord);

        return true;
    }
    public void showHistory() {

        System.out.println("Transaction History:");

        try {

            BufferedReader br =
                    new BufferedReader(new FileReader("transactions.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                if (line.contains("Account " + accNo)) {

                    System.out.println(line);
                }
            }

            br.close();
        }

        catch (IOException e) {

            System.out.println("Error reading file.");
        }
    }
}
class Bank {

    private HashMap<Integer, Account> accounts =
            new HashMap<>();

    public Bank() {

        accounts.put(1111,
                new Account(1111, 1234, 5000));

        accounts.put(2222,
                new Account(2222, 4321, 3000));
    }

    public Account getAccount(int accNo) {

        return accounts.get(accNo);
    }
}
class Screen {

    public void show(String msg) {

        System.out.println(msg);
    }
}

class Keypad {

    Scanner sc = new Scanner(System.in);

    // EXCEPTION HANDLING
    public int getInt() {

        while (true) {

            try {

                return sc.nextInt();
            }

            catch (InputMismatchException e) {

                System.out.println(
                        "Invalid input. Numbers only."
                );

                sc.next();
            }
        }
    }

    public double getDouble() {

        while (true) {

            try {

                return sc.nextDouble();
            }

            catch (InputMismatchException e) {

                System.out.println(
                        "Invalid amount."
                );

                sc.next();
            }
        }
    }
}

class CashDispenser {

    private double cash = 10000;

    public boolean dispense(double amount) {

        if (amount > cash) {

            System.out.println("ATM out of cash.");
            return false;
        }

        cash -= amount;

        return true;
    }
}

class Printer {

    public void print(String msg) {

        System.out.println("----- RECEIPT -----");

        System.out.println(msg);

        System.out.println("-------------------");
    }
}
abstract class Transaction {

    protected Account account;
    protected Screen screen;
    protected Printer printer;

    public Transaction(Account account,
                       Screen screen,
                       Printer printer) {

        this.account = account;
        this.screen = screen;
        this.printer = printer;
    }

    public abstract void execute();
}
class BalanceInquiry extends Transaction {

    public BalanceInquiry(Account account,
                          Screen screen,
                          Printer printer) {

        super(account, screen, printer);
    }

    @Override
    public void execute() {

        screen.show(
                "Your balance: " +
                        account.getBalance()
        );
    }
}
class Withdrawal extends Transaction {

    private double amount;

    private CashDispenser dispenser;

    public Withdrawal(Account account,
                      Screen screen,
                      Printer printer,
                      CashDispenser dispenser,
                      double amount) {

        super(account, screen, printer);

        this.amount = amount;

        this.dispenser = dispenser;
    }

    @Override
    public void execute() {

        if (dispenser.dispense(amount)
                && account.withdraw(amount)) {

            screen.show(Language.get("success"));

            screen.show(Language.get("cash"));

            printer.print(
                    "Cash Withdrawal Successful"
            );
        }
    }
}
class Transfer extends Transaction {

    private Account receiver;

    private double amount;

    public Transfer(Account account,
                    Account receiver,
                    Screen screen,
                    Printer printer,
                    double amount) {

        super(account, screen, printer);

        this.receiver = receiver;

        this.amount = amount;
    }

    @Override
    public void execute() {

        if (account.transfer(receiver, amount)) {

            screen.show(Language.get("success"));

            printer.print(
                    "Money Transfer Successful"
            );
        }
    }
}

// MAIN SYSTEM
class ATMBankingSystem {

    static Bank bank = new Bank();

    static Screen screen = new Screen();

    static Keypad keypad = new Keypad();

    static CashDispenser dispenser =
            new CashDispenser();

    static Printer printer = new Printer();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Language.chooseLanguage(sc);

        while (true) {

            screen.show(
                    "\n" + Language.get("welcome")
            );

            screen.show(
                    Language.get("insertCard")
            );

            int accNo = keypad.getInt();

            Account acc =
                    bank.getAccount(accNo);

            if (acc == null) {

                screen.show(
                        Language.get("invalidCard")
                );

                continue;
            }

            screen.show(
                    Language.get("enterPin")
            );

            if (!acc.verifyPIN(
                    keypad.getInt()
            )) {

                continue;
            }

            while (true) {

                screen.show(
                        Language.get("menu")
                );

                int choice =
                        keypad.getInt();

                Transaction transaction = null;

                if (choice == 1) {

                    transaction =
                            new BalanceInquiry(
                                    acc,
                                    screen,
                                    printer
                            );
                }

                else if (choice == 2) {

                    screen.show(
                            "Enter amount:"
                    );

                    double amt =
                            keypad.getDouble();

                    screen.show(
                            Language.get("enterPin")
                    );

                    if (acc.verifyPIN(
                            keypad.getInt()
                    )) {

                        transaction =
                                new Withdrawal(
                                        acc,
                                        screen,
                                        printer,
                                        dispenser,
                                        amt
                                );
                    }
                }

                else if (choice == 3) {

                    screen.show(
                            "Enter receiver account:"
                    );

                    Account receiver =
                            bank.getAccount(
                                    keypad.getInt()
                            );

                    screen.show(
                            "Enter amount:"
                    );

                    double amt =
                            keypad.getDouble();

                    screen.show(
                            Language.get("enterPin")
                    );

                    if (acc.verifyPIN(
                            keypad.getInt()
                    )) {

                        transaction =
                                new Transfer(
                                        acc,
                                        receiver,
                                        screen,
                                        printer,
                                        amt
                                );
                    }
                }

                else if (choice == 4) {

                    acc.showHistory();
                }

                else if (choice == 5) {

                    screen.show(
                            Language.get("exit")
                    );

                    break;
                }

                else {

                    screen.show(
                            "Invalid choice."
                    );
                }

                // REAL POLYMORPHISM
                if (transaction != null) {

                    transaction.execute();
                }

                screen.show(
                        Language.get("continue")
                );

                if (keypad.getInt() == 0) {

                    screen.show(
                            "Session ended."
                    );

                    break;
                }
            }
        }
    }
}