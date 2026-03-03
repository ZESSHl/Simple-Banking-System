import java.util.ArrayList;

public class Bank {
    private String bankName;
    private ArrayList<Customer> customers = new ArrayList<>();

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    public String getBankName() {
        return bankName;
    }

    public void addCustomer(String fName, String lName) {
        customers.add(new Customer(fName, lName));
    }

    public int getNumberOfCustomers() {
        return customers.size();
    }

    public Customer getCustomer(int index) {
        return customers.get(index);
    }

    public Customer findCustomerByFirstName(String firstName) {
        for (Customer c : customers) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {
                return c;
            }
        }
        return null;
    }

    public boolean deleteCustomerByFirstName(String firstName) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getFirstName().equalsIgnoreCase(firstName)) {
                customers.remove(i);
                return true;
            }
        }
        return false;
    }

    public void displayCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers in the bank.");
            return;
        }

        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            String accStatus = (c.getAccount() == null) ? "No Account" : ("Balance: " + c.getAccount().getBalance());
            System.out.println("[" + i + "] " + c.getFirstName() + " " + c.getLastName() + " | " + accStatus);
        }
    }

    public boolean openAccountForCustomer(String firstName) {
        Customer c = findCustomerByFirstName(firstName);
        if (c == null) return false;

        if (c.getAccount() != null) {
            return true;
        }

        c.setAccount(new Account());
        return true;
    }
}
