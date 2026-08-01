package app;

import model.Toy;
import model.ElectronicToy;
import model.PlushToy;

public class Main {
	public static void main(String[] args) {
	//Khởi tạo một mảng (Arr) kiểu Toy chứa 3 phần tử
		Toy[] toys = new Toy[3];
		
		toys[0] = new Toy("H03","Pop Mart crybaby", 500, 20);
		toys[1] = new ElectronicToy ("H11","Robot thông minh", 2000, 10, 12);
		toys[2] = new PlushToy("P01", "Gấu bông Hellokitty", 300, 30, "Bông gòn");
		
		for (int i = 0; i < toys.length; i++) {
		    toys[i].printInfo();
		    System.out.println("-------------------------");
		}
	}
}
