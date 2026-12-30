package com.technical;

import java.util.List;
import java.util.Map;

import com.technical.model.BankAccount;
import com.technical.model.ContractEmployee;
import com.technical.model.Employee;
import com.technical.model.Inventory;
import com.technical.model.OrderLine;
import com.technical.model.PermanentEmployee;
import com.technical.model.Product;
import com.technical.model.ShoppingCart;
import com.technical.service.PayrollService;

public class App {
    public static void main(String[] args) {
        // Output question 1
        BankAccount account = new BankAccount(100000);
        account.deposite(50000);
        account.withDraw(30000);

        System.err.println("Output question 1: ");
        System.out.println(account.getBalance());
        System.err.println("");

        // Output question 2
        List<Employee> employees = List.of(
                new PermanentEmployee("Andi", 5000000, 500000),
                new ContractEmployee("Budi", 120, 25000));

        PayrollService service = new PayrollService();
        System.out.println("Output question 2:");
        System.out.println(service.calculateTotalSalary(employees));
        System.out.println("");

        // question 3
        Product keyboard = new Product(1, "Keyboard", 300000);
        Product mouse = new Product(2, "Mouse", 150000);

        ShoppingCart cart = new ShoppingCart();

        cart.addItem(keyboard, 2);
        cart.addItem(mouse, 1);
        cart.addItem(keyboard, 1);
        System.out.println(cart.getTotalPrice());

        cart.removeItem(1);
        System.out.println(cart.getTotalPrice());
        System.out.println("");

        // question 4
        Inventory inventory = new Inventory(Map.of(1, 10, 2, 5, 3, 8));
        List<OrderLine> items = List.of(
                new OrderLine(1, 3), new OrderLine(2, 2));
        System.out.println(inventory.processOrder(items));

        System.out.println(inventory.getStock(1));
        System.out.println(inventory.getStock(2));
        System.out.println(inventory.getStock(3));
    }
}
