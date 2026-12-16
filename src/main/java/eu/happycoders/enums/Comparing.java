package eu.happycoders.enums;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Comparing {
  void main() {
    OrderStatus status = OrderStatus.PAID;
    System.out.println("==:       " + (status == OrderStatus.PAID));
    System.out.println("equals(): " + status.equals(OrderStatus.PAID));
    System.out.println();

    OrderStatus unknown = null;
    System.out.println("==:       " + (unknown == OrderStatus.PAID));
    try {
      System.out.println("equals(): " + unknown.equals(OrderStatus.PAID));
    } catch (NullPointerException e) {
      System.out.println("equals(): " + e.getClass().getSimpleName());
    }
    System.out.println();

    System.out.println(OrderStatus.NEW.compareTo(OrderStatus.SHIPPED));
    System.out.println(OrderStatus.SHIPPED.compareTo(OrderStatus.NEW));
    System.out.println(OrderStatus.PAID.compareTo(OrderStatus.PAID));
    System.out.println();

    List<OrderStatus> statuses =
        new ArrayList<>(
            List.of(OrderStatus.SHIPPED, OrderStatus.NEW, OrderStatus.CANCELLED, OrderStatus.PAID));
    Collections.sort(statuses);
    System.out.println(statuses);
    System.out.println(OrderStatus.SHIPPED.compareTo(OrderStatus.PAID) > 0);
  }
}
