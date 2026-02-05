public class Salesperson extends Employee implements SalesAccess {

    private double salesAmount;

    public Salesperson(String name, String email, String password) {
        super(name, email, password);

    }

    @Override
    public String CheckSales(){
        return "Sales checked by Salesperson: " + getName();
    }

    public String Sell() {
        salesAmount += 1;
        return "Sale made by Salesperson: " + getName() + " (Sales Amount: " + salesAmount + ")";
    }

}
