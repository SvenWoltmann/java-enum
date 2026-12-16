package eu.happycoders.enums.behavior.bodies;

public enum OrderStatus {
  NEW {
    @Override
    public boolean canTransitionTo(OrderStatus next) {
      return next == PAID || next == CANCELLED;
    }
  },
  PAID {
    @Override
    public boolean canTransitionTo(OrderStatus next) {
      return next == SHIPPED || next == CANCELLED;
    }
  },
  SHIPPED {
    @Override
    public boolean canTransitionTo(OrderStatus next) {
      return next == DELIVERED;
    }
  },
  DELIVERED,
  CANCELLED;

  public boolean canTransitionTo(OrderStatus next) {
    return false;
  }
}
