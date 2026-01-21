package dop.oop;

import java.math.BigDecimal;

public class CreditCard implements PaymentMethod {

    public void charge(BigDecimal amount){
        System.out.println("Charging "+ amount);
    }


    @Override
    public void pay(BigDecimal amount) {
        charge(amount);
    }
}
