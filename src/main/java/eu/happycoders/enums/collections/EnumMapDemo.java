package eu.happycoders.enums.collections;

import static eu.happycoders.enums.OrderStatus.DELIVERED;
import static eu.happycoders.enums.OrderStatus.NEW;
import static eu.happycoders.enums.OrderStatus.PAID;
import static eu.happycoders.enums.OrderStatus.SHIPPED;

import eu.happycoders.enums.OrderStatus;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EnumMapDemo {
  void main() {
    List<OrderStatus> orders = List.of(PAID, NEW, SHIPPED, PAID, DELIVERED, PAID, NEW);

    Map<OrderStatus, Integer> counts = new EnumMap<>(OrderStatus.class);
    for (OrderStatus status : orders) {
      counts.merge(status, 1, Integer::sum);
    }

    System.out.println(counts);
    System.out.println(counts.get(PAID));
    System.out.println(counts.get(OrderStatus.CANCELLED));
    System.out.println();

    Map<OrderStatus, Long> grouped =
        orders.stream()
            .collect(
                Collectors.groupingBy(
                    status -> status,
                    () -> new EnumMap<>(OrderStatus.class),
                    Collectors.counting()));
    System.out.println(grouped);
    System.out.println();

    Map<OrderStatus, String> notes = new EnumMap<>(OrderStatus.class);
    notes.put(SHIPPED, null);
    System.out.println(notes + " " + notes.containsKey(SHIPPED));
    try {
      notes.put(null, "no status");
    } catch (NullPointerException e) {
      System.out.println(e.getClass().getSimpleName());
    }
  }
}
