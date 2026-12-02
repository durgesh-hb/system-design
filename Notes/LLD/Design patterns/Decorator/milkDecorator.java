package design_patterns_5;

public class milkDecorator implements coffee {

	coffee coffee;
	
	milkDecorator(coffee coffee){
		this.coffee=coffee;
	}
	
//	milkDecorator(coffee coffee){
//		super(coffee);
//	}

	@Override
	public int cost() {
		return coffee.cost() + 20;
	}
	
	@Override
	public String description() {
		return coffee.description() + " Milk";
	}
}
