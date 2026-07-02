package java8.streamlearning;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamQuestion {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(2,33,16,2,21,3,4);
        List<String> name = Arrays.asList("Ram","Shyam","Rajan","Krishna","Rohit","Ajay");
        List<String> l = Arrays.asList("Ram","null","Rajan",null,"Krishna","");
        List<Integer> number = Arrays.asList(23,4,6,2,34,45,32);
        List<List<Integer>> listOfList = Arrays.asList(Arrays.asList(1,2,3,4),Arrays.asList(5,6,7,8));

        List<Student> studentList = Arrays.asList(new Student(1,"Raman",78),new Student(2,"Rahul",56),new Student(3,"Ram",98));

        List<Employee> employeeList = Arrays.asList(new Employee(1,"Raman",10000,"IT"),new Employee(2,"Rahul",20000,"HR"),new Employee(3,"Ram",30000,"HR"));

        Map<String,Integer> score  = new HashMap<>();
        score.put("Dhoni",139);
        score.put("Virat",120);
        score.put("Rohit",200);
        score.put("Pandya",100);


        List<String> dup = Arrays.asList("Ram","Rajan","Ram","ram");

        List<String> ans ;
        List<Integer> num;
        Long count;
        List<Character> characterList;
        String string;
        Set<String> set;
        Optional<Integer> max;



//        1.Find all even numbers in a list

        num = list.stream().filter(a->a%2==0).toList();
        // System.out.println(evenList);

//        2.Convert list of strings to uppercase

        ans = name.stream().map(String::toUpperCase).toList();
        // System.out.println(l1);

//        3.Count numbers greater than 10

        count = number.stream().filter(a->a>10).count();
        // System.out.println(c);

//        4.Print all elements using stream
        // number.stream().forEach(System.out::println);

//        5.Find length of each string in a list
        num = name.stream().map(String::length).toList();
        //System.out.println(len);

//        6.Filter strings starting with "A"                                                  //important
        ans = name.stream().filter(a->a.charAt(0)=='A').toList();
        ans = ans.stream().filter(a->a!=null && a.startsWith("A")).toList();    // better way
        //System.out.println(f);

//        7.Remove null values from list
        ans = l.stream().filter(a->a!=null).toList();
        //System.out.println(n);

//        8.Square each number in a list
        num = list.stream().map(a->a*a).toList();
        //System.out.println(sq);

//        9.Find first element of list                                                      // important
        ans= name.stream().limit(1).toList(); // return list
        Optional<String> s = name.stream().findFirst();  // better way -> return single value

        // System.out.println(first);
        System.out.println(s);


//        10.Skip first 3 elements
        ans = name.stream().skip(3).toList();
        //System.out.println(ans);

//        11.Limit list to 5 elements
        ans = name.stream().limit(5).toList();
        //System.out.println(ans);


//        12.Count empty strings
        count = l.stream().filter(a->a!=null&&a.equals("")).count();
        // System.out.println(count);

//        13.Convert list of integers to list of strings
        ans = number.stream().map(a->""+a).toList();


//        14.Filter numbers divisible by 5
        num = number.stream().filter(a->a%5==0).toList();
        //System.out.println(num);

//        15.Find any element from list
        Optional<Integer> findAnyNumber = number.stream().findAny();                              //important
        // System.out.println(findAnyNumber.get());  // not safe , can throw NoSuchElementException
        // System.out.println(findAnyNumber.orElse(null));
        // findAnyNumber.ifPresent(System.out::println);




//        16.Remove duplicates from list
        ans = dup.stream().distinct().toList();
        // System.out.println(ans);

//        17. Sort list in ascending order
        num = number.stream().sorted().toList();
        //System.out.println(num);

//        18. Sort list in descending order
        num = list.stream().sorted((a,b)->-a.compareTo(b)).toList();
        // System.out.println(num);

//      19. Get unique characters from list of strings                                           //important
        characterList = name.stream().filter(Objects::nonNull)
                .flatMap(n->n.chars().mapToObj(c->(char)c))
                .distinct().toList();

        System.out.println(characterList);

//        20.Join list of strings with comma                                                  //important

        string = name.stream().collect(Collectors.joining(","));
        //System.out.println(string);



//       21. Convert list to Set

        set = name.stream().collect(Collectors.toSet());
        //System.out.println(n);

//        22. Find max number in list

        max = number.stream().max((a,b)->a.compareTo(b));
        //System.out.println(max);

//       23. Find min number in list

        Optional<Integer>min = number.stream().min((a,b)->a.compareTo(b));
        //System.out.println(min);

//        24. Count distinct elements
        count = list.stream().distinct().count();
        System.out.println(count);

//       25. Sort strings by length
        ans = name.stream().sorted((a,b)->a.length()-b.length()).toList();
        //System.out.println(ans);

//        26. Filter and collect into new list
        ans = name.stream().filter((a)->a.length()>4).toList();
        // System.out.println(ans);


//        27. Group strings by their length                                               //important
        Map<Integer,List<String>> group = name.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(String::length));
        //System.out.println(group);

