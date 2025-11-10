public class Residential_Site extends Site {

    public Residential_Site(int units, double rate) {
        super(units, rate);
    }
    private double getBillableAmount (){
        double base = _units * _rate;
        double tax = base * Site.TAX_RATE;
        return base + tax;
    }
}
