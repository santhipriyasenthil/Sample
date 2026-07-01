package interviewprograms;

public class Program11ClassA extends Program11ClassB{
	//Access Static method into Non Static Method--->extends
public void method1() {
	method2();
}
public static void main(String[] args) {
	Program11ClassA p=new Program11ClassA();
	p.method1();
}

}
