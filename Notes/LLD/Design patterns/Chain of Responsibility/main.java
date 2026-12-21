package design_patterns_9;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ticketlevel L1 = new level_1();
		ticketlevel L2 = new level_2();
		ticketlevel L3 = new level_3();
		
		L1.passtonext(L2);
		L2.passtonext(L3);
		
		L1.handelrequest("tgh");
	}

}
