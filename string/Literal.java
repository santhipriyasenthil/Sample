package string;

public class Literal {
	public static void main(String[] args) {
		String s1="Welcome";
		String s2="Welcome";
		String s3="Home";
		int code1 = System.identityHashCode(s1);
		System.out.println(code1);
		int Code2 = System.identityHashCode(s2);
		System.out.println(Code2);
		int Code3 = System.identityHashCode(s3);
		System.out.println(Code3);
	}

}
