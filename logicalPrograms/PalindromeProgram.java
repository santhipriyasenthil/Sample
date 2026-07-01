package logicalPrograms;

public class PalindromeProgram {
    public static void main(String[] args) {        
    int num = 121;        
    int original = num, reverse = 0;        
    while (num > 0) {            
    	int rem = num % 10;            
    	reverse = reverse * 10 + rem;            
    	num = num / 10;        
    	}        
    if (original == reverse)           
    	System.out.println("Palindrome");        
    else           
    	System.out.println("Not Palindrome");    
    } }







//Assigning 121 value to num variable
//int original=num; Storing the original value of num Eg.now Value of num is 121 which is the original value. 
//Reason for creating this: We'll change num variable. since the num value is stored in original, we can get the original value
//int rem=num%10;    //rem=121%10---> remainder=1
//reverse=reverse*10+rem;    //reverse=0*10+1=1

//num=121/10--->num=12
//After 1st iteration --->num=12; reverse=1

//2nd iteration:
//num>0--->12>0
//num=12%10--->rem=2
//Reverse=1*10+2--->10+2-->12
//num=num/10---->12/10=1
//After 2nd iteration---->num=1;reverse=12

//3rd iteration
//num>0--->1>0
//num=num%10--->num=1%10
