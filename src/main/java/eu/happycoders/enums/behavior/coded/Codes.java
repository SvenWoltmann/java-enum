package eu.happycoders.enums.behavior.coded;

import java.util.Optional;

public class Codes {
  static <E extends Enum<E> & Coded> Optional<E> findByCode(Class<E> type, String code) {
    for (E constant : type.getEnumConstants()) {
      if (constant.code().equals(code)) {
        return Optional.of(constant);
      }
    }
    return Optional.empty();
  }

  void main() {
    System.out.println(findByCode(OrderStatus.class, "S"));
    System.out.println(findByCode(PaymentMethod.class, "PP"));
    System.out.println(findByCode(PaymentMethod.class, "S"));
  }
}
