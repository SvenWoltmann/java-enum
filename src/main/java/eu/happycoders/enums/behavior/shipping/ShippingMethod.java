package eu.happycoders.enums.behavior.shipping;

import java.util.function.IntUnaryOperator;

public enum ShippingMethod {
  PICKUP(grams -> 0),
  STANDARD(grams -> 490),
  EXPRESS(grams -> 990 + grams / 10);

  private final IntUnaryOperator costRule;

  ShippingMethod(IntUnaryOperator costRule) {
    this.costRule = costRule;
  }

  public int costInCents(int weightInGrams) {
    return costRule.applyAsInt(weightInGrams);
  }
}
