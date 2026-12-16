package eu.happycoders.enums;

public class Intro {
  void main() {
    OrderStatus status = OrderStatus.PAID;

    System.out.println(status);
    System.out.println(status == OrderStatus.PAID);
    System.out.println(status == OrderStatus.SHIPPED);

    for (OrderStatus s : OrderStatus.values()) {
      System.out.println(s.ordinal() + ": " + s);
    }
  }
}
