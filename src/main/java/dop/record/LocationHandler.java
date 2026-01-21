package dop.record;

public class LocationHandler {
    static void main() {
        var location = new Location(-234234, 234);
        //we don't write con unless we need
            //data validation or data transformation
        System.out.println(location.lat());
        System.out.println(location.lon());
    }
}
