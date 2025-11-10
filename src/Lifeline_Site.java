public class Lifeline_Site {

    public Lifeline_Site(int units, double rate) {
        super(units, rate);
    }
    private double getBillableAmount(){
        double base = _units * _rate * 0.5;
        double tax = base * Site.TAX_RATE * 0.2;
        return base + tax;
    }
}
