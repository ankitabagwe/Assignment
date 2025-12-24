package model;

public class user {

	private String id;
    private String name;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "user [id=" + id + ", name=" + name + "]";
	}
	public user(String id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public user() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
