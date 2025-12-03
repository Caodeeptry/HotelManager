package Be.enity;

public class Customer {
	private String id;
	private String name;
	private String phone;
	private String cccd;
	

	public Customer(String id) {
		this.id = id;
	}

	public Customer(String id, String name, String phone, String cccd) {
		super();
		this.id = id;
		this.name = name;
		this.phone = phone;
		this.cccd = cccd;
	}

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

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getCccd() {
		return cccd;
	}

	public void setCccd(String cccd) {
		this.cccd = cccd;
	}

	public Customer FindbyId(String id) {
		if (this.equals(id)) {
			return this;
		}
		return null;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", phone=" + phone + ", cccd=" + cccd + "]";
	}

}
