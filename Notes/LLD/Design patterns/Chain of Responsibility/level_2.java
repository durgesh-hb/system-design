package design_patterns_9;

public class level_2 implements ticketlevel{
	
	ticketlevel next;
	
	@Override
	public void handelrequest(String type) {
		if("technical".equals(type)) {
			System.out.println("Ticket assigned to level 2");
		}else {
			next.handelrequest(type);
		}
	}
	
	@Override
	public void passtonext(ticketlevel next) {
		this.next = next;
	}

}
