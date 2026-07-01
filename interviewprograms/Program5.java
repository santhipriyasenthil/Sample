package interviewprograms;

public class Program5 extends Program5Class2 {
	//Access Non Static Method into Non Static Method --->Extends
public void method1() {
	method2();
}
public static void main(String[] args) {
	Program5 p=new Program5();
	p.method1();
}
}
