package logicalPrograms;

public class Armstrong {

	 public static void main(String[] args) {   
		 int num = 153;      
		 int original = num;      
		 int sum = 0;    
		 while (num > 0) {    
			 int rem = num % 10;       
			 sum = sum + (rem * rem * rem);        
			 num = num / 10;        }    
		 if (original == sum)         
		 System.out.println("Armstrong Number");      
		 else         
			 System.out.println("Not Armstrong Number");    } }
