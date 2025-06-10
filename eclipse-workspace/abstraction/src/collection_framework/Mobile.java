package collection_framework;

public class Mobile {
	private String brand;
	private String color;
	private double cost;
	private String mobileType;
	public Mobile(String brand, String color, double cost, String mobileType) {
		
		this.brand = brand;
		this.color = color;
		this.cost = cost;
		this.mobileType = mobileType;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}
	public String getMobileType() {
		return mobileType;
	}
	public void setMobileType(String mobileType) {
		this.mobileType = mobileType;
	}
	
	

}
