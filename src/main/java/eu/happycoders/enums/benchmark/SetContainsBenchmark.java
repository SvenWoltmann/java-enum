package eu.happycoders.enums.benchmark;

import eu.happycoders.enums.OrderStatus;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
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
 * Calls {@code contains()} on an {@link EnumSet} and on a {@link HashSet} that both hold the
 * constants {@code NEW}, {@code PAID} and {@code SHIPPED} - for a constant the set contains, for
 * one it does not contain, and for a mix of all five constants.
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
public class SetContainsBenchmark {

  private static final int LOOKUPS = 1 << 17;

  private Set<OrderStatus> enumSet;
  private Set<OrderStatus> hashSet;

  private OrderStatus[] existing;
  private OrderStatus[] missing;
  private OrderStatus[] mixed;

  private int nextLookup;

  @Setup
  public void setUp() {
    enumSet = EnumSet.of(OrderStatus.NEW, OrderStatus.PAID, OrderStatus.SHIPPED);
    hashSet = new HashSet<>(enumSet);

    OrderStatus[] contained = {OrderStatus.NEW, OrderStatus.PAID, OrderStatus.SHIPPED};
    OrderStatus[] notContained = {OrderStatus.DELIVERED, OrderStatus.CANCELLED};
    OrderStatus[] all = OrderStatus.values();

    existing = new OrderStatus[LOOKUPS];
    missing = new OrderStatus[LOOKUPS];
    mixed = new OrderStatus[LOOKUPS];
    Random random = new Random(4711);
    for (int i = 0; i < LOOKUPS; i++) {
      existing[i] = contained[random.nextInt(contained.length)];
      missing[i] = notContained[random.nextInt(notContained.length)];
      mixed[i] = all[random.nextInt(all.length)];
    }
  }

  @Benchmark
  public OrderStatus baseline() {
    return nextOf(mixed);
  }

  @Benchmark
  public boolean enumSetExisting() {
    return enumSet.contains(nextOf(existing));
  }

  @Benchmark
  public boolean enumSetMissing() {
    return enumSet.contains(nextOf(missing));
  }

  @Benchmark
  public boolean enumSetMixed() {
    return enumSet.contains(nextOf(mixed));
  }

  @Benchmark
  public boolean hashSetExisting() {
    return hashSet.contains(nextOf(existing));
  }

  @Benchmark
  public boolean hashSetMissing() {
    return hashSet.contains(nextOf(missing));
  }

  @Benchmark
  public boolean hashSetMixed() {
    return hashSet.contains(nextOf(mixed));
  }

  private OrderStatus nextOf(OrderStatus[] constants) {
    OrderStatus constant = constants[nextLookup];
    nextLookup = (nextLookup + 1) & (LOOKUPS - 1);
    return constant;
  }
}
