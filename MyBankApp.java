import java.util.Scanner;

public class MyBankApp {

    private static void printMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Bank Endmin");
        System.out.println("2. Customer");
        System.out.println("0. Quit");
        System.out.print("Choose: ");
    }

    private static void printAdminMenu() {
        System.out.println("\n--- ENDMIN MENU ---");
        System.out.println("1. Add Customer");
        System.out.println("2. Search Customer (by First Name) and Display Details");
        System.out.println("3. Delete Customer (by First Name)");
        System.out.println("4. Display Customers");
        System.out.println("5. Create Account for Customer");
        System.out.println("0. Back to Main Menu");
        System.out.print("Choose: ");
    }

    private static void printCustomerMenu() {
        System.out.println("\n--- CUSTOMER MENU ---");
        System.out.println("1. Balance Inquiry");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer (to a different account)");
        System.out.println("0. Logout");
        System.out.print("Choose: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank("Mazebank");

        bank.addCustomer("Marin", "Kitagawa");
        bank.addCustomer("Gojo", "Wakana");
        bank.addCustomer("Ben", "Dover");
        bank.addCustomer("Jane", "Doe");

        while (true) {
            printMainMenu();
            int mainChoice = sc.nextInt();
            sc.nextLine();

            if (mainChoice == 0) {
                System.out.println("Session Ended");
                break;
            }

            // ================= ENDMIN =================
            if (mainChoice == 1) {
                while (true) {
                    printAdminMenu();
                    int adminChoice = sc.nextInt();
                    sc.nextLine();

                    if (adminChoice == 0) break;

                    if (adminChoice == 1) {
                        System.out.print("First name: ");
                        String fn = sc.nextLine();
                        System.out.print("Last name: ");
                        String ln = sc.nextLine();
                        bank.addCustomer(fn, ln);
                        System.out.println("Customer added: " + fn + " " + ln);

                    } else if (adminChoice == 2) {
                        System.out.print("Enter first name to search: ");
                        String fn = sc.nextLine();
                        Customer c = bank.findCustomerByFirstName(fn);

                        if (c == null) {
                            System.out.println("Customer not found.");
                        } else {
                            System.out.println("Customer: " + c.getFirstName() + " " + c.getLastName());
                            if (c.getAccount() == null) {
                                System.out.println("Account: (none)");
                            } else {
                                System.out.println("Balance: " + c.getAccount().getBalance());
                            }
                        }

                    } else if (adminChoice == 3) {
                        System.out.print("Enter first name to delete: ");
                        String fn = sc.nextLine();
                        boolean deleted = bank.deleteCustomerByFirstName(fn);
                        System.out.println(deleted ? "Customer deleted." : "Customer not found.");

                    } else if (adminChoice == 4) {
                        System.out.println("\nCustomers in " + bank.getBankName() + ":");
                        bank.displayCustomers();

                    } else if (adminChoice == 5) {
                        System.out.print("Enter first name to open account: ");
                        String fn = sc.nextLine();
                        Customer c = bank.findCustomerByFirstName(fn);

                        if (c == null) {
                            System.out.println("Customer not found.");
                        } else {
                            if (c.getAccount() != null) {
                                System.out.println("This customer already has an account.");
                            } else {
                                bank.openAccountForCustomer(fn);
                                System.out.println("Account created for " + c.getFirstName()
                                        + " with initial balance " + c.getAccount().getBalance());
                            }
                        }

                    } else {
                        System.out.println("Invalid choice.");
                    }
                }
            }

            // ================= CUSTOMER =================
            else if (mainChoice == 2) {
                System.out.print("Enter your FIRST NAME: ");
                String fn = sc.nextLine();

                Customer current = bank.findCustomerByFirstName(fn);
                if (current == null) {
                    System.out.println("Customer not found. Ask an Endmin to add you.");
                    continue;
                }
                if (current.getAccount() == null) {
                    System.out.println("You don't have an account yet. Ask an Endmin to create it.");
                    continue;
                }

                System.out.println("Welcome, " + current.getFirstName() + " " + current.getLastName() + "!");

                while (true) {
                    printCustomerMenu();
                    int custChoice = sc.nextInt();
                    sc.nextLine();

                    if (custChoice == 0) {
                        System.out.println("Logged out.");
                        break;
                    }

                    if (custChoice == 1) {
                        System.out.println("Balance: " + current.getAccount().getBalance());

                    } else if (custChoice == 2) {
                        System.out.print("Deposit amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();

                        boolean ok = current.getAccount().deposit(amt);
                        System.out.println(ok ? "Deposit successful." : "Deposit failed.");
                        System.out.println("Balance: " + current.getAccount().getBalance());

                    } else if (custChoice == 3) {
                        System.out.print("Withdraw amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();

                        boolean ok = current.getAccount().withdraw(amt);
                        System.out.println(ok ? "Withdraw successful." : "Withdraw failed (not enough balance or invalid).");
                        System.out.println("Balance: " + current.getAccount().getBalance());

                    } else if (custChoice == 4) {
                        System.out.print("Transfer to FIRST NAME: ");
                        String toName = sc.nextLine();

                        Customer receiver = bank.findCustomerByFirstName(toName);
                        if (receiver == null) {
                            System.out.println("Receiver not found.");
                            continue;
                        }
                        if (receiver.getAccount() == null) {
                            System.out.println("Receiver has no account.");
                            continue;
                        }

                        System.out.print("Transfer amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();

                        boolean ok = current.getAccount().transferTo(receiver.getAccount(), amt);
                        System.out.println(ok ? "Transfer successful." : "Transfer failed (not enough balance or invalid).");
                        System.out.println("Your balance: " + current.getAccount().getBalance());

                    } else {
                        System.out.println("Invalid choice.");
                    }
                }
            }

            else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}
