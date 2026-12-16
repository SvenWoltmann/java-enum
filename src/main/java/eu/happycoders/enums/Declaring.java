package eu.happycoders.enums;

public class Declaring {
  // Nested enum: implicitly static
  enum Priority {
    LOW,
    NORMAL,
    HIGH
  }

  void main() {
    // Local enum (since Java 16)
    enum Direction {
      UP,
      DOWN
    }

    System.out.println(Priority.HIGH);
    System.out.println(Direction.UP);
    System.out.println(java.lang.reflect.Modifier.isStatic(Priority.class.getModifiers()));
  }
}
