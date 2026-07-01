package day2;

import java.util.Scanner;

public class ScannerProgram2 {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Student ID");
		int StudID=s.nextInt();
		System.out.println(StudID);
		
		System.out.println("Enter Student Name");
		String Name=s.next();
		System.out.println(Name);
		
		System.out.println("Mark 1");
		int Mark1=s.nextInt();
		System.out.println(Mark1);
		
		System.out.println("Mark 2");
		int Mark2=s.nextInt();
		System.out.println(Mark2);
		
		System.out.println("Mark 3");
		int Mark3=s.nextInt();
		System.out.println(Mark3);
		
		System.out.println("Mark 4");
		int Mark4=s.nextInt();
		System.out.println(Mark4);
		
		System.out.println("Mark 5");
		int Mark5=s.nextInt();
		System.out.println(Mark5);
		
		System.out.println("Total");
		int Total=Mark1+Mark2+Mark3+Mark4+Mark5;
		System.out.println(Total);
		
		System.out.println("Average");
		int Average=Total/5;
		System.out.println(Average);
	}

}
