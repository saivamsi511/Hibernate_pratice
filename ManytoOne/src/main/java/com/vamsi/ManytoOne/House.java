package com.vamsi.ManytoOne;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class House {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	@Column
	String owner_name;
	@Column
	String house_number;
	
	@ManyToOne
	@JoinColumn(name = "villageid")
	Village village;

	public House(int id, String owner_name, String house_number) {
		super();
		this.id = id;
		this.owner_name = owner_name;
		this.house_number = house_number;
	}

	public House(String owner_name, String house_number, Village village_id) {
		super();
		this.owner_name = owner_name;
		this.house_number = house_number;
		this.village = village_id;
	}

	public House(String owner_name, String house_number) {
		super();
		this.owner_name = owner_name;
		this.house_number = house_number;
	}

	public House() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getOwner_name() {
		return owner_name;
	}

	public void setOwner_name(String owner_name) {
		this.owner_name = owner_name;
	}

	public String getHouse_number() {
		return house_number;
	}

	public void setHouse_number(String house_number) {
		this.house_number = house_number;
	}

	public Village getVillage() {
		return village;
	}

	public void setVillage(Village village_id) {
		this.village = village_id;
	}

	@Override
	public String toString() {
		return "House [id=" + id + ", owner_name=" + owner_name + ", house_number=" + house_number + ", village_id="
				+ village + "]";
	}
	
	
}
