package vn.devpro.store.admin.product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import vn.devpro.store.admin.category.CategoryManagement;

public class ProductManagement {

    private static List<Product> products = new ArrayList<Product>();
    private static int autoId = 1;
    private static Scanner sc = new Scanner(System.in);

    public static void init() {
        products.add(new Product(autoId++, 1, "P001", "Áo thun nam", 20, 199000));
        products.add(new Product(autoId++, 2, "P002", "Quần jean nữ", 15, 299000));
        products.add(new Product(autoId++, 3, "P003", "Áo khoác unisex", 10, 399000));
    }

    public static void execute() {
        while (true) {
            System.out.println("\n\t\tCAP NHAT SAN PHAM");
            System.out.println("1. Xem danh sach san pham");
            System.out.println("2. Them san pham moi");
            System.out.println("3. Sua thong tin san pham");
            System.out.println("4. Xoa san pham");
            System.out.println("5. Sap xep theo ten san pham");
            System.out.println("6. Tim theo ten san pham");
            System.out.println("7. Tim theo chủng loại");
            System.out.println("0. Quay lai");
            System.out.print("Lua chon: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: display(); break;
                case 2: add(); break;
                case 3: edit(); break;
                case 4: remove(); break;
                case 5: sort(); break;
                case 6: searchByName(); break;
                case 7: searchByCategory(); break;
                case 0: return;
                default: System.out.println("Lua chon khong hop le!"); break;
            }
        }
    }

    private static void display() {
        System.out.println("\nDANH SACH SAN PHAM");
        System.out.printf("%-3s %-20s %-10s %-30s %8s %15s%n", "ID", "Chủng loại", "Mã SP", "Tên SP", "Số lượng", "Giá");

        for (Product p : products) {
            p.display();
        }
    }

    private static void add() {
        System.out.println("\nTHEM SAN PHAM MOI");

        System.out.print("Nhap ten san pham: ");
        String name = sc.nextLine();

        if (name.isEmpty()) {
            System.out.println("Ten khong duoc de trong.");
            return;
        }

        if (findProductByName(name) != -1) {
            System.out.println("Ten san pham da ton tai.");
            return;
        }

        System.out.print("Nhap ma chủng loại: ");
        String categoryCode = sc.nextLine();
        int categoryIndex = CategoryManagement.findCategoryByCode(categoryCode);
        if (categoryIndex == -1) {
            System.out.println("Chủng loại khong ton tai.");
            return;
        }
        int categoryId = CategoryManagement.getCategory().get(categoryIndex).getId();

        System.out.print("Nhap so luong: ");
        int quantity = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap gia: ");
        double price = Double.parseDouble(sc.nextLine());

        String code = "P" + String.format("%03d", autoId);
        products.add(new Product(autoId++, categoryId, code, name, quantity, price));
        System.out.println("Them moi thanh cong!");
    }

    private static void edit() {
        System.out.print("\nNhap ma san pham can sua: ");
        String code = sc.nextLine();

        int index = findProductByCode(code);
        if (index == -1) {
            System.out.println("San pham khong ton tai.");
            return;
        }

        products.get(index).edit();
    }

    private static void remove() {
        System.out.print("\nNhap ma san pham can xoa: ");
        String code = sc.nextLine();

        int index = findProductByCode(code);
        if (index == -1) {
            System.out.println("San pham khong ton tai.");
            return;
        }

        products.remove(index);
        System.out.println("Xoa thanh cong!");
    }

    private static void sort() {
        Collections.sort(products, Comparator.comparing(Product::getName, String.CASE_INSENSITIVE_ORDER));
        System.out.println("Da sap xep theo ten san pham.");
    }

    private static void searchByName() {
        System.out.print("Nhap tu khoa ten san pham: ");
        String keyword = sc.nextLine().toLowerCase();

        System.out.println("\nKet qua tim kiem:");
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(keyword)) {
                p.display();
            }
        }
    }

    private static void searchByCategory() {
        System.out.print("Nhap ma chủng loại: ");
        String categoryCode = sc.nextLine();

        int index = CategoryManagement.findCategoryByCode(categoryCode);
        if (index == -1) {
            System.out.println("Chủng loại khong ton tai.");
            return;
        }

        int categoryId = CategoryManagement.getCategory().get(index).getId();

        System.out.println("\nKet qua tim kiem:");
        for (Product p : products) {
            if (p.getCategoryId() == categoryId) {
                p.display();
            }
        }
    }

    public static int findProductByCode(String code) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getCode().equalsIgnoreCase(code)) {
                return i;
            }
        }
        return -1;
    }
    public static Product getProductByCode(String code) {
        for (Product p : products) {
            if (p.getCode().equalsIgnoreCase(code)) {
                return p;
            }
        }
        return null;
    }

    public static int findProductByName(String name) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getName().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }
    public static int findProductById(int id) {

		for (int index = 0; index < products.size(); index++) {
			if (products.get(index).getId() == id) {
				return index;
			}
		}
		return -1;
	}
    public static Product getProductById(int id) {
    	for (Product product : products) {
    		if (product.getId() == id) {
    			return product;
    		}
    	}
    	return null; 
    }

    public static List<Product> getProducts() {
        return products;
    }
}