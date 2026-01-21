package dop.oop;

import java.math.BigDecimal;

public class OrderProcessor {

    public void processOrder(PaymentMethod paymentMethod){
        paymentMethod.pay(new BigDecimal(100));
    }

    //Observation
    //processOrder is tightly coupled with CreditCard class
    //violates OCP - Open for extension closed from modification - Without changing modify code change behaviour
    //solution - Dependency Inversion to address OCP
    //Instead of concrete class (like OrderProcessor) depending on another concrete class (like CreditCard) they both
        //depend on an abstraction or interface.

    //OrderProcessor ---> CreditCard
    //OrderProcessor  ---> PaymentMethod (base type) -> CreditCard (Dependency is inverted - Out of the credit card)

    //the modified design honors OCP - The benefit is really extension of feature easily

    //When is the problem ?
        // OOP is popular in 1995 - We should think why OOP? Should we think about any other approach?
        //When class becomes clumsy?



}
