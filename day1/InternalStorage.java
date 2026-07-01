package day1;

public class InternalStorage {
	public void processorname() {
		System.out.println("Intel");
	}
	public void ramSize() {
		System.out.println("250GB");
	}
	public static void main(String[] args) {
		InternalStorage i=new InternalStorage();
		ExternalStorage e=new ExternalStorage();
		i.processorname();
		i.ramSize();
		e.size();
	}

	
}
