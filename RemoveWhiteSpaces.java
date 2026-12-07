public class RemoveWhiteSpaces {
  public static void main(String[] args) {
    System.out.println(remove("ABC Abc abc "));
  }

  public static String remove(String a) {
    StringBuilder sb = new StringBuilder();
    char[] ch = a.toCharArray();

    for (int i = 0; i < a.length(); i++) {
      if (!Character.isWhitespace(ch[i])) {
        sb.append(ch[i]);
      }
    }
    return sb.toString();
  }
}
