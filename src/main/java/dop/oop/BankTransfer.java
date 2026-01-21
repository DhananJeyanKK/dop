package dop.oop;

import java.math.BigDecimal;

public class BankTransfer implements PaymentMethod{
    @Override
    public void pay(BigDecimal amount) {
        System.out.println("Pay by bank transfer");
    }
}
