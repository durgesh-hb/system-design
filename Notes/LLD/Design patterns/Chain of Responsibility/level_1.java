package design_patterns_9;

public class level_1 implements ticketlevel{

	ticketlevel next;

	@Override
	public void handelrequest(String type) {
		if("basic".equals(type)) {
			System.out.println("Ticket assigned to Level 1");
		}else {
			next.handelrequest(type);
		}
	}
	
	@Override
	public void passtonext(ticketlevel next) {
		this.next = next;
	}

}
