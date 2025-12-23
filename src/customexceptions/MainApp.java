package customexceptions;

public class MainApp {

    // Task 1: Age Check
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("You must be 18+ to register");
        }
        System.out.println("Age verified successfully!");
    }

    // Task 2: Balance Withdrawal
    static int balance = 5000;

    static void withdraw(int amount) throws InsufficientBalanceException {
        if (balance < amount) {
            throw new InsufficientBalanceException("Not enough balance to withdraw!");
        }
        balance -= amount;
        System.out.println("Withdrawal successful. Remaining balance: " + balance);
    }

    // Task 3: Login Validation
    static void login(String username, String password) throws InvalidLoginException {
        if (!username.equals("admin") || !password.equals("12345")) {
            throw new InvalidLoginException("Invalid credentials, please try again!");
        }
        System.out.println("Login successful!");
    }

    // Task 4: Marks Validation
    static void checkMarks(int marks) throws MarksOutOfRangeException {
        if (marks < 0 || marks > 100) {
            throw new MarksOutOfRangeException("Marks must be between 0 and 100");
        }
        System.out.println("Marks accepted!");
    }

    public static void main(String[] args) {

        try {
            checkAge(16);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            withdraw(6000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            login("admin", "123");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            checkMarks(120);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
