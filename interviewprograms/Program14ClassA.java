package interviewprograms;

public class Program14ClassA {
	//Access Static method into static method --->classname.methodname
static void method1() {
	Program14ClassB.method2();
}
public static void main(String[] args) {
	Program14ClassA.method1();
}
}
