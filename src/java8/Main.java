package java8;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(10);
        marks.add(14);
        marks.add(16);
        marks.add(20);
        marks.add(17);
        marks.add(12);

// filter(Predicate) ---> Find marks greater then 15

        List l1 = marks.stream().filter(a->a>15).collect(Collectors.toList());
        //System.out.println(l1);

// map(Function)  ---> Add 5 marks to each marks

        List l2 = marks.stream().map(a->a+5).collect(Collectors.toList());
        //System.out.println(l2);

// count()    ----> count number of student having marks less then 15

        long noFailStudent  = marks.stream().filter(m->m<15).count();
        //System.out.println(noFailStudent);

// sorted()  ---> sort the marks

        List l3 = marks.stream().sorted().collect(Collectors.toList());
        //System.out.println(l3);

        //reverse order

        List l4 = marks.stream().sorted((a,b)->b-a).collect(Collectors.toList());
        //System.out.println(l4);

// min(Compartor)  --> return 0-th index according to comparator
        Optional<Integer> min = marks.stream().min((a,b)->a.compareTo(b));  //natural
//        System.out.println(min.get());

        Optional<Integer> min2 = marks.stream().min((a,b)->-a.compareTo(b)); // reverse
//        System.out.println(min2.get());

//max(Compartor)   -> return last index according to comparator

        Optional<Integer> max = marks.stream().max((a,b)->a.compareTo(b)); // natural
//        System.out.println(max.get());

        Optional<Integer> max2 = marks.stream().max((a,b)->-a.compareTo(b)); // reverse
//        System.out.println(max2.get());

// foreach(Consumer)
//        marks.stream().forEach(System.out::println);


// toArray --> convert stream of object to array

        Integer[] arr = marks.stream().toArray(Integer[]::new);
        for(int i = 0;i<arr.length;i++){
            //System.out.println(arr[i]);
        }

// Creating Optional
        Optional<String> lang = Optional.of("Java");
        System.out.println(lang);

        Optional<String> empty = Optional.empty();
        System.out.println(empty);

        Optional<String> mayBe  = Optional.ofNullable(null);
        System.out.println(mayBe);


        System.out.println(lang.isPresent());  // true
        System.out.println(empty.isPresent()); //false

        System.out.println(lang.isEmpty());   //false
        System.out.println(empty.isEmpty());  //true


        System.out.println(((int)'a'));
        System.out.println((int)'z');



    }

}
