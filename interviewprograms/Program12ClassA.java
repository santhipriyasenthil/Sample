package interviewprograms;

public class Program12ClassA {
	//Access static method into Non static method--->classname.methodname
public void method1() {
	Program12ClassB.method2();
	
}
public static void main(String[] args) {
	Program12ClassA p=new Program12ClassA();
	p.method1();
}
}	


