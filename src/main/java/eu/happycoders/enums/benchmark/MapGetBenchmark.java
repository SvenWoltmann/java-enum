package eu.happycoders.enums.benchmark;

import eu.happycoders.enums.OrderStatus;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

/**
 * Calls {@code get()} on an {@link EnumMap} and on a {@link HashMap} that both hold entries for
 * {@code NEW}, {@code PAID}, {@code SHIPPED} and {@code DELIVERED} - for a key the map contains,
 * for the key it does not contain ({@code CANCELLED}), and for a mix of all five constants.
 *
 * <p>The lookups follow a fixed random sequence of 131,072 draws, so that the branch predictor
 * cannot learn which constant comes next.
 *
 * <p>{@code baseline} only draws the next constant; its time is contained in all other results.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Benchmark)
public class MapGetBenchmark {

  private static final int LOOKUPS = 1 << 17;

  private Map<OrderStatus, Integer> enumMap;
  private Map<OrderStatus, Integer> hashMap;

  private OrderStatus[] existing;
  private OrderStatus[] missing;
  private OrderStatus[] mixed;

  private int nextLookup;

  @Setup
  public void setUp() {
    enumMap = new EnumMap<>(OrderStatus.class);
    enumMap.put(OrderStatus.NEW, 2);
    enumMap.put(OrderStatus.PAID, 3);
    enumMap.put(OrderStatus.SHIPPED, 1);
    enumMap.put(OrderStatus.DELIVERED, 1);
    hashMap = new HashMap<>(enumMap);

    OrderStatus[] contained = {
      OrderStatus.NEW, OrderStatus.PAID, OrderStatus.SHIPPED, OrderStatus.DELIVERED
    };
    OrderStatus[] all = OrderStatus.values();

    existing = new OrderStatus[LOOKUPS];
    missing = new OrderStatus[LOOKUPS];
    mixed = new OrderStatus[LOOKUPS];
    Random random = new Random(4711);
    for (int i = 0; i < LOOKUPS; i++) {
      existing[i] = contained[random.nextInt(contained.length)];
      missing[i] = OrderStatus.CANCELLED;
      mixed[i] = all[random.nextInt(all.length)];
    }
  }

  @Benchmark
  public OrderStatus baseline() {
    return nextOf(mixed);
  }

  @Benchmark
  public Integer enumMapExisting() {
    return enumMap.get(nextOf(existing));
  }

  @Benchmark
  public Integer enumMapMissing() {
    return enumMap.get(nextOf(missing));
  }

  @Benchmark
  public Integer enumMapMixed() {
    return enumMap.get(nextOf(mixed));
  }

  @Benchmark
  public Integer hashMapExisting() {
    return hashMap.get(nextOf(existing));
  }

  @Benchmark
  public Integer hashMapMissing() {
    return hashMap.get(nextOf(missing));
  }

  @Benchmark
  public Integer hashMapMixed() {
    return hashMap.get(nextOf(mixed));
  }

  private OrderStatus nextOf(OrderStatus[] constants) {
    OrderStatus constant = constants[nextLookup];
    nextLookup = (nextLookup + 1) & (LOOKUPS - 1);
    return constant;
  }
}
