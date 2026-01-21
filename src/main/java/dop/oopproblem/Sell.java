package dop.oopproblem;

import java.math.BigDecimal;

public record Sell(String company, int quantity) implements Trade {
    @Override
    public void perform() {
        System.out.println("Performing sell for " + company + "  " + quantity);
    }

}
