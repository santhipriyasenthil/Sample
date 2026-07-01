package polymorphismoverride;

public class AxisBank extends BankInfo{
	@Override
	public void deposit(float deposit) {
		super.deposit(deposit);
	}
public static void main(String[] args) {
AxisBank a=new AxisBank();
	a.deposit(5f);
}
}


