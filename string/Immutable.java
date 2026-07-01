package string;

public class Immutable {
	public static void main(String[] args) {
		String s1="Welcome";
		String s2="Welcome";
		String s3="Home";
		String concat=s2.concat(s3);
		
		int Code1 = System.identityHashCode(s1);
		System.out.println(Code1);
		int Code2 = System.identityHashCode(s2);
		System.out.println(Code2);
		int Code3 = System.identityHashCode(s3);
		System.out.println(Code3);
		int Code4 = System.identityHashCode(concat);
		System.out.println(Code4);
		System.out.println(concat);

	}

}
