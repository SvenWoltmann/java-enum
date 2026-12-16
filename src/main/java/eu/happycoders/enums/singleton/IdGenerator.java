package eu.happycoders.enums.singleton;

import java.util.concurrent.atomic.AtomicLong;

public enum IdGenerator {
  INSTANCE;

  private final AtomicLong lastId = new AtomicLong();

  IdGenerator() {
    System.out.println("IdGenerator created");
  }

  public long nextId() {
    return lastId.incrementAndGet();
  }
}
