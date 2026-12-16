package eu.happycoders.enums.benchmark;

import eu.happycoders.enums.OrderStatus;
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
 * Compares {@code OrderStatus.values()}, which copies the array of constants on every call, with an
 * array that was fetched once and stored in a static field:
 *
 * <ul>
 *   <li>{@code loop...}: a for-each loop over all five constants that adds up their ordinals
 *   <li>{@code byOrdinal...}: one constant read at a random index
 *   <li>{@code array...}: the array itself is returned and thus escapes the method
 * </ul>
 *
 * <p>Run it with {@code -prof gc} to see how many bytes each call allocates.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Benchmark)
public class ValuesBenchmark {

  private static final OrderStatus[] CACHED_VALUES = OrderStatus.values();

  private static final int LOOKUPS = 1 << 17;

  private int[] ordinals;
  private int nextLookup;

  @Setup
  public void setUp() {
    ordinals = new int[LOOKUPS];
    Random random = new Random(4711);
    for (int i = 0; i < LOOKUPS; i++) {
      ordinals[i] = random.nextInt(CACHED_VALUES.length);
    }
  }

  @Benchmark
  public int loopValues() {
    int sum = 0;
    for (OrderStatus status : OrderStatus.values()) {
      sum += status.ordinal();
    }
    return sum;
  }

  @Benchmark
  public int loopCached() {
    int sum = 0;
    for (OrderStatus status : CACHED_VALUES) {
      sum += status.ordinal();
    }
    return sum;
  }

  @Benchmark
  public OrderStatus byOrdinalValues() {
    return OrderStatus.values()[nextOrdinal()];
  }

  @Benchmark
  public OrderStatus byOrdinalCached() {
    return CACHED_VALUES[nextOrdinal()];
  }

  @Benchmark
  public OrderStatus[] arrayValues() {
    return OrderStatus.values();
  }

  @Benchmark
  public OrderStatus[] arrayCached() {
    return CACHED_VALUES;
  }

  private int nextOrdinal() {
    int ordinal = ordinals[nextLookup];
    nextLookup = (nextLookup + 1) & (LOOKUPS - 1);
    return ordinal;
  }
}
