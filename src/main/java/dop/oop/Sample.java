package dop.oop;

public class Sample {
    static void main() {
        OrderProcessor orderProcessor = new OrderProcessor();

        orderProcessor.processOrder(new CreditCard());

        orderProcessor.processOrder(new BankTransfer());
    }
}
