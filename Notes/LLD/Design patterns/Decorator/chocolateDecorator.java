package design_patterns_5;

public class chocolateDecorator implements coffee{
	
	coffee coffee;
	
	chocolateDecorator(coffee coffee){
		this.coffee=coffee;
	}
	
//	chocolateDecorator(coffee coffee){
//		super(coffee);
//	}
	
	@Override
	public int cost() {
		return coffee.cost() + 30;
	}
	
	@Override
	public String description() {
		return coffee.description() + " Chocolate";
	}

}
