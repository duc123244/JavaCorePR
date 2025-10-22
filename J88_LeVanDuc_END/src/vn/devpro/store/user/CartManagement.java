package vn.devpro.store.user;

import java.util.Scanner;

public class CartManagement {
	    public static int autoId = 1;

	    public static void execute() {
	        Scanner sc = new Scanner(System.in);
	        Cart cart = new Cart();
	        do {
	            System.out.println("\n\t\tQUAN LY GIO HANG");
	            System.out.println("1. Xem gio hang");
	            System.out.println("2. Them san pham");
	            System.out.println("3. Sua thong tin san pham");
	            System.out.println("4. Xoa san pham");
	            System.out.println("5. Thanh toan");
	            System.out.println("0. Quay lai");
	            System.out.print("Lua chon cua ban?: ");
	            int choice = Integer.parseInt(sc.nextLine());
	            switch (choice) {
	                case 1:
	                    cart.display();
	                    break;
	                case 2:
	                    cart.addProduct();
	                    break;
	                case 3:
	                    cart.editProduct();
	                    break;
	                case 4:
	                    cart.deleteProduct();
	                    break;
	                case 5:
	                    cart.checkout();
	                    break;
	                case 0:
	                    return;
	                default:
	                    System.out.println("Lua chon khong hop le.");
	            }
	        } while (true);
	    }
	}

