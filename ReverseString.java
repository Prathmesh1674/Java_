import java.lang.*;
import java.util.Scanner;

public class ReverseString {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter String:");
    String s = sc.nextLine();

    System.out.println(reverse(s));

  }

  public static String reverse(String s) {
    if (s == null)
      throw new IllegalArgumentException("String should not be null");

    StringBuilder sb = new StringBuilder();
    char[] chars = s.toCharArray();

    for (int i = chars.length - 1; i >= 0; i--) {
      sb.append(chars[i]);
    }
    return sb.toString();
  }
}
