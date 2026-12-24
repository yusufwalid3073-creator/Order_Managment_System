package payments;

public class WalletPayment implements PaymentMethod {
    private final String phoneNumber;
    private double balance;

    public WalletPayment(String phoneNumber, double balance) {
        if (phoneNumber == null || phoneNumber.isBlank() || !phoneNumber.matches("\\d{11}") || !phoneNumber.startsWith("01")) {
            throw new IllegalArgumentException("Phone Number must be 11 number and start with 01");
        }

        if (balance <= 0) {
            throw new IllegalArgumentException("balance must be positive number");
        }
        this.phoneNumber = phoneNumber;
        this.balance = balance;

    }

    public String getPhoneNumber() {
        return phoneNumber;
    }


    @Override
    public String getName() {
        return "Wallet "+phoneNumber;
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 0.0;
    }

    @Override
    public boolean pay(double amount) {
        if (amount<=0){
            throw new IllegalArgumentException("Amount must be greater than 0 and positive");

        }
        if (amount<=balance){
            balance-=amount;
            return true;
        }
        return false;
    }
    }


