package eu.happycoders.enums.internals;

import eu.happycoders.enums.OrderStatus;
import java.lang.reflect.Constructor;

public class Internals {
  void main() throws ReflectiveOperationException {
    OrderStatus[] first = OrderStatus.values();
    OrderStatus[] second = OrderStatus.values();
    System.out.println(first == second);
    System.out.println(first[0] == second[0]);
    System.out.println();

    Constructor<OrderStatus> constructor =
        OrderStatus.class.getDeclaredConstructor(String.class, int.class);
    constructor.setAccessible(true);
    try {
      constructor.newInstance("RETURNED", 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e);
    }
  }
}
