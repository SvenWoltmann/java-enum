package eu.happycoders.enums;

public class SwitchDemo {
  static String describeWithStatement(OrderStatus status) {
    switch (status) {
      case NEW:
        return "waiting for payment";
      case PAID:
        return "waiting for shipment";
      case SHIPPED:
        return "on its way";
      case DELIVERED:
        return "delivered";
      case CANCELLED:
        return "cancelled";
      default:
        throw new IllegalArgumentException("Unknown status: " + status);
    }
  }

  static String describe(OrderStatus status) {
    return switch (status) {
      case NEW -> "waiting for payment";
      case PAID -> "waiting for shipment";
      case SHIPPED -> "on its way";
      case DELIVERED -> "delivered";
      case CANCELLED -> "cancelled";
    };
  }

  static String describeNullable(OrderStatus status) {
    return switch (status) {
      case null -> "no status";
      case NEW, PAID -> "open";
      case SHIPPED -> "on its way";
      case DELIVERED, CANCELLED -> "closed";
    };
  }

  void main() {
    for (OrderStatus status : OrderStatus.values()) {
      System.out.println(status + ": " + describe(status) + " / " + describeWithStatement(status));
    }
    System.out.println(describeNullable(null));
    try {
      describe(null);
    } catch (NullPointerException e) {
      System.out.println(e.getClass().getSimpleName());
    }
  }
}
