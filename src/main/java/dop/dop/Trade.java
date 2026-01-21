package dop.dop;

public sealed interface Trade permits Buy, Sell {
    void perform();
}
