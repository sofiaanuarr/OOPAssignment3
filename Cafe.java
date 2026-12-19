public class Cafe {
    private String name;
    private String location;
    private int openHour;
    private int closeHour;
    private int totalTables;
    private int occupiedTables;
    private double dailySales;

    public Cafe() {
        this("Unknown Cafe", "Unknown", 8, 22, 10, 0, 0.0);
    }

    public Cafe(String name, String location, int openHour, int closeHour,
                int totalTables, int occupiedTables, double dailySales) {
        setName(name);
        setLocation(location);
        setOpenHour(openHour);
        setCloseHour(closeHour);
        setTotalTables(totalTables);
        setOccupiedTables(occupiedTables);
        setDailySales(dailySales);
    }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getOpenHour() { return openHour; }
    public int getCloseHour() { return closeHour; }
    public int getTotalTables() { return totalTables; }
    public int getOccupiedTables() { return occupiedTables; }
    public double getDailySales() { return dailySales; }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) this.name = name.trim();
    }

    public void setLocation(String location) {
        if (location != null && !location.trim().isEmpty()) this.location = location.trim();
    }

    public void setOpenHour(int openHour) {
        if (openHour >= 0 && openHour <= 23) this.openHour = openHour;
    }

    public void setCloseHour(int closeHour) {
        if (closeHour >= 0 && closeHour <= 23) this.closeHour = closeHour;
    }

    public void setTotalTables(int totalTables) {
        if (totalTables >= occupiedTables && totalTables >= 0) {
            this.totalTables = totalTables;
        }
    }

    public void setOccupiedTables(int occupiedTables) {
        if (occupiedTables >= 0 && occupiedTables <= totalTables) {
            this.occupiedTables = occupiedTables;
        }
    }

    public void setDailySales(double dailySales) {
        if (dailySales >= 0 && Double.isFinite(dailySales)) {
            this.dailySales = dailySales;
        }
    }

    public int getAvailableTables() {
        return totalTables - occupiedTables;
    }

    public boolean isOpen(int hour) {
        if (hour < 0 || hour > 23) return false;
        if (openHour < closeHour) return hour >= openHour && hour < closeHour;
        if (openHour > closeHour) return hour >= openHour || hour < closeHour;
        return false;
    }

    public boolean seatCustomers(int numberOfTables) {
        if (numberOfTables <= 0 || numberOfTables > getAvailableTables()) {
            return false;
        }
        occupiedTables += numberOfTables;
        return true;
    }

    public boolean freeTables(int numberOfTables) {
        if (numberOfTables <= 0 || numberOfTables > occupiedTables) {
            return false;
        }
        occupiedTables -= numberOfTables;
        return true;
    }

    public String getOccupancyStatus() {
        if (occupiedTables == 0) return "Empty";
        if (occupiedTables == totalTables) return "Full";
        return "Busy";
    }

    public void recordSales(double amount) {
        if (amount > 0 && Double.isFinite(amount)) dailySales += amount;
    }

    // Base implementation. Child classes override this method.
    public double calculateExtraCharge(double amount) {
        return 0.0;
    }

    public String getCafeInformation() {
        return "Cafe: " + name
            + "\nLocation: " + location
            + "\nOpening Hours: " + openHour + ":00 - " + closeHour + ":00"
            + "\nTotal Tables: " + totalTables
            + "\nOccupied Tables: " + occupiedTables
            + "\nAvailable Tables: " + getAvailableTables()
            + "\nOccupancy: " + getOccupancyStatus()
            + "\nDaily Sales: RM" + String.format("%.2f", dailySales);
    }
}
