public class factorial {
  public static void main(String[] args) {
    System.out.println(fact(0));
  }

  public static long fact(int i) {
    if (i < 0) {
      throw new IllegalArgumentException("No should be positive");

    }
    long result = 1;
    for (int a = 2; a <= i; a++) {
      result *= a;
    }
    return result;
  }

}
