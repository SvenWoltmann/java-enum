package eu.happycoders.enums.behavior.coded;

public enum OrderStatus implements Coded {
  NEW("N"),
  PAID("P"),
  SHIPPED("S"),
  DELIVERED("D"),
  CANCELLED("C");

  private final String code;

  OrderStatus(String code) {
    this.code = code;
  }

  @Override
  public String code() {
    return code;
  }
}
