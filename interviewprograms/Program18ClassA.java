package interviewprograms;

public class Program18ClassA {
	//Access Static variable into static method--->classname.variablename
static void method1() {
	System.out.println(Program18ClassB.a);
}
public static void main(String[] args) {
	method1();
}
}
