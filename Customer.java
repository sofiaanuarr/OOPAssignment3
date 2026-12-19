public class Customer {
    private String customerID;
    private String customerName;
    private String contactNumber;

    public Customer() {
        this("C000", "Walk-in Customer", "-");
    }

    public Customer(String customerID, String customerName, String contactNumber) {
        setCustomerID(customerID);
        setCustomerName(customerName);
        setContactNumber(contactNumber);
    }

    public String getCustomerID() { return customerID; }
    public String getCustomerName() { return customerName; }
    public String getContactNumber() { return contactNumber; }

    public void setCustomerID(String customerID) {
        if (customerID != null && !customerID.trim().isEmpty()) {
            this.customerID = customerID.trim();
        }
    }

    public void setCustomerName(String customerName) {
        if (customerName != null && !customerName.trim().isEmpty()) {
            this.customerName = customerName.trim();
        }
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber != null && !contactNumber.trim().isEmpty()) {
            this.contactNumber = contactNumber.trim();
        }
    }

    public String getCustomerInformation() {
        return "Customer ID: " + customerID
            + "\nCustomer Name: " + customerName
            + "\nContact Number: " + contactNumber;
    }
}
