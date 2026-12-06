package design_patterns_7;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		leaveApprover TL = new TL();
		leaveApprover manager = new manager();
		leaveApprover HR = new HR();
		
		TL.setnext(manager);
		manager.setnext(HR);
		
		TL.handelrequest(23);
		
	}
}