//       28. Find second highest number                                                   //important

        Optional<Integer> secondHighest = number.stream()
                .distinct()
                .sorted((a,b)->b-a)
                .skip(1)
                .findFirst();
        //System.out.println(secondHighest);


//        29. Merge two lists using stream                                                   //important
        ans = Stream.concat(name.stream(),l.stream()).toList();
        //------------or-----------------
        ans =  Stream.of(l,name).flatMap(List::stream).toList();
        //System.out.println(ans);



//        30. Check if list contains duplicate

        boolean isContainDuplicate = name.stream().distinct().count()!=name.size();
        //System.out.println(isContainDuplicate);


//        31. Flatten list of lists

        num = listOfList.stream().flatMap((a)->a.stream()).toList();                           //important
        System.out.println(num);


//        32. Find sum of all elements

        Integer sum = number.stream().reduce(0,(a,b)->a+b);                                  //important
        //System.out.println(sum);

//        33. Find product of all elements
        Integer product = number.stream().reduce(1,(a,b)->a*b);
        //System.out.println(product);

//        34. Convert list of objects → list of names
        ans = studentList.stream().map(a->a.name).toList();
        //System.out.println(ans);

//        35. Filter employees with salary > X
        int x = 20000;
        ans = employeeList.stream().filter(a->a.salary>x).map(a->a.name).toList();
        //System.out.println(ans);

//        36. Find average of numbers                                                               //important

        double avg  = number.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
        System.out.println(avg);

//        37. Concatenate all strings

        String newString = name.stream().reduce("",(a,b)->a.concat(b));
        //System.out.println(newString);

//        38. Count frequency of each element                                                        //important

//         Map<Integer,Long> freqMap = number.stream().collect(Collectors.groupingBy(a->a,Collectors.counting()));


        Map<Integer,Long> freqMap = number.stream()
                        .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        //System.out.println(freqMap);

//        39. Partition numbers into even & odd                                                   //important

        Map<Boolean,List<Integer>>EvenOdd = number.stream().collect(Collectors.partitioningBy(a->a%2==0));
        System.out.println("Even:"+EvenOdd.get(true));
        System.out.println("Odd:"+EvenOdd.get(false));



//        40. Find longest string                                                             //important

        Optional<String> longestString = name.stream().collect(Collectors.maxBy((a,b)->a.length()-b.length()));
        //System.out.println(longestString.orElse(null));


//        41. Find top 3 highest numbers
        List<Integer>topThree = number.stream().sorted((a,b)->-a.compareTo(b)).limit(3).toList();
        // System.out.println(topThree);


//        42. Find duplicate elements in list                                    //important
        Set<Integer> set1  = new HashSet<>();
        List<Integer> duplicateElements = list.stream().filter(a->!set1.add(a)).toList();
        //System.out.println(duplicateElements);

//        43. Find first non-repeated character in string                      //important

        string = "abaabcdde";
        Character firstNonRepeatedChar= string.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(a->a.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println(firstNonRepeatedChar);





//        44. Group employees by department
        Map<String,List<Employee>> emp = employeeList.stream().collect(Collectors.groupingBy((a)->a.department));
        // System.out.println(emp);

//        45. Find highest paid employee per department
        Employee mostPaidEmployee = employeeList.stream().collect(Collectors.maxBy((a,b)->(int)(a.salary-b.salary))).orElse(null);
        System.out.println(mostPaidEmployee.name);


//       46. Sort map by value                                                                      /important
        Map<String,Integer> sortedScore = score.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a,b)->a,
                        LinkedHashMap::new
                ));

       // System.out.println(sortedScore);

//        47. Find intersection of two lists                                   //important

        List<Integer> intersection = list.stream().filter(number::contains).toList(); // O(n*m)
        // System.out.println(intersection);
        //---------or------------
        Set<Integer> set2 =  new HashSet<>(number);
        intersection = list.stream().filter(set2::contains).toList();  // O(n+m)
        // System.out.println(intersection);

//       48. Find missing number in sequence                                   //important
         List<Integer> num1 = List.of(1,2,3,5,6,7);
         int n = 7;
         int numSum = num1.stream().mapToInt(Integer::intValue).sum();
         int expectedSum = IntStream.rangeClosed(1,n).sum();
         int missingNumber = expectedSum-numSum;
        // System.out.println(missingNumber);


//        Detect palindrome strings using stream                                  //important                            //important
         List<String> words = List.of("noon","madam","papa","pop");
         List<String>palindromeList = words.stream().filter(a->a.contentEquals(new StringBuilder(a).reverse())).toList();
         System.out.println(palindromeList);





//        Process large dataset efficiently (parallel stream scenario)











    }
}

class Student{
    int roll;
    String name;
    double marks;

    Student(int roll,String name,double marks){
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "roll=" + roll +
                ", name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}

class Employee{
    int id;
    String name;
    double salary;
    String department;
    int age;

    Employee(int id,String name,double salary,String department){
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }
    Employee(int id,String name,double salary,String department,int age){
        this(id,name,salary,department);
        this.age = age;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' + ", age= "+age+
                '}';
    }
}
