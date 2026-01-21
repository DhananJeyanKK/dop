package dop.oopproblem;

import java.math.BigDecimal;

public class SampleTrade {
    //Trade, Buy, Sell are third party class - We can't change it.
    static void main() {
        processTrade(new Buy("GOOG", 78));
        processTrade(new Buy("AMAZ", 60000));

        processTrade(new Sell("GOOG", 78));
        processTrade(new Sell("AMAZ", 60000));
    }

    private static void processTrade(Trade trade) {
        //let say we have to perform audit when buy goes above > 5K and Sell goes above > 10K then audit them.
        AuditRules.audit(trade);
        trade.perform();
    }


}
