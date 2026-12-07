public class primeNo {
  public static void main(String[] args) {
    int no = 20;
    System.out.println(isPrime(no));
  }

  public static boolean isPrime(int no) {
    if (no == 0 || no == 1)
      return false;

    if (no == 2)
      return true;

    for (int i = 2; i <= no / 2; i++) {
      if (no % i == 0)
        return false;
    }
    return true;
  }

}
