package model;

public class PlushToy extends Toy{
	private String material;

	public PlushToy(String id, String name, double price, int quantity, String materiial) {
		super(id, name, price, quantity);
		this.material = materiial;
	}

	public String getMateriial() {
		return material;
	}

	public void setMateriial(String materiial) {
		this.material = materiial;
	}
	@Override
	public double calculateDiscount() {
		return getPrice()*0.1;
	}
	@Override
	public void printInfo() {
		super.printInfo();
		System.out.println("Chất liệu: " + material);
		System.out.println("Số tiền được giảm: " + calculateDiscount());
	}
	

}
