public class DineInCafe extends Cafe {
    private double serviceChargeRate;

    public DineInCafe() {
        super();
        serviceChargeRate = 0.05;
    }

    public DineInCafe(String name, String location, int openHour, int closeHour,
                      int totalTables, int occupiedTables, double dailySales,
                      double serviceChargeRate) {
        super(name, location, openHour, closeHour,
              totalTables, occupiedTables, dailySales);
        setServiceChargeRate(serviceChargeRate);
    }

    public double getServiceChargeRate() {
        return serviceChargeRate;
    }

    public void setServiceChargeRate(double rate) {
        if (rate >= 0 && Double.isFinite(rate)) serviceChargeRate = rate;
    }

    @Override
    public double calculateExtraCharge(double amount) {
        if (amount > 0 && Double.isFinite(amount)) {
            return amount * serviceChargeRate;
        }
        return 0.0;
    }
}
