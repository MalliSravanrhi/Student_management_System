package collection_framework;

public class Bike {
	private String brand;
	private String color;
	private double price;
	private String engineType;
	private String model;
	
	public Bike(String brand, String color, double price, String engineType, String model) {
		
		this.brand = brand;
		this.color = color;
		this.price = price;
		this.engineType = engineType;
		this.model = model;
	}

	@Override
	public String toString() {
		return "Bike [brand=" + brand + ", color=" + color + ", price=" + price + ", engineType=" + engineType
				+ ", model=" + model + "]\n";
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

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getEngineType() {
		return engineType;
	}

	public void setEngineType(String engineType) {
		this.engineType = engineType;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	
	    	
		
	}
	
	
	


