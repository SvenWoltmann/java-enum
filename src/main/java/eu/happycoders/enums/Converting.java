package eu.happycoders.enums;

import java.util.Optional;

public class Converting {
  static Optional<OrderStatus> find(String name) {
    for (OrderStatus status : OrderStatus.values()) {
      if (status.name().equals(name)) {
        return Optional.of(status);
      }
    }
    return Optional.empty();
  }

  static void tryValueOf(String name) {
    try {
      System.out.println(OrderStatus.valueOf(name));
    } catch (RuntimeException e) {
      System.out.println(e);
    }
  }

  void main() {
    OrderStatus status = OrderStatus.SHIPPED;
    System.out.println("name():     " + status.name());
    System.out.println("toString(): " + status.toString());
    System.out.println("ordinal():  " + status.ordinal());
    System.out.println();

    OrderStatus parsed = OrderStatus.valueOf("SHIPPED");
    System.out.println(parsed == OrderStatus.SHIPPED);
    System.out.println();

    tryValueOf("RETURNED");
    tryValueOf("shipped");
    tryValueOf(null);
    System.out.println();

    System.out.println(OrderStatus.valueOf("shipped".toUpperCase()));
    System.out.println(find("SHIPPED"));
    System.out.println(find("RETURNED"));
    System.out.println();

    int ordinal = OrderStatus.SHIPPED.ordinal();
    System.out.println(ordinal);
    System.out.println(OrderStatus.values()[ordinal]);
    try {
      System.out.println(OrderStatus.values()[5]);
    } catch (RuntimeException e) {
      System.out.println(e);
    }
  }
}
