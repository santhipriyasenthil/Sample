package interviewprograms;

public class Program9sameclass {
	//Access Static method into Non Static Method --->Direct Access
	static void method1() {
		System.out.println("Method1-Static Method");
	}
	public void method2() {
		method1();
	}
	public static void main(String[] args) {
		method1();
	}

}
