package vn.devpro.store.admin.customer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import vn.devpro.store.admin.customer.CustomerManagement;
public class CustomerManagement {
    private static List<Customer> customers = new ArrayList<>();
    private static int autoId = 1;
    static Scanner sc = new Scanner(System.in);

    public static void init() {
        customers.add(new Customer(autoId++, "KH1001", "Nguyen Van A", "0909123456"));
        customers.add(new Customer(autoId++, "KH1002", "Tran Thi B", "0912345678"));
        customers.add(new Customer(autoId++, "KH1003", "Le Van C", "0988123456"));
    }

    public static void execute() {
        while (true) {
            System.out.println("\n\t\tQUẢN LÝ KHÁCH HÀNG");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm mới");
            System.out.println("3. Sửa thông tin");
            System.out.println("4. Xóa");
            System.out.println("5. Sắp xếp theo tên");
            System.out.println("6. Tìm theo tên");
            System.out.println("0. Quay lại");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                	display();
                	break;
                case 2: add();
                	break;
                case 3: edit();
                    break;
                case 4: remove();
                	break;
                case 5: sort();
                	break;
                case 6: searchCusByName();
                	break;
                case 0: 
                	return; 
                default: 
                	System.out.println("Lựa chọn không đúng.");
            }
        }
    }

    private static void display() {
        System.out.println("\nDANH SÁCH KHÁCH HÀNG:");
        System.out.printf("%3s %-10s %-30s %-15s%n", "ID", "Mã KH", "Tên KH", "SĐT");
        for (Customer c : customers) {
            c.display();
        }
    }

    private static void add() {
        System.out.println("\n\tTHÊM MỚI KHÁCH HÀNG");
        System.out.print("\tNhập tên khách hàng: ");
        String name = sc.nextLine();

        if (name == null || name.trim().isEmpty()) {
            System.out.println("\tTên không được để trống.");
            return;
        }

        String code = "KH" + (1000 + autoId);
        Customer customer = new Customer(autoId++, code, name, code);
        customers.add(customer);
        System.out.println("\tThêm khách hàng thành công!");
    }

    private static void edit() {
        System.out.println("\n\tSỬA THÔNG TIN KHÁCH HÀNG");

        System.out.print("\tNhập mã khách hàng: ");
        String code = sc.nextLine();

        int index = findCustByCode(code);
        if (index == -1) {
            System.out.println("\tKhông tìm thấy khách hàng.");
            return;
        }

        System.out.print("\tNhập tên mới: ");
        String name = sc.nextLine();

        if (name == null || name.trim().isEmpty()) {
            System.out.println("\tTên không được để trống.");
            return;
        }

        customers.get(index).setName(name);
        System.out.println("\tSửa tên khách hàng thành công.");
    }

    private static void remove() {
        System.out.print("Nhập mã khách hàng cần xóa: ");
        String code = sc.nextLine();
        int index = findCustByCode(code);
        if (index == -1) {
            System.out.println("Không tìm thấy khách hàng!");
            return;
        }
        customers.remove(index);
        System.out.println("Đã xóa khách hàng thành công!");
    }

    private static void sort() {
        customers.sort(Comparator.comparing(Customer::getName, String.CASE_INSENSITIVE_ORDER));
        System.out.println("\tĐã sắp xếp danh sách theo tên.");
    }

    private static void searchCusByName() {
        System.out.print("Nhập tên cần tìm: ");
        String keyword = sc.nextLine().toLowerCase();
        System.out.printf("%3s %-10s %-30s %-15s%n", "ID", "Mã KH", "Tên KH", "SĐT");
        for (Customer c : customers) {
            if (c.getName().toLowerCase().contains(keyword)) {
                c.display();
            }
        }
    }

    public static String getNameById(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return customer.getName();
            }
        }
        return "Không xác định";
    }

    public static int findCustByCode(String code) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCode().equalsIgnoreCase(code)) {
                return i;
            }
        }
        return -1;
    }
    public static Customer getCusById(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }

    public static List<Customer> getCustomers() {
        return customers;
    }

    public static int getAutoId() {
        return autoId;
    }

    public static void setAutoId(int newAutoId) {
        autoId = newAutoId;
    }
}