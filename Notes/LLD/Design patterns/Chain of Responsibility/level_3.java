package design_patterns_9;

public class level_3 implements ticketlevel{

	ticketlevel next;
	
	@Override
	public void handelrequest(String type) {
		if("critical".equals(type)) {
			System.out.println("Ticket assigned to level 3");
		}else {
			System.out.println("Sorry there is no more then this!!");
		}
	}
	
	@Override
	public void passtonext(ticketlevel next) {
	}
}
