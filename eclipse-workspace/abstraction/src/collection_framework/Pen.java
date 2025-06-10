package collection_framework;

public class Pen 
{
	private String brand;
	private String color;
	private int cost;
	private String type;
	
	public Pen(String brand, String color, int cost, String type) {
		super();
		this.brand = brand;
		this.color = color;
		this.cost = cost;
		this.type = type;
	}

	@Override
	public String toString() {
		return "Pen [brand=" + brand + ", color=" + color + ", cost=" + cost + ", type=" + type + "]";
	}
	
	@Override
	public int hashCode()
	{
		return brand.hashCode()+cost+color.hashCode()+type.hashCode()*10;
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

	public int getCost() {
		return cost;
	}

	public void setCost(int cost) {
		this.cost = cost;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

}
