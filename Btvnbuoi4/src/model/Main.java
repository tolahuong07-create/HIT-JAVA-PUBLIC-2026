package model;

public class Main {
	public static void main(String[] args) {
		
		Toy toy = new Toy("H03", "Pop Mart crybaby", -500000, 20);
		toy.setId("H03");
		toy.setName("Pop Mart Crybaby");
		toy.setPrice(-500000);
		toy.setQuantity(20);
		
		toy.printInfo();
        System.out.println("Giảm giá: " + toy.calculateDiscount());
        
	}
}
