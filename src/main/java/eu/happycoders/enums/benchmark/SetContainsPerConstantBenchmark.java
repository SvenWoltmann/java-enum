package eu.happycoders.enums.benchmark;

import eu.happycoders.enums.OrderStatus;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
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
 * Calls {@code contains()} on an {@link EnumSet} and on a {@link HashSet} that both hold the
 * constants {@code NEW}, {@code PAID} and {@code SHIPPED} - always for the same constant, so that
 * the branch predictor knows the outcome of every branch.
 *
 * <p>The setup prints the bucket of the {@code HashSet} each constant falls into. The hash code of
 * an enum constant is its identity hash code, so the buckets can differ from one program to the
 * next.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Benchmark)
public class SetContainsPerConstantBenchmark {

  @Param private OrderStatus constant;

  private Set<OrderStatus> enumSet;
  private Set<OrderStatus> hashSet;

  @Setup
  public void setUp() {
    enumSet = EnumSet.of(OrderStatus.NEW, OrderStatus.PAID, OrderStatus.SHIPPED);
    hashSet = new HashSet<>(enumSet);

    for (OrderStatus status : OrderStatus.values()) {
      int hashCode = status.hashCode();
      int bucket = (hashCode ^ (hashCode >>> 16)) & 15;
      System.out.printf("%s: bucket %d%n", status, bucket);
    }
  }

  @Benchmark
  public boolean enumSet() {
    return enumSet.contains(constant);
  }

  @Benchmark
  public boolean hashSet() {
    return hashSet.contains(constant);
  }
}
