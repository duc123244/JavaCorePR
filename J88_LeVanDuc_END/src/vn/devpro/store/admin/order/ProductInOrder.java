package vn.devpro.store.admin.order;

import vn.devpro.store.admin.product.Product;
import vn.devpro.store.admin.product.ProductManagement;

public class ProductInOrder {
	private int productId;
	private int quantity;

	public ProductInOrder(int productId, int quantity) {
		super();
		this.productId = productId;
		this.quantity = quantity;
	}

	public ProductInOrder() {
		super();
	}

	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double totalPrice() {
		Product product = ProductManagement.getProductById(productId);
		return product.getPrice() * quantity;
	}

	public void display() {
		Product product = ProductManagement.getProductById(productId);
		System.out.printf("%-25s %,8d %,15.2f %,15.2f%n", 
			product.getName(), quantity, product.getPrice(), totalPrice());
	}
}
