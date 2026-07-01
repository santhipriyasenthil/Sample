package interviewprograms;

public class Program10Sameclass {
	//Access Static method into static method ---->Direct method
	
static void method1() {
	System.out.println("Static Method1");
}
static void method2() {
	method1();
}
public static void main(String[] args) {
	method2();
}

}
