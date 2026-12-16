package eu.happycoders.enums;

public class OrdinalShift {
  enum OrderStatusV1 {
    NEW,
    PAID,
    SHIPPED,
    DELIVERED,
    CANCELLED
  }

  enum OrderStatusV2 {
    NEW,
    PAID,
    PACKED,
    SHIPPED,
    DELIVERED,
    CANCELLED
  }

  void main() {
    int stored = OrderStatusV1.SHIPPED.ordinal();
    System.out.println("stored:  " + stored);
    System.out.println("read v1: " + OrderStatusV1.values()[stored]);
    System.out.println("read v2: " + OrderStatusV2.values()[stored]);
  }
}
