package interviewprograms;

public class Program6 {
	//Access Non Static Method into Non Static Methods---->Object
public void method1() {
	Program6Class2 m=new Program6Class2();
    m.method2();
}
public static void main(String[] args) {
	Program6 p=new Program6();
	p.method1();
}
}
