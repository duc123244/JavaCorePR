package vn.devpro.store.admin.order;

import java.util.ArrayList;
import java.util.List;

import vn.devpro.store.admin.customer.Customer;
import vn.devpro.store.admin.customer.CustomerManagement;

public class Order {
    private int id;
    private String code;
    private int customerId;
    private List<ProductInOrder> products = new ArrayList<>();

    public Order() {
    }

    public Order(int id, String code, int customerId, List<ProductInOrder> products) {
        this.id = id;
        this.code = code;
        this.customerId = customerId;
        this.products = products;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public List<ProductInOrder> getProducts() {
        return products;
    }

    public void setProducts(List<ProductInOrder> products) {
        this.products = products;
    }

    public double totalAmount() {
        double total = 0;
        for (ProductInOrder item : products) {
            total += item.totalPrice();
        }
        return total;
    }

    public void display() {
        System.out.println("\n\t\tCHI TIẾT HÓA ĐƠN");
        System.out.println("Mã hóa đơn: " + code);

        Customer customer = CustomerManagement.getCusById(customerId);
        if (customer != null) {
            System.out.println("Khách hàng: " + customer.getName() + " - " + customer.getMobile());
        } else {
            System.out.println("Khách hàng: Không xác định");
        }

        System.out.printf("%-25s %,8s %,15s %,15s%n", "Tên sản phẩm", "Số lượng", "Đơn giá", "Thành tiền");
        for (ProductInOrder item : products) {
            item.display();
        }

        System.out.printf("Tổng thanh toán: %,.2f%n", totalAmount());
    }
}
