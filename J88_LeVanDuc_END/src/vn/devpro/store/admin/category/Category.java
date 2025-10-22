package vn.devpro.store.admin.category;

public class Category {
	private int id;
    private String code;
    private String name;

    
    
    public Category() {
		super();
	}

	public Category(int id, String code, String name) {
        this.id = id;
        this.code = code;
        this.name = name;
    }
    public int getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void display() {
        System.out.printf("%-5d %-10s %-20s\n", this.id, this.code, this.name);
    }
}
