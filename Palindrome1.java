public class Palindrome1 {
  public static void main(String[] args) {
    System.out.println(isPalindrome("ABB"));
  }

  public static boolean isPalindrome(String a) {
    boolean result = true;
    int len = a.length();
    for (int i = 0; i < len / 2; i++) {
      if (a.charAt(i) != a.charAt(len - i - 1)) {
        result = false;
        break;
      }
    }
    return result;
  }
}
