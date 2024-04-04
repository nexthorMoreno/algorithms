package org.tharmony.algorithm.miscellaneous;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.*;

/**
 * After terminal operation use will fire IllegalStateException
 * Intermediate operations are lazy
 * Stream reduction can be performed with reduce() and collect()
 */
public class StreamApi {

    public static void main(String[] args) throws IOException {
        Stream<String> stream = Stream.empty();

        //Stream from collection
        Collection<String> collection = Arrays.asList("a", "b");
        Stream<String> streamOfCollection = collection.stream();

        //Stream from array
        Stream<String> streamOfArray = Stream.of("a", "b", "c");

        String[] arr = new String[]{"a", "b", "c"};
        Stream<String> streamOfArrString = Arrays.stream(arr);
        Stream<String> streamOfArrPart = Arrays.stream(arr, 1,3);

        //Stream from builder
        //Stream. is a reference to stream class
        Stream<String> streamBuilder = Stream.<String>builder().add("a").add("b").add("c").build();

        Stream<String> streamGenerate = Stream.generate(() -> "element").limit(5);
        streamGenerate.forEach(System.out::println);

        Stream<Integer> streamIterate = Stream.iterate(8, n -> n+2).limit(10);
        streamIterate.forEach(System.out::println);

        //stream of primitives : IntStream, LongStream, DoubleStream
        System.out.println("Inst Stream");
        IntStream intStream = IntStream.range(1,5);
        intStream.forEach(System.out::println);

        System.out.println("Long Stream");
        LongStream longStream = LongStream.rangeClosed(1, 7);
        longStream.forEach(System.out::println);

        System.out.println("Double Stream");
        Random random = new Random();
        DoubleStream doubleStream = random.doubles(5);
        doubleStream.forEach(System.out::println);

        System.out.println("Stream of Chars");
        IntStream streamOfchars = "abcdefg".chars();
        streamOfchars.forEach(System.out::println);

        System.out.println("Stream of Strings");
        Stream<String> streamOfString = Pattern.compile(", ").splitAsStream("a, b, c");
        streamOfString.forEach(System.out::println);

/*
        Path path = Paths.get("C:\\testfile.txt");
        Stream<String> streamOfStrings = Files.lines(path);
        Stream<String> streamWithCharset = Files.lines(path, Charset.forName("UTF-8"));
*/

        System.out.println("Stream with skip");
        Stream<String> onceModified = Stream.of("abcd", "bbcd", "cbcd").skip(1);
        onceModified.forEach(System.out::println);


        System.out.println("Stream with skip_2 and pipeline");
        List<String> list = Arrays.asList("abc1", "abc2", "abc3");
        long size = list.stream().skip(1).map(element -> element.substring(0, 1)).sorted().count();
        System.out.println(size);


        System.out.println("Stream with skip_2 and pipeline");
        List<String> list2 = Arrays.asList("abx1", "aby2", "abz3");
        Optional<String> opStream = list2.stream().filter(ele -> {
            System.out.println("Filter called!!");
            return ele.contains("2");
        }).map(element -> {
            System.out.println("Map called!!");
            return element.toUpperCase();
        }).findFirst();
        System.out.println(opStream.get());


        System.out.println("Stream right order");
        long sizee2 = list2
                .stream()
                .map(element -> element.substring(0, 3))
                .skip(2)
                .count();
        System.out.println(sizee2);

        /**
         * identity: initial value or default value
         * accumulator: function specifies logic of aggregation. Creates new values not too good
         *              for performance.
         * combiner: aggregates the results of the accumulator. Call in parallel to reduce the results
         *           in different threads
         */

        System.out.println("Stream with reduce");
        OptionalInt reduce = IntStream.range(1, 4).reduce((a, b) -> a + b);
        reduce.ifPresent(System.out::println);

        System.out.println("Stream with reduce2");
        int reduceTwoParams = Stream.of(1, 2, 3).reduce(10, (a, b) -> a + b, (a, b) -> {
            System.out.println("called combiner");
            return a + b;
        });
        System.out.println(reduceTwoParams);

        System.out.println("Stream with reduce3");
        int reduceWithParallel = Arrays.asList(1, 2, 3, 4)
                .parallelStream()
                .reduce(10, (a, b) -> a + b, (a, b) -> {
                    System.out.println("Called combiner3");
                    return a + b;
                });
        System.out.println(reduceWithParallel);

        List<Product> productList = Arrays.asList(new Product(23, "potatoes"),
                new Product(24, "bread"),
                new Product(25, "sugar"));
        List<String> collectorToCollection = productList.stream().map(Product::getName).toList();
        collectorToCollection.forEach(System.out::println);

        String listToString = productList.stream().map(Product::getName).collect(Collectors.joining(", ", "[", "]"));
        System.out.println(listToString);

        double avgId = productList.stream().collect(Collectors.averagingInt(Product::getId));
        System.out.println(avgId);

        int summingId = productList.stream().collect(Collectors.summingInt(Product::getId));
        System.out.println(summingId);

        IntSummaryStatistics summingPrice = productList.stream().collect(Collectors.summarizingInt(Product::getId));
        System.out.println("Sumary: " + summingPrice);

        Map<Integer, List<Product>> collectorMapOfLists = productList.stream().collect(Collectors.groupingBy(Product::getId));
        System.out.println("Map of lists: " + collectorMapOfLists);


        Map<Boolean, List<Product>> mapPartition = productList.stream()
                .collect(Collectors.partitioningBy(element -> element.getId() > 20));
        mapPartition.forEach((it, ele) -> System.out.println("Partition: " + it + "" + ele));


        Set<Product> unmodifiableSet = productList
                .stream()
                .collect(Collectors
                        .collectingAndThen(Collectors.toSet(), Collections::unmodifiableSet));
        System.out.println(unmodifiableSet);

        // Internally uses fork join
        // avoid blocking operations.
        // parallel stream cam be converted to sequential
        // instantiated streams without consume generate memory leaks
        System.out.println("Parallel streams");
        IntStream intStreamParallel = IntStream.range(1, 150).parallel();
        IntStream intStreamSeq = intStreamParallel.sequential();
        System.out.println("Is parallel:" + intStreamSeq.isParallel());


    }
}
