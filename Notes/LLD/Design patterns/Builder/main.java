package design_patterns_6;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		student s = new student.builder()
//			    .setname("Durgesh")
//			    .setregno(101)
//			    .setsem(6)
//			    .setemail("durgesh@gmail.com")
//			    .setage(22)
//			    .build();
		
//		System.out.println(s.name);
//        System.out.println(s.regno);
//        System.out.println(s.sem);
//        System.out.println(s.email);
//        System.out.println(s.age);
        
        student s = new student.builder()
                .setname("Durgesh")
                .setregno(101)
                .setsem(6)
                .build();
        
        System.out.println(s.name);
        System.out.println(s.regno);
        System.out.println(s.sem);
        System.out.println(s.email);
        System.out.println(s.age);
		
	}

}
