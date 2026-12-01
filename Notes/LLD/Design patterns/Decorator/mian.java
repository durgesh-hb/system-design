package design_patterns_5;

public class mian {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		coffee coffee = new basicCoffee();
		
		System.out.println(coffee.cost());
		
		coffee = new milkDecorator(coffee);
		
		System.out.println(coffee.cost());
		System.out.println(coffee.description());
		
		coffee = new chocolateDecorator(coffee);
		
		System.out.println(coffee.cost());
		System.out.println(coffee.description());
	}

}
