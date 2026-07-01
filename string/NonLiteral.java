package string;

public class NonLiteral {
	public static void main(String[] args) {
		String s1=new String ("Welcome");
		String s2=new String ("Welcome");
		String s3=new String ("Home");
		
		int Code1 = System.identityHashCode(s1);
		System.out.println(Code1);
		int Code2 = System.identityHashCode(s2);
		System.out.println(Code2);
		int Code3 = System.identityHashCode(s3);
		System.out.println(Code3);
	}

}
