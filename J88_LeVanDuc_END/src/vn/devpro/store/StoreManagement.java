package vn.devpro.store;

import java.util.Scanner;

import vn.devpro.store.admin.AdminManagement;
import vn.devpro.store.admin.category.CategoryManagement;
import vn.devpro.store.admin.customer.CustomerManagement;
import vn.devpro.store.admin.order.OrderManagement;
import vn.devpro.store.admin.product.ProductManagement;
import vn.devpro.store.user.CartManagement;

public class StoreManagement {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        CategoryManagement.init();
        ProductManagement.init();
        CustomerManagement.init(); 

        do {
            System.out.println("\n\tCHƯƠNG TRÌNH QUẢN LÝ CỬA HÀNG");
            System.out.println("CHỌN CHỨC NĂNG:");
            System.out.println("\t1. CẬP NHẬT THÔNG TIN HỆ THỐNG (Admin)");
            System.out.println("\t2. QUẢN LÝ MUA HÀNG (User)");
            System.out.println("\t3. HIỂN THỊ TẤT CẢ HÓA ĐƠN");
            System.out.println("\t0. THOÁT");
            System.out.print("LỰA CHỌN CỦA BẠN: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    AdminManagement.execute(); 
                    break;
                case 2:
                    CartManagement.execute();
                    break;
                case 3:
                    OrderManagement.displayAllOrders(); 
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại!");
            }
        } while (true);
    }
}
