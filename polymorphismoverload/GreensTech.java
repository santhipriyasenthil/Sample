package polymorphismoverload;

public class GreensTech {
	public void greensomr() {
		System.out.println("Greens Details");
	}
	public void greensomr(String CompanyName,String CompanyAddress) {
		System.out.println("Company Name:"+CompanyName);
		System.out.println("Company Address:"+CompanyAddress);
	}
	public void greensomr(int CompanyID) {
		System.out.println("Company ID:"+CompanyID);
	}
	public void greensomr(long Companyphone) {
		System.out.println("Company Contact Number:"+Companyphone);		
	}	
	public static void main(String[] args) {
		GreensTech g=new GreensTech();
		g.greensomr();
		g.greensomr("Greens Technology","Chennai");
		g.greensomr(253293);
		g.greensomr(9940423094l);
		//g.greensomr("Chennai");
	}

}
