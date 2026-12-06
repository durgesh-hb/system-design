package design_patterns_7;

public class manager implements leaveApprover{

	private leaveApprover next;
	
	@Override
	public void handelrequest(int days) {
		if(days <= 6) {
			System.out.println("Leave approved by manager");
		}else {
			next.handelrequest(days);
		}
		
	}

	@Override
	public void setnext(leaveApprover next) {
		this.next = next;
		
	}

}
