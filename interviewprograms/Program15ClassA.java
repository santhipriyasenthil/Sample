package interviewprograms;

public class Program15ClassA extends Program15ClassB{
	//Access Static variable into non Static Method --->Extends
	public void method1() {
		method2();		
	}
public static void main(String[] args) {
	Program15ClassA a=new Program15ClassA();
	a.method1();
	
}
}
