package dop.record;

import java.util.List;

public class TupleController {

    private static double getPrice(String ticker){
        return Math.random() * 100;
    }

    static void main() {
        var tickers = List.of("GOOG", "AMAZ", "FAC");
        fetchAndPrint(tickers);
    }

    public static void fetchAndPrint(List<String> tickers) {

        record Stock(String ticker, double price){
            @Override
            public String toString(){
                return Stock.this.ticker + "  " + Stock.this.price;
            }
        }


        tickers.stream().
         map(ticker -> new Stock(ticker, getPrice(ticker)))
        .forEach(System.out::println);
    }
}
