package vn.devpro.store.admin.customer;

import java.util.Scanner;

public class Customer {
    private int id;
    private String code;
    private String name;
    private String mobile;

    

    public Customer() {
		super();
	}

	public Customer(int id, String code, String name, String mobile) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.mobile = mobile;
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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public void display() {
        System.out.printf("%3d %-10s %-30s %-15s%n", id, code, name, mobile);
    }

    public void edit() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nChon thong tin can sua:");
            System.out.println("1. Sua ten khach hang");
            System.out.println("2. Sua so dien thoai");
            System.out.println("0. Quay lai");
            System.out.print("Lua chon cua ban: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhap ten moi: ");
                    String newName = sc.nextLine();
                    if (newName.trim().isEmpty()) {
                        System.out.println("Ten khong duoc de trong!");
                        break;
                    }
                    this.name = newName;
                    System.out.println("Sua ten thanh cong!");
                    break;
                case 2:
                    System.out.print("Nhap SDT moi: ");
                    String newMobile = sc.nextLine();
                    this.mobile = newMobile;
                    System.out.println("Sua SDT thanh cong!");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
