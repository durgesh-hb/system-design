package design_patterns_7;

public class TL implements leaveApprover{
	
	private leaveApprover next;
	
	@Override
	public void handelrequest(int days) {
		if(days <= 2) {
			System.out.println("Leave approved by TL");
		}else {
			next.handelrequest(days);
		}
	}
	
	@Override
	public void setnext(leaveApprover next) {
		this.next = next;
	}

}
