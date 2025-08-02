package jdbcexample;

//POJO class - plan old java object
public class student {
	int id;
	String name;
	int age;
	String address;
	int marks;
	
	public student() {
	}

	public student(String name, int age, String address, int marks) {
		super();
		this.name = name;
		this.age = age;
		this.address = address;
		this.marks = marks;
	}

	public student(int id, String name, int age, String address, int marks) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.address = address;
		this.marks = marks;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "student [id=" + id + ", name=" + name + ", age=" + age + ", address=" + address + ", marks=" + marks
				+ "]";
	}
	
	
}
