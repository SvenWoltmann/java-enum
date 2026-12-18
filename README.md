# Java Enum

[![Build](https://github.com/SvenWoltmann/java-enum/actions/workflows/build.yml/badge.svg)](https://github.com/SvenWoltmann/java-enum/actions/workflows/build.yml)
[![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-enum&metric=sqale_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-enum)
[![Reliability Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-enum&metric=reliability_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-enum)
[![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-enum&metric=security_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-enum)

The code of the HappyCoders.eu article on enums in Java.

## Article

| Article | Package |
|---|---|
| Java Enum: Methods, Examples, and How It Works ([English](https://www.happycoders.eu/java/java-enum/), [German](https://www.happycoders.eu/de/java/java-enum/)) | `eu.happycoders.enums` |

## Running the code

The code uses Java 25 language features and needs Java 25 or newer. Build it with `mvn package`.

## Examples – `eu.happycoders.enums`

Every class with a `main()` method prints the outputs shown in the article. The examples work with the enum `OrderStatus`: an order is new, paid, shipped, delivered or cancelled.

| Class | Section of the article |
|---|---|
| `Intro` | the example at the top |
| `Declaring` | declaring an enum |
| `Values` | `values()` |
| `Converting`, `OrdinalShift` | `name()`, `toString()`, `valueOf()`, `ordinal()` – and what happens to stored ordinals when a constant is inserted |
| `Comparing` | `==`, `equals()`, `compareTo()`, `hashCode()` |
| `fields.Fields` | fields, constructors and methods (`fields.OrderStatus`) |
| `behavior.Behavior` | behavior per constant: a `switch` in the method (`behavior.switched`), constants with a class body (`behavior.bodies`), a lambda as field (`behavior.shipping`) |
| `behavior.coded.Codes` | enums that implement an interface |
| `SwitchDemo` | enums in `switch` |
| `collections.EnumSetDemo`, `collections.EnumMapDemo` | `EnumSet` and `EnumMap` |
| `internals.Internals` | what the compiler generates; `values()` copies the array |
| `singleton.SingletonDemo` | the enum as singleton |

`does-not-compile/OrderStatus.java` is outside the source tree on purpose: its constants refer to constants declared after them, and the compiler rejects it with “illegal forward reference”.

## Measurements – `eu.happycoders.enums.benchmark`

Memory (not JMH; a class histogram of one million collections after a full garbage collection):

* `MemoryFootprint` – bytes per `EnumSet`, `HashSet`, `EnumMap` and `HashMap`

```
java -cp target/benchmarks.jar eu.happycoders.enums.benchmark.MemoryFootprint enumset
java -cp target/benchmarks.jar eu.happycoders.enums.benchmark.MemoryFootprint hashset
java -cp target/benchmarks.jar eu.happycoders.enums.benchmark.MemoryFootprint enummap
java -cp target/benchmarks.jar eu.happycoders.enums.benchmark.MemoryFootprint hashmap
```

JMH benchmarks:

* `SetContainsBenchmark` – `contains()` on an `EnumSet` and a `HashSet`, for a random sequence of constants
* `SetContainsPerConstantBenchmark` – the same call, always for the same constant
* `MapGetBenchmark` – `get()` on an `EnumMap` and a `HashMap`, for a random sequence of keys
* `MapGetPerConstantBenchmark` – the same call, always for the same key
* `ValuesBenchmark` – `values()` against an array stored once in a static field

```
java -jar target/benchmarks.jar "enums.benchmark.(SetContains|MapGet|Values)Benchmark" -rf json -rff results/apple-m5-pro/jmh-jdk27-all.json
java -jar target/benchmarks.jar SetContainsPerConstantBenchmark -rf json -rff results/apple-m5-pro/jmh-jdk27-set-contains-per-constant.json
java -jar target/benchmarks.jar MapGetPerConstantBenchmark -rf json -rff results/apple-m5-pro/jmh-jdk27-map-get-per-constant.json
java -jar target/benchmarks.jar ValuesBenchmark -prof gc -rf json -rff results/apple-m5-pro/jmh-jdk27-values-gc.json
```

The hash code of an enum constant is its identity hash code, so the buckets the constants fall into in a `HashSet` or `HashMap` can differ from one run to the next. The two `PerConstant` benchmarks print the buckets of their run; the `.txt` files next to the results contain that output.

Results (JDK 27, Apple M5 Pro, 2026-12-15): `results/apple-m5-pro/`


<!-- happycoders-resources:start -->
<!-- Generated from happycoders-website-astro/data/github-readme by scripts/content/sync-github-readmes.mjs. Edit there, not here. -->

## <br>Additional Resources

### <br>Java Versions PDF Cheat Sheet

**Stay up-to-date** with the latest Java features with this **free** [PDF Cheat Sheet](https://www.happycoders.eu/java-versions/)!

[<img src="/img/java-versions-cheat-sheet-mockup.png" alt="Java Versions PDF Cheat Sheet Mockup" width="468">](https://www.happycoders.eu/java-versions/)

* Avoid lengthy research with this **concise overview of all Java versions from Java 10 to Java 27**.
* **Discover the innovative features** of each new Java version, summarized on a single page.
* **Impress your team** with your up-to-date knowledge of the latest Java version.

👉 [Download the free Java Versions PDF](https://www.happycoders.eu/java-versions/)<br>

_(Hier geht's zur deutschen Version &rarr; [Java-Versionen PDF](https://www.happycoders.eu/de/java-versionen/))_


### <br>The Big O Cheat Sheet

With this **free** [1-page PDF cheat sheet](https://www.happycoders.eu/big-o-cheat-sheet/), you'll always have the **7 most important complexity classes** at a glance.

[<img src="/img/big-o-cheat-sheet-mockup.png" alt="Big O PDF Cheat Sheet Mockup" width="304">](https://www.happycoders.eu/big-o-cheat-sheet/)

* **Always choose the most efficient data structures** and thus increase the performance of your applications.
* **Be prepared for technical interviews** and confidently present your algorithm knowledge.
* **Become a sought-after problem solver** and be known for systematically tackling complex problems.

👉 [Download the free Big O Cheat Sheet](https://www.happycoders.eu/big-o-cheat-sheet/)<br>

_(Hier geht's zur deutschen Version &rarr; [O-Notation Cheat Sheet](https://www.happycoders.eu/de/o-notation-cheat-sheet/))_


### <br>HappyCoders Newsletter
👉 Want to stay on top of modern Java?
Sign up for the [HappyCoders newsletter](https://www.happycoders.eu/newsletter/) – Modern Java: new versions & features, performance, and JVM insights – once a month.

_(Hier geht's zur deutschen Version &rarr; [HappyCoders-Newsletter deutsch](https://www.happycoders.eu/de/newsletter/))_


### <br>🇩🇪 An alle Java-Entwickler:innen, die durch fundierte Kenntnisse über Datenstrukturen besseren Code schreiben wollen

Trage dich jetzt unverbindlich auf die [Warteliste](https://www.happycoders.eu/de/mastering-data-structures-warteliste/) von „Mastering Data Structures in Java“ ein, und erhalte das beste Angebot!

[<img src="/img/mastering-data-structures-product-mockup.png" alt="Mastering Data Structures Mockup" width="640">](https://www.happycoders.eu/de/mastering-data-structures-warteliste/)

👉 [Zur Warteliste](https://www.happycoders.eu/de/mastering-data-structures-warteliste/)
<!-- happycoders-resources:end -->
