public class App {
    public static void main(String[] args) throws Exception {
        
        Attendant attendant = new Attendant("Alice", "alice@example.com", "password123");
        Manager manager = new Manager("João", "joão@joão.com", "joao123");
        Salesperson salesperson = new Salesperson("Bob", "bob@example.com", "bob123");
        
        System.out.println(attendant.ReceivePayment());
        System.out.println(attendant.ReceivePayment());
        System.out.println(attendant.ReceivePayment());
        System.out.println(attendant.ClosePayments());

        System.out.println(attendant.ReceivePayment());
        System.out.println(attendant.ReceivePayment());
        System.out.println(attendant.ReceivePayment());
        System.out.println(attendant.ClosePayments());

        System.out.println(manager.Login());    
        System.out.println(manager.generateReport());
        System.out.println(manager.CheckSales());
        System.out.println(manager.Logoff());
        System.out.println(salesperson.Login());
        System.out.println(salesperson.Sell());
        System.out.println(salesperson.CheckSales());
        System.out.println(salesperson.Logoff());
        
    }
}
