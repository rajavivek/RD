package com.example.secy;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

@RestController
public class ctrl {

    @GetMapping("hello")
    ResponseEntity<?>  s(){
        List<String> list = Arrays.asList("asd","sad","sdf");
        List<String> collect = list.stream()
                .map(e -> e.split(""))
                .flatMap(e -> Arrays.stream(e))
                .collect(Collectors.toList());

        System.out.println(collect);

            list.stream()
//                .map(e -> new HashSet(Arrays.asList(e.split(""))))
                .collect(Collectors.groupingBy(e -> e, Collectors.toList()));

            String a ="qasd";
            a.chars().
                    forEach(System.out::println);

        return ResponseEntity.ok("asdasd");

//        List<String> words = Arrays.asList("asd","sad","sdf");
//
//        Map<String, List<String>> collect1 = words.stream()
//                .collect(Collectors.groupingBy(
//                        word -> sortChars(word)  // Simpler key generation
//                ));


    }
    private static String sortChars(String word) {
        ExecutorService e = Executors.newSingleThreadExecutor();
        e.execute(() -> System.out.println("adasd"));
//        Map.entrySet
        char[] chars = word.toCharArray();
        Arrays.sort(chars);
        return new String(chars); // Sorted string is the grouping key
    }
}
