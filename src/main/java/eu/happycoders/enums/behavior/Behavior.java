package eu.happycoders.enums.behavior;

public class Behavior {
  void main() {
    var a = eu.happycoders.enums.behavior.switched.OrderStatus.NEW;
    System.out.println(a.canTransitionTo(eu.happycoders.enums.behavior.switched.OrderStatus.PAID));
    System.out.println(
        a.canTransitionTo(eu.happycoders.enums.behavior.switched.OrderStatus.SHIPPED));
    for (var from : eu.happycoders.enums.behavior.switched.OrderStatus.values()) {
      StringBuilder sb = new StringBuilder(from + " ->");
      for (var to : eu.happycoders.enums.behavior.switched.OrderStatus.values()) {
        var b = eu.happycoders.enums.behavior.bodies.OrderStatus.valueOf(from.name());
        boolean r1 = from.canTransitionTo(to);
        boolean r2 =
            b.canTransitionTo(eu.happycoders.enums.behavior.bodies.OrderStatus.valueOf(to.name()));
        if (r1 != r2) throw new AssertionError(from + " " + to);
        if (r1) sb.append(" ").append(to);
      }
      System.out.println(sb);
    }
    var body = eu.happycoders.enums.behavior.bodies.OrderStatus.NEW;
    System.out.println(body.getClass());
    System.out.println(body.getDeclaringClass());
    System.out.println(eu.happycoders.enums.behavior.bodies.OrderStatus.DELIVERED.getClass());
    for (var m : eu.happycoders.enums.behavior.shipping.ShippingMethod.values()) {
      System.out.println(m + ": " + m.costInCents(2500));
    }
  }
}
