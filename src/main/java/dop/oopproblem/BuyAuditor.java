package dop.oopproblem;

public class BuyAuditor implements TradeAuditor{
    @Override
    public void audit(Trade trade) {
        if(trade instanceof Buy buy){
            if(buy.quantity() > 5000){
                System.out.println("Auditing for large quantity");
            }else{
                System.out.println("... nothing to audit for buy ...." + buy.quantity());
            }
        }else{
            throw new RuntimeException("Invalid trade expecting Buy");
        }

    }
}
