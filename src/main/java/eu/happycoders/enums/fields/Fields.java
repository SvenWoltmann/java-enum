package eu.happycoders.enums.fields;

public class Fields {
  void main() {
    for (OrderStatus status : OrderStatus.values()) {
      System.out.println(
          status + ": code = " + status.code() + ", finished = " + status.isFinished());
    }
    System.out.println();

    System.out.println(OrderStatus.findByCodeWithStream("S"));
    System.out.println(OrderStatus.findByCode("S"));
    System.out.println(OrderStatus.findByCode("X"));
  }
}
