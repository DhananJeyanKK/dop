package dop.dop;

public class AuditRules {
    public static void audit(Trade trade) {
        var auditInfo = switch (trade){
            //case Buy buy when buy.quantity() > 5000 -> "Auditing large buy";
           // Destructing - case Buy(String com, int quan) when quan > 5000 -> "Auditing large buy";
            //case Buy(var com, var quan) when qu   an > 5000 -> "Auditing large buy";
            //you don't care about the variable so _
            case Buy(_, var quan) when quan > 5000 -> "Auditing large buy";
            case Buy(_,_) -> "...";
            case Sell(_, int quan) when quan > 10000 -> "Auditing large sell";
            case Sell(_,_) -> "...";
        };
        System.out.println(auditInfo);
    }

    /* Using Pattern matching - Using DOP

            + Code is not violating DRY
            + Code is simple and easy to read and understand.
            + We did not need factory
            + We did not create parellel hirerachy (meaning - Trade is having TradeAuditor, Buy is having BuyAuditor etc)

            - We are violating OCP
            - When a new trade is added we still get JIRA ticket


            Question :
                How often we have to change the code for new type of trade?

            Let say 3rd party adds Sealed in its Trade interface its more secure.
                default is not required now because of Sealed trade.
                You can choose to add default but when a new trade is added then it doesn't get noticed.
                When you look at the class without writing defaul in java -
                        class file will have default with unexpected type. (Match exception).


            Client ---- Your code --- Third Party

                Third Party changes code to add a new type for sealed hierarachy.
                Client code has changed to use the new type from third party.

                1. You compile your code and get compilation error due to missing default and not handling newly introduced type.
                2. You use the new version of Third Party and you don't compile your code.
                   The default that the compiler write kicks in to your defense during testing.
     */
}
