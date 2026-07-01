package interviewprograms;

public class Program16ClassA {
	//Access Static variable into non Static method--->classname.variablename
public void method1() {
System.out.println(Program16ClassB.a);
}
public static void main(String[] args) {	
	Program16ClassA a=new Program16ClassA();
	a.method1();
}
}
