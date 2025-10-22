package vn.devpro.store.admin.category;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class CategoryManagement {
	private static List<Category> categories = new ArrayList<Category>();
    private static int autoId = 1;

    static Scanner sc = new Scanner(System.in);

    public static void init() {
        categories.add(new Category(autoId++, "CL001", "Áo phông"));
        categories.add(new Category(autoId++, "CL002", "Quần jeans"));
        categories.add(new Category(autoId++, "CL003", "Giày thể thao"));
    }

    public static void execute() {
        do {
            System.out.println("\n\t\tCAP NHAT THONG TIN CHUNG LOAI");
            System.out.println("Chon mot chuc nang can thuc hien");
            System.out.println("\t1. Hien thi danh sach");
            System.out.println("\t2. Them moi chung loai");
            System.out.println("\t3. Sua thong tin chung loai");
            System.out.println("\t4. Xoa thong tin chung loai");
            System.out.println("\t5. Sap xep theo ten chung loai");
            System.out.println("\t0. Quay lai");

            System.out.print("Lua chon cua ban?: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    display();
                    break;
                case 2:
                    add();
                    break;
                case 3:
                    edit();
                    break;
                case 4:
                    remove();
                    break;
                case 5:
                    sort();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (true);
    }

    private static void display() {
        System.out.println("\n\t\tDANH SACH CHUNG LOAI SAN PHAM");
        System.out.printf("%-5s %-10s %-20s\n", "ID", "Ma", "Ten chung loai");
        for (Category category : categories) {
            category.display();
        }
    }

    private static void add() {
        System.out.println("\n\t\tTHEM MOI CHUNG LOAI");

        System.out.print("\tNhap ten chung loai: ");
        String name = sc.nextLine();

        if (name == null || name.trim().isEmpty()) {
            System.out.println("\tTen khong duoc de trong!");
            return;
        }

        int index = findByName(name);
        if (index != -1) {
            System.out.println("\tTen da ton tai!");
            return;
        }

        String code = "CL" + String.format("%03d", autoId);
        categories.add(new Category(autoId++, code, name));
        System.out.println("\tThem moi thanh cong!");
    }

    private static void edit() {
        System.out.println("\n\t\tSUA THONG TIN CHUNG LOAI");

        System.out.print("\tNhap ma chung loai: ");
        String code = sc.nextLine();

        int index = findCategoryByCode(code);
        if (index == -1) {
            System.out.println("\tMa chung loai khong ton tai!");
            return;
        }

        System.out.print("\tNhap ten moi: ");
        String name = sc.nextLine();

        if (name == null || name.trim().isEmpty()) {
            System.out.println("\tTen khong duoc de trong!");
            return;
        }

        if (findByName(name) != -1) {
            System.out.println("\tTen da ton tai!");
            return;
        }

        categories.get(index).setName(name);
        System.out.println("\tCap nhat thanh cong!");
    }

    private static void remove() {
        System.out.println("\n\t\tXOA THONG TIN CHUNG LOAI");

        System.out.print("\tNhap ma chung loai: ");
        String code = sc.nextLine();

        int index = findCategoryByCode(code);
        if (index == -1) {
            System.out.println("\tMa khong ton tai!");
            return;
        }

        categories.remove(index);
        System.out.println("\tXoa thanh cong!");
    }

    private static void sort() {
        Collections.sort(categories, new Comparator<Category>() {
            @Override
            public int compare(Category c1, Category c2) {
                return c1.getName().compareToIgnoreCase(c2.getName());
            }
        });
        System.out.println("\tDa sap xep xong theo ten!");
    }

    public static int findCategoryByCode(String code) {
        for (int i = 0; i < categories.size(); i++) {
            if (categories.get(i).getCode().equalsIgnoreCase(code.trim())) {
                return i;
            }
        }
        return -1;
    }

    private static int findByName(String name) {
        for (int i = 0; i < categories.size(); i++) {
            if (categories.get(i).getName().equalsIgnoreCase(name.trim())) {
                return i;
            }
        }
        return -1;
    }

    public static List<Category> getCategory() {
        return categories;
    }

    public static Category getById(int id) {
        for (Category c : categories) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public static String getNameById(int id) {
        for (Category c : categories) {
            if (c.getId() == id) return c.getName();
        }
        return null;
    }
}
