package vn.devpro.store.admin.product;

import java.util.Scanner;

import vn.devpro.store.admin.category.CategoryManagement;

public class Product {

	private int id;
	private int categoryId;
	private String code;
	private String name;
	private int quantity;
	private double price;

	public Product() {
		super();
	}

	public Product(int id, int categoryId, String code, String name, int quantity, double price) {
		this.id = id;
		this.categoryId = categoryId;
		this.code = code;
		this.name = name;
		this.quantity = quantity;
		this.price = price;
	}

	public void display() {
		String categoryName = CategoryManagement.getNameById(this.categoryId);
		System.out.printf("%3d %-20s %-10s %-30s %,8d %,15.2f%n", 
			this.id, categoryName, this.code, this.name, this.quantity, this.price);
	}

	public void edit() {
		Scanner sc = new Scanner(System.in);

		do {
			System.out.println("== CHỈNH SỬA SẢN PHẨM ==");
			System.out.println("\t1. Sửa chủng loại");
			System.out.println("\t2. Sửa tên sản phẩm");
			System.out.println("\t3. Sửa số lượng");
			System.out.println("\t4. Sửa giá bán");
			System.out.println("\t0. Quay lại");
			System.out.print("Lựa chọn của bạn: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
				case 1:
					editCategory();
					break;
				case 2:
					editName(sc);
					break;
				case 3:
					editQuantity(sc);
					break;
				case 4:
					editPrice(sc);
					break;
				case 0:
					return;
				default:
					System.out.println("Lựa chọn không hợp lệ!");
			}
		} while (true);
	}

	private void editCategory() {
		Scanner sc = new Scanner(System.in);
		System.out.print("\tNhập mã chủng loại mới: ");
		String categoryCode = sc.nextLine();

		int index = CategoryManagement.findCategoryByCode(categoryCode);
		if (index == -1) {
			System.out.println("\t>> Chủng loại không tồn tại!");
			return;
		}

		this.categoryId = CategoryManagement.getCategory().get(index).getId();
		System.out.println("\t>> Cập nhật chủng loại thành công!");
	}

	private void editName(Scanner sc) {
		System.out.print("\tNhập tên mới: ");
		String name = sc.nextLine();
		if (name.isEmpty()) {
			System.out.println("\t>> Tên không được để trống!");
			return;
		}
		this.name = name;
		System.out.println("\t>> Cập nhật tên thành công!");
	}

	private void editQuantity(Scanner sc) {
		System.out.print("\tNhập số lượng mới: ");
		int quantity = Integer.parseInt(sc.nextLine());
		if (quantity < 0) {
			System.out.println("\t>> Số lượng phải >= 0");
			return;
		}
		this.quantity = quantity;
		System.out.println("\t>> Cập nhật số lượng thành công!");
	}

	private void editPrice(Scanner sc) {
		System.out.print("\tNhập giá mới: ");
		double price = Double.parseDouble(sc.nextLine());
		if (price <= 0) {
			System.out.println("\t>> Giá phải > 0");
			return;
		}
		this.price = price;
		System.out.println("\t>> Cập nhật giá thành công!");
	}

	// Getters/Setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
}
