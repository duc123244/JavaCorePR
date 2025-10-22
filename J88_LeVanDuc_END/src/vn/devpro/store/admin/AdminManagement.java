package vn.devpro.store.admin;

import java.util.Scanner;

import vn.devpro.store.admin.category.CategoryManagement;
import vn.devpro.store.admin.customer.CustomerManagement;
import vn.devpro.store.admin.order.OrderManagement;
import vn.devpro.store.admin.product.ProductManagement;

public class AdminManagement {

		static Scanner sc = new Scanner(System.in);

		public static void execute() {
			do {
				System.out.println("\n\t\tQUAN LY HE THONG CUA HANG QUAN AO");
				System.out.println("Chon chuc nang can thuc hien:");
				System.out.println("\t1. Quan ly nha cung cap");
				System.out.println("\t2. Quan ly san pham");
				System.out.println("\t3. Quan ly khach hang");
				System.out.println("\t4. Quan ly hoa don (don hang)");
				System.out.println("\t0. Thoat");

				System.out.print("Lua chon cua ban: ");
				int chon = Integer.parseInt(sc.nextLine());

				switch (chon) {
				case 1:
					CategoryManagement.execute();
					break;
				case 2:
					ProductManagement.execute();
					break;
				case 3:
					CustomerManagement.execute();
					break;
				case 4:
					OrderManagement.displayAllOrders();
					break;
				case 0:
					System.exit(0);
					return;
				default:
					System.out.println("Lua chon khong dung, vui long thu lai.");
				}
			} while (true);
		}
}
