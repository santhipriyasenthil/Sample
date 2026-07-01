package constructor;

public class ClassB {
	public ClassB() {  
		this (16);//2
		System.out.println("Super class");
	}
	public ClassB(int id) {          //3
		System.out.println(id);
	}

}
