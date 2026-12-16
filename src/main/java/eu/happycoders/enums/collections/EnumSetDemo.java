package eu.happycoders.enums.collections;

import static eu.happycoders.enums.OrderStatus.CANCELLED;
import static eu.happycoders.enums.OrderStatus.DELIVERED;
import static eu.happycoders.enums.OrderStatus.NEW;
import static eu.happycoders.enums.OrderStatus.PAID;
import static eu.happycoders.enums.OrderStatus.SHIPPED;

import eu.happycoders.enums.OrderStatus;
import java.time.DayOfWeek;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class EnumSetDemo {
  private static final Set<OrderStatus> OPEN =
      Collections.unmodifiableSet(EnumSet.of(NEW, PAID, SHIPPED));

  void main() {
    Set<OrderStatus> open = EnumSet.of(NEW, PAID, SHIPPED);
    Set<OrderStatus> none = EnumSet.noneOf(OrderStatus.class);
    Set<OrderStatus> all = EnumSet.allOf(OrderStatus.class);
    Set<OrderStatus> paidToDelivered = EnumSet.range(PAID, DELIVERED);
    Set<OrderStatus> closed = EnumSet.complementOf(EnumSet.of(NEW, PAID, SHIPPED));
    Set<OrderStatus> copy = EnumSet.copyOf(List.of(SHIPPED, NEW, SHIPPED));

    System.out.println("of():           " + open);
    System.out.println("noneOf():       " + none);
    System.out.println("allOf():        " + all);
    System.out.println("range():        " + paidToDelivered);
    System.out.println("complementOf(): " + closed);
    System.out.println("copyOf():       " + copy);
    System.out.println();

    Set<DayOfWeek> workdays = EnumSet.range(DayOfWeek.MONDAY, DayOfWeek.FRIDAY);
    System.out.println(workdays);
    System.out.println();

    System.out.println(OPEN.contains(PAID));
    System.out.println(OPEN.contains(CANCELLED));
    try {
      OPEN.add(CANCELLED);
    } catch (UnsupportedOperationException e) {
      System.out.println(e.getClass().getSimpleName());
    }
    System.out.println();

    Set<OrderStatus> paidOrLater = EnumSet.range(PAID, CANCELLED);
    Set<OrderStatus> openAndPaid = EnumSet.copyOf(open);
    openAndPaid.retainAll(paidOrLater);
    System.out.println(openAndPaid);
    System.out.println(open.getClass().getSimpleName());
    try {
      EnumSet.copyOf(List.<OrderStatus>of());
    } catch (IllegalArgumentException e) {
      System.out.println(e);
    }
    try {
      none.add(null);
    } catch (NullPointerException _) {
      System.out.println("NPE");
    }
  }
}
