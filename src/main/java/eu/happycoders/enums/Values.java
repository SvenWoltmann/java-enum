package eu.happycoders.enums;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class Values {
  void main() {
    for (OrderStatus status : OrderStatus.values()) {
      System.out.println(status);
    }
    System.out.println();

    System.out.println("count: " + OrderStatus.values().length);

    List<String> names =
        Arrays.stream(OrderStatus.values())
            .map(OrderStatus::name)
            .map(String::toLowerCase)
            .toList();
    System.out.println("names: " + names);

    List<OrderStatus> list = List.of(OrderStatus.values());
    System.out.println("list:  " + list);

    Set<OrderStatus> set = EnumSet.allOf(OrderStatus.class);
    System.out.println("set:   " + set);

    OrderStatus[] first = OrderStatus.values();
    OrderStatus[] second = OrderStatus.values();
    System.out.println("same array: " + (first == second));
    first[0] = null;
    System.out.println("second[0]:  " + second[0]);
  }
}
