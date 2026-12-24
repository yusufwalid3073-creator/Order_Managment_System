package payments;

public class CardPayment implements PaymentMethod {
     private String cardHolderName;
    private final String cardNumber;
    private double availableLimit;
    public CardPayment(String cardHolderName, String cardNumber,double availableLimit){
        if (cardHolderName==null||cardHolderName.isBlank()){
            throw new IllegalArgumentException("Card Holder Name must not be empty");
        }
        if (cardNumber.isBlank()||!cardNumber.matches("\\d{16}")){
            throw new IllegalArgumentException(" Card Number Must be 16 digit");
        }
        if (availableLimit<=0){
            throw new IllegalArgumentException("Available Must greater than zero");
        }
        this.cardHolderName=cardHolderName;
        this.cardNumber=cardNumber;
        this.availableLimit=availableLimit;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }


    @Override
    public String getName(){
        String theLast4Digits=cardNumber.substring(12,16);
        return"**** **** **** "+theLast4Digits;
    }
    @Override
     public double calculateFee(double orderTotal){
        return orderTotal*2/100;
    }
    @Override
    public boolean pay(double amount){
        if (amount<=0){
            throw new IllegalArgumentException("Amount must be greater than 0 and positive");

        }
        if (amount<=availableLimit){
            availableLimit-=amount;
            return true;
        }
        return false;
    }
}
