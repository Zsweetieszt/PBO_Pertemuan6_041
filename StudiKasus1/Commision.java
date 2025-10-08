package StudiKasus1;

public class Commision extends Hourly {
    private double totalSales;
    private double commisionRate;

    public Commision(String eName, String eAddress, String ePhone, String socSecNumber, double rate, double commisionRate) {
        super(eName, eAddress, ePhone, socSecNumber, rate);

        this.commisionRate = commisionRate;

        this.totalSales = 0;
    }

    public void addSales(double sales) {
        this.totalSales += sales;
    }

    @Override
    public double pay() {
        double payment = super.pay() + (totalSales * commisionRate);

        totalSales = 0; // reset total sales after payment

        return payment;
    }
}
