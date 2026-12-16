import java.util.EnumSet;
import java.util.Set;

public enum OrderStatus {
  NEW(EnumSet.of(PAID, CANCELLED)),
  PAID(EnumSet.of(SHIPPED, CANCELLED)),
  SHIPPED(EnumSet.of(DELIVERED)),
  DELIVERED(EnumSet.noneOf(OrderStatus.class)),
  CANCELLED(EnumSet.noneOf(OrderStatus.class));

  private final Set<OrderStatus> nextStatuses;

  OrderStatus(Set<OrderStatus> nextStatuses) {
    this.nextStatuses = nextStatuses;
  }

  public boolean canTransitionTo(OrderStatus next) {
    return nextStatuses.contains(next);
  }
}
