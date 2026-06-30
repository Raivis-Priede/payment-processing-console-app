package org.example.payment;

import org.example.model.PaymentResult;

public class CreditCardPayment extends PaymentMethod {
    private final String cardNumber;
    private final String cardHolderName;

    public CreditCardPayment(String cardNumber, String cardHolderName) {
        super("CreditCard");
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    @Override
    public PaymentResult processPayment(double amount) {
        if(cardNumber == null || cardNumber.isBlank())
            return new PaymentResult(false, "Invalid credit card details.");
        if(cardHolderName.isBlank())
            return new PaymentResult(false, "Invalid card holder name");
        if(amount <= 0)
            return new PaymentResult(false, "Invalid payment amount.");
        if(cardNumber.length() <= 4)
            return new PaymentResult(false, "Card length must be atleast 4 digits");
        // TODO: add basic validations
        return new PaymentResult(true, "Paid " + amount + " using credit card ending with " + cardNumber.substring(cardNumber.length() - 4));
    }
}
