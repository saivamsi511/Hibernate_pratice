package com.vamsi.Employe_Management_System_usingHibernate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	@Column
	String name;
	@Column
	int age;
	@Column
	String address;
	@Column
	int marks;
	
	public Employee() {
		super();
	}

	public Employee(String name, int age, String address, int marks) {
		super();
		this.name = name;
		this.age = age;
		this.address = address;
		this.marks = marks;
	}

	public Employee(int id, String name, int age, String address, int marks) {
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
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", address=" + address + ", marks=" + marks
				+ "]";
	}
	
	
}
