package vn.devpro.store.user;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import vn.devpro.store.admin.customer.Customer;
import vn.devpro.store.admin.customer.CustomerManagement;
import vn.devpro.store.admin.product.Product;
import vn.devpro.store.admin.product.ProductManagement;

public class Cart {
    private int id;
    private int customerId;
    private List<CartProduct> cartProducts = new ArrayList<>();

    public Cart() {}

    public Cart(int id, int customerId, List<CartProduct> cartProducts) {
        this.id = id;
        this.customerId = customerId;
        this.cartProducts = cartProducts;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public List<CartProduct> getCartProducts() {
        return cartProducts;
    }

    public void setCartProducts(List<CartProduct> cartProducts) {
        this.cartProducts = cartProducts;
    }

    public double totalCartPrice() {
        double total = 0;
        for (CartProduct cp : cartProducts) {
            total += cp.totalPrice();
        }
        return total;
    }

    public void display() {
        System.out.println("\n\t\tGIỎ HÀNG CỦA BẠN");

        String customerName = CustomerManagement.getNameById(customerId);
        System.out.println("\tKhách hàng: " + customerName);
        System.out.println("\tDanh sách sản phẩm:");
        System.out.printf("%-25s %8s %15s %15s%n",
                "Tên sản phẩm", "Số lượng", "Đơn giá", "Thành tiền");

        for (CartProduct cp : cartProducts) {
            cp.display();
        }

        System.out.printf("Tổng thanh toán: %,.2f%n", totalCartPrice());
    }

    public void addProduct() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sản phẩm: ");
        String code = sc.nextLine();

        int index = ProductManagement.findProductByCode(code);
        if (index == -1) {
            System.out.println("Sản phẩm không tồn tại.");
            return;
        }

        Product product = ProductManagement.getProducts().get(index);
        System.out.print("Nhập số lượng: ");
        int quantity = Integer.parseInt(sc.nextLine());

        if (quantity < 1) {
            System.out.println("Số lượng phải lớn hơn 0.");
            return;
        }

        int existingIndex = findCartProductByID(product.getId());
        if (existingIndex == -1) {
            cartProducts.add(new CartProduct(product.getId(), quantity));
        } else {
            CartProduct cp = cartProducts.get(existingIndex);
            cp.setQuantity(cp.getQuantity() + quantity);
        }

        System.out.println("Đã thêm vào giỏ hàng.");
    }

    public void editProduct() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sản phẩm: ");
        String code = sc.nextLine();

        Product product = ProductManagement.getProductByCode(code);
        if (product == null) {
            System.out.println("Sản phẩm không tồn tại.");
            return;
        }

        int index = findCartProductByID(product.getId());
        if (index == -1) {
            System.out.println("Sản phẩm không có trong giỏ hàng.");
            return;
        }

        System.out.print("Nhập số lượng mới: ");
        int quantity = Integer.parseInt(sc.nextLine());

        if (quantity < 1) {
            System.out.println("Số lượng không hợp lệ.");
            return;
        }

        cartProducts.get(index).setQuantity(quantity);
        System.out.println("Đã cập nhật số lượng.");
    }

    public void deleteProduct() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sản phẩm muốn xóa: ");
        String code = sc.nextLine();

        Product product = ProductManagement.getProductByCode(code);
        if (product == null) {
            System.out.println("Sản phẩm không tồn tại.");
            return;
        }

        int index = findCartProductByID(product.getId());
        if (index == -1) {
            System.out.println("Sản phẩm không có trong giỏ hàng.");
            return;
        }

        cartProducts.remove(index);
        System.out.println("Đã xóa sản phẩm khỏi giỏ hàng.");
    }

    public void checkout() {
        Scanner sc = new Scanner(System.in);

        if (cartProducts.isEmpty()) {
            System.out.println("Giỏ hàng rỗng.");
            return;
        }

        System.out.print("Bạn đã có tài khoản? (1-Có, 0-Không): ");
        int choice = Integer.parseInt(sc.nextLine());

        if (choice == 1) {
            System.out.print("Nhập mã khách hàng: ");
            String code = sc.nextLine();
            int index = CustomerManagement.findCustByCode(code);
            if (index == -1) {
                System.out.println("Khách hàng không tồn tại.");
                return;
            }
            this.customerId = CustomerManagement.getCustomers().get(index).getId();
        } else {
            System.out.print("Nhập tên khách hàng mới: ");
            String name = sc.nextLine();
            if (name.trim().isEmpty()) {
                System.out.println("Tên không được để trống.");
                return;
            }

            int autoId = CustomerManagement.getAutoId();
            String newCode = "KH" + (1000 + autoId);
            Customer newCustomer = new Customer(autoId, newCode, name, newCode);
            CustomerManagement.getCustomers().add(newCustomer);
            CustomerManagement.setAutoId(autoId + 1);

            this.customerId = newCustomer.getId();
        }

        this.id = CartManagement.autoId++;
        display();
    }

    public int findCartProductByID(int productId) {
        for (int i = 0; i < cartProducts.size(); i++) {
            if (cartProducts.get(i).getProductId() == productId) {
                return i;
            }
        }
        return -1;
    }
}
