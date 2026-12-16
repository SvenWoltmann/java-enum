package eu.happycoders.enums.singleton;

import java.lang.reflect.Constructor;

public class SingletonDemo {
  void main() throws ReflectiveOperationException {
    System.out.println("Program started");
    System.out.println(IdGenerator.INSTANCE.nextId());
    System.out.println(IdGenerator.INSTANCE.nextId());
    System.out.println();

    Constructor<IdGenerator> constructor =
        IdGenerator.class.getDeclaredConstructor(String.class, int.class);
    constructor.setAccessible(true);
    try {
      constructor.newInstance("SECOND", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e);
    }
  }
}
