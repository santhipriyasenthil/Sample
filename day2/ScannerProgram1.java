package day2;

import java.util.Scanner;

public class ScannerProgram1 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
	 System.out.println("Enter the Employee ID");
      int id=s.nextInt();
      System.out.println(id);
      
      System.out.println("Enter the name");
      String name=s.next();
      System.out.println(name);
      
      System.out.println("Enter the email");
      String email=s.next();
      System.out.println(email);
      
      System.out.println("Enter the Phone number");
      long phone=s.nextLong();
      System.out.println("phone");
      
      System.out.println("Enter Salary");
      int Salary=s.nextInt();
      System.out.println(Salary);
      
      System.out.println("Enter Gender");
      String Gender=s.next();
      System.out.println(Gender);
      
      System.out.println("Enter City");
      String City=s.next();
      System.out.println(City);
		
	}

}
