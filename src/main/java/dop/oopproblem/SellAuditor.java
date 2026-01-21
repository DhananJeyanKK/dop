package dop.oopproblem;

public class SellAuditor implements TradeAuditor{
    @Override
    public void audit(Trade trade) {
        if(trade instanceof Sell sell){
            if(sell.quantity() > 10000){
                System.out.println("Auditing for large quantity");
            }else{
                System.out.println("... nothing to audit for sell ...." + sell.quantity());
            }
        }else{
            throw new RuntimeException("Invalid trade expecting sell");
        }
    }
}
