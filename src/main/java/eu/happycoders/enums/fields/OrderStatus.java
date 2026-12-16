package eu.happycoders.enums.fields;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum OrderStatus {
  NEW("N", false),
  PAID("P", false),
  SHIPPED("S", false),
  DELIVERED("D", true),
  CANCELLED("C", true);

  private static final Map<String, OrderStatus> BY_CODE =
      Arrays.stream(values())
          .collect(Collectors.toUnmodifiableMap(OrderStatus::code, Function.identity()));

  private final String code;
  private final boolean finished;

  OrderStatus(String code, boolean finished) {
    this.code = code;
    this.finished = finished;
  }

  public String code() {
    return code;
  }

  public boolean isFinished() {
    return finished;
  }

  public static Optional<OrderStatus> findByCodeWithStream(String code) {
    return Arrays.stream(values()).filter(status -> status.code.equals(code)).findFirst();
  }

  public static Optional<OrderStatus> findByCode(String code) {
    return Optional.ofNullable(BY_CODE.get(code));
  }
}
