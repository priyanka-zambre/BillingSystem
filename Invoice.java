import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private Customer customer;
    private List<Service> servicesList;
    private double totalAmount;

    public Invoice(Customer customer ) {
        this.customer = customer;
        this.servicesList = new ArrayList<>();
        this.totalAmount = 0;
    }

    public void addService(Service service) {
        servicesList.add(service);
        totalAmount += service.getPrice();
    }


    public void printInvoice() {
        System.out.println("------------Invoice------------");
        System.out.println();
        System.out.println("customer:"+ customer.getName()+"|Phone:"+customer.getPhone()+" | Car:"+customer.getCar().getModel()+"|Number:"+customer.getCar().getCarNumber());
        System.out.println("Services:");
        for (int i=0;i<servicesList.size();i++)
        {
            System.out.println((i+1)+" "+servicesList.get(i).getName() +" :₹"+servicesList.get(i).getPrice());
        }
        for(Service service:servicesList)
        {

        }
         System.out.println("Total Amount:₹"+totalAmount);
        System.out.println("________________Thank You________________");
    }
}