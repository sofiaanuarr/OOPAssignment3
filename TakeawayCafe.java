public class TakeawayCafe extends Cafe {
    private double packagingFee;

    public TakeawayCafe() {
        super();
        packagingFee = 1.00;
    }

    public TakeawayCafe(String name, String location, int openHour, int closeHour,
                        int totalTables, int occupiedTables, double dailySales,
                        double packagingFee) {
        super(name, location, openHour, closeHour,
              totalTables, occupiedTables, dailySales);
        setPackagingFee(packagingFee);
    }

    public double getPackagingFee() {
        return packagingFee;
    }

    public void setPackagingFee(double fee) {
        if (fee >= 0 && Double.isFinite(fee)) packagingFee = fee;
    }

    @Override
    public double calculateExtraCharge(double amount) {
        if (amount > 0 && Double.isFinite(amount)) return packagingFee;
        return 0.0;
    }
}
