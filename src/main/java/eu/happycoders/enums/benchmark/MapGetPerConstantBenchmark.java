package eu.happycoders.enums.benchmark;

import eu.happycoders.enums.OrderStatus;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

/**
 * Calls {@code get()} on an {@link EnumMap} and on a {@link HashMap} that both hold entries for
 * {@code NEW}, {@code PAID}, {@code SHIPPED} and {@code DELIVERED} - always for the same key, so
 * that the branch predictor knows the outcome of every branch.
 *
 * <p>The setup prints the bucket of the {@code HashMap} each constant falls into. The hash code of
 * an enum constant is its identity hash code, so the buckets can differ from one program to the
 * next.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Benchmark)
public class MapGetPerConstantBenchmark {

  @Param private OrderStatus constant;

  private Map<OrderStatus, Integer> enumMap;
  private Map<OrderStatus, Integer> hashMap;

  @Setup
  public void setUp() {
    enumMap = new EnumMap<>(OrderStatus.class);
    enumMap.put(OrderStatus.NEW, 2);
    enumMap.put(OrderStatus.PAID, 3);
    enumMap.put(OrderStatus.SHIPPED, 1);
    enumMap.put(OrderStatus.DELIVERED, 1);
    hashMap = new HashMap<>(enumMap);

    for (OrderStatus status : OrderStatus.values()) {
      int hashCode = status.hashCode();
      int bucket = (hashCode ^ (hashCode >>> 16)) & 15;
      System.out.printf("%s: bucket %d%n", status, bucket);
    }
  }

  @Benchmark
  public Integer enumMap() {
    return enumMap.get(constant);
  }

  @Benchmark
  public Integer hashMap() {
    return hashMap.get(constant);
  }
}
