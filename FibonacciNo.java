public class FibonacciNo {
  public static void main(String[] args) {
    fib(10);
  }

  public static void fib(int no) {
    int n1 = 0;
    int n2 = 1;
    int n3 = 1;
    for (int i = 0; i <= no; i++) {
      System.out.print(n1 + ",");
      n1 = n2;
      n2 = n3;
      n3 = n1 + n2;
    }
  }
}