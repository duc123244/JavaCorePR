package vn.devpro.store.admin.order;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderManagement {
	private static List<Order> orders = new ArrayList<>();
	private static Scanner sc = new Scanner(System.in);

	public static List<Order> getOrders() {
		return orders;
	}

	public static void addOrder(Order order) {
		orders.add(order);
		System.out.println("\tThanh toán thành công. Hóa đơn đã được lưu!");
	}

	public static void displayAllOrders() {
		System.out.println("\n\t\tDANH SÁCH HÓA ĐƠN");
		if (orders.isEmpty()) {
			System.out.println("\tChưa có hóa đơn nào!");
			return;
		}
		for (Order order : orders) {
			order.display();
			System.out.println("--------------------------------------------------");
		}
	}

	public static void execute() {
		while (true) {
			System.out.println("\n=== QUẢN LÝ HÓA ĐƠN ===");
			System.out.println("1. Hiển thị tất cả hóa đơn");
			System.out.println("0. Quay lại");

			System.out.print("Lựa chọn: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
				case 1:
					displayAllOrders();
					break;
				case 0:
					return;
				default:
					System.out.println("Lựa chọn không hợp lệ!");
			}
		}
	}
}
