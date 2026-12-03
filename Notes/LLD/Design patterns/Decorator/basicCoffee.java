package design_patterns_5;

public class basicCoffee implements coffee{

	@Override
	public int cost() {
		return 50;
	}
	
	@Override
	public String description() {
		return "Normal";
	}

}
