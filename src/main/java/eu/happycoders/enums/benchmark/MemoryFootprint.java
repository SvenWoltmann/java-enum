package eu.happycoders.enums.benchmark;

import static eu.happycoders.enums.OrderStatus.DELIVERED;
import static eu.happycoders.enums.OrderStatus.NEW;
import static eu.happycoders.enums.OrderStatus.PAID;
import static eu.happycoders.enums.OrderStatus.SHIPPED;

import eu.happycoders.enums.OrderStatus;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/**
 * Creates one million collections of one kind and prints a class histogram, from which the bytes
 * per collection follow. Run with one argument: enumset, hashset, enummap or hashmap.
 */
public class MemoryFootprint {
  private static final int COUNT = 1_000_000;

  public static void main(String[] args) throws Exception {
    Object[] collections = new Object[COUNT];
    for (int i = 0; i < COUNT; i++) {
      collections[i] =
          switch (args[0]) {
            case "enumset" -> EnumSet.of(NEW, PAID, SHIPPED);
            case "hashset" -> new HashSet<>(List.of(NEW, PAID, SHIPPED));
            case "enummap" -> fill(new EnumMap<>(OrderStatus.class));
            case "hashmap" -> fill(new HashMap<>());
            default -> throw new IllegalArgumentException(args[0]);
          };
    }
    System.gc();
    long pid = ProcessHandle.current().pid();
    // jcmd from the JDK that runs this program, not whichever one the PATH finds first
    String jcmd = Path.of(System.getProperty("java.home"), "bin", "jcmd").toString();
    new ProcessBuilder(jcmd, Long.toString(pid), "GC.class_histogram")
        .inheritIO()
        .start()
        .waitFor();
    System.out.println(collections.length);
  }

  private static Map<OrderStatus, Integer> fill(Map<OrderStatus, Integer> map) {
    map.put(NEW, 2);
    map.put(PAID, 3);
    map.put(SHIPPED, 1);
    map.put(DELIVERED, 1);
    return map;
  }
}
