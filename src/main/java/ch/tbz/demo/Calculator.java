package ch.tbz.demo;

/** Einfacher Rechner als Beispielcode für die Pipeline. */
public class Calculator {

  /** Addiert zwei Zahlen. */
  public int add(int first, int second) {
    return first + second;
  }

  /** Teilt zwei ganze Zahlen. */
  public int divide(int dividend, int divisor) {
    if (divisor == 0) {
      throw new IllegalArgumentException("Division durch null");
    }
    return dividend / divisor;
  }
}
