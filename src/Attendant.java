public class Attendant extends Employee {

    private double paymentsReceived;

    public Attendant(String name, String email, String password) {
        super(name, email, password);
    }

    public String ReceivePayment() {
        paymentsReceived += 1; 
        return "Payment received by Attendant: " + getName() + " (Total Payments Received: " + paymentsReceived + ")";
    }

    public String ClosePayments() {
        String report = "Closing payments for Attendant: " + getName() + "\nTotal Payments Received: " + paymentsReceived;
        paymentsReceived = 0; 
        return report;
    }

}
