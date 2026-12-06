package demos;

public class ReverseString {

	public static void main(String[] args) {

		String s = "ABCD";
		
		System.out.println("Given String :"+s);
		String reverseString = reverseString(s);

		System.out.println();
		System.out.println("Reverse String is :" + reverseString);

	}

	public static String reverseString(String s) {

		if (s.length() == 1) {
			return s;
		}

		String last = s.substring(s.length() - 1);
		String remain = s.substring(0, s.length() - 1);

		return last + reverseString(remain);
	}

}
