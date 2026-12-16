package eu.happycoders.enums.behavior.coded;

public enum PaymentMethod implements Coded {
  CREDIT_CARD("CC"),
  INVOICE("IN"),
  PAYPAL("PP");

  private final String code;

  PaymentMethod(String code) {
    this.code = code;
  }

  @Override
  public String code() {
    return code;
  }
}
