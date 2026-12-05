package design_patterns_6;

public class student {
	
	String name;
	int regno;
	int sem;
	String email;
	int age;

	student(String name, int regno, int sem, String email, int age){
		this.name = name;
		this.regno = regno;
		this.sem = sem;
		this.email = email;
		this.age = age;
	}
	
	// Builder stores the values while we configure the object
	static class builder{
		
		String name;
		int regno;
		int sem;
		String email;
		int age;
		
		public builder setname(String name) {
			this.name = name;
			return this;
		}
		
		public builder setregno(int regno) {
			this.regno = regno;
			return this;
		}
		
		public builder setsem(int sem) {
			this.sem = sem;
			return this;
		}
		
		public builder setemail(String email) {
			this.email = email;
			return this;
		}
		
		public builder setage(int age) {
			this.age = age;
			return this;
		}
		
		// build() creates the actual student object pass to the student constructor
		public student build() {

		    return new student(name, regno, sem, email, age);

		}
		
	}
	
}
