package constructor;

public class A {
	public A() {              //1
		this("Java");
		System.out.println("Default Constructor");
	}

	public A(String name) {       //2
this(12);
System.out.println(name);
}

	public A(int i) {              //3
this(75.26f);
System.out.println(i);
}

	public A(float f) {            //4
System.out.println(f);
	}
	public static void main(String[] args) {
		A a=new A();
		
	}
	

}
//calling - 1234 - execution - 75.26,12,JAVA, Default
