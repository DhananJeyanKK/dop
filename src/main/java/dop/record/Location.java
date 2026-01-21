package dop.record;

public record Location(double lat, double lon) {
    //Write only compact cons.
    //Don't write canonical cons, because once initialized we can't change. Also, we might have to initialize the values.
    public Location{
        if(lon > 100){
            System.out.println("invalid location");
            lon = (double) (int) (lon * 100) / 100;
        }
    }
}
