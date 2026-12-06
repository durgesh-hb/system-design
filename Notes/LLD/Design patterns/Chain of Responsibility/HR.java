package design_patterns_7;

public class HR implements leaveApprover{

	
	@Override
	public void handelrequest(int days) {
		if(days <= 15) {
			System.out.println("leave approved by HR");	
		}else {
			System.out.println("Lets first discuss before approving leave");
		}
	}

	@Override
	public void setnext(leaveApprover next) {
		
	}
}
