package dop.oopproblem;

import java.math.BigDecimal;

public record Buy(String company, int quantity) implements Trade {
    @Override
    public void perform() {
        System.out.println("Performing Buy for " + company + "  " + quantity);
    }
}
