package polymorphismoverride;

public class BankInfo {
	public void saving(float savings) {
		System.out.println("Saving interest:"+savings+"%");
	}
	public void fixed(float fixed) {
		System.out.println("Fixed Interest:"+fixed+"%");
	}
public void deposit(float deposit) {
	System.out.println("Deposit Interest:"+deposit+"%");
}
public static void main(String[] args) {
	BankInfo b=new BankInfo();
	b.saving(7f);
	b.fixed(5.0f);
	b.deposit(3f);
	
}
}
