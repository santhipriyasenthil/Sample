package interviewprograms;

public class Program13ClassA extends Program13ClassB{
	//Access Static method into static method --->extends
	static void method1() {
		System.out.println("Static method 1");
		method2();
	}
public static void main(String[] args) {
	method1();
}
}
