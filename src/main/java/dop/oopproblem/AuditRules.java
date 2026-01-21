package dop.oopproblem;

import java.lang.reflect.InvocationTargetException;

public class AuditRules {
    public static void audit(Trade trade){
        //We have to audit them now.
        TradeAuditor tradeAuditor = createAuditor(trade);
        tradeAuditor.audit(trade);
    }

    private static TradeAuditor createAuditor(Trade trade) {
        var klassName = "dop.oopproblem." + trade.getClass().getSimpleName() + "Auditor";

        TradeAuditor tradeAuditor = null;
        try {
            tradeAuditor = (TradeAuditor) Class.forName(klassName).getDeclaredConstructor().newInstance();
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        return tradeAuditor;
    }

    //Realize - Both in life and programming we rarely choose, instead we mostly compromise.
    //Everyday is really evaluating trade offs (What do I gain, what do I loose)

    //Using OOP
        // + We used OCP - the auditors is extensible for addition of new trade classes.
        // - We violated DRY principle - Copy pasting entire code of Buy and Sell auditing logic.
                //When a new trade class is added, we have to create a new auditor like BuyAuditor and SellAuditor.
        // - We are using factory to create an auditor for the given trade.
        // - the code is quite complex, we celebrate complex code by giving its a design pattern name.
        // - When a language is powerful, we use features instead of design patterns. - It comes to address the lack of language powerful
        // - hard to explain, hard to reason about.
        // - when a new type of trade is added, you don't get any compilation if you don't write a new auditor
        // - I would rather get a compilation than a JIRA ticket.

}
