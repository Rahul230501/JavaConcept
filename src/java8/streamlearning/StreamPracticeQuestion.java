package java8.streamlearning;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamPracticeQuestion {

    static boolean checkPrime(int n){
        for(int i =2;i<n;i++){
            if(n%i==0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
//    1. Find all even numbers in a list.
                List<Integer>number = List.of(23,21,30,44,22,26,124);
        List<Integer> evenNumbers = number.stream().filter(a -> a % 2 == 0).toList();
       // System.out.println(evenNumbers);


//   2. Find all odd numbers in a list.
        List<Integer> oddNumber = number.stream().filter(a -> a % 2 != 0).toList();
        // System.out.println(oddNumber);

//   3. Count numbers greater than 10.
        long noGreaterThen10 = number.stream().filter(a->a>10).count();
        //System.out.println(noGreaterThen10);


//    4. Convert all strings to uppercase.
        List<String> stringList = List.of("hello","world","Rahul","kumar");
        List<String> stringList1 = stringList.stream().map(String::toUpperCase).toList();
        //System.out.println(stringList1);


//    5. Convert all strings to lowercase.
        List<String> stringList2 = stringList.stream().map(String::toLowerCase).toList();
        // System.out.println(stringList2);

//    6. Find length of each string.
        List<Integer> stringLength = stringList.stream().map(String::length).toList();
        //System.out.println(stringLength);

//    7. Remove duplicate elements from a list.
         List<String> name = List.of("Ram","Raj","raj","raju","Maharana");
        List<String> uniqueNames = name.stream().map(String::toLowerCase).distinct().toList();
       // System.out.println(uniqueNames);

//    8. Sort numbers in ascending order.

        List<Integer> ascendingOrder = number.stream().sorted().toList();
        // System.out.println(ascendingOrder);

//    9. Sort numbers in descending order.
        List<Integer> decendingOrder = number.stream().sorted(Comparator.reverseOrder()).toList();
         //System.out.println(decendingOrder);
//    10. Find first element in a stream.
        String first = name.stream().findFirst().orElse(null);
        //System.out.println(first);

//    11. Find last element in a stream.
        String last = name.stream().reduce((a,b)->b).toString();
         //System.out.println(last);
//    12. Skip first 3 elements.
        List<String> skipFirst3 = name.stream().skip(3).toList();
        // System.out.println(skipFirst3);

//    13. Limit stream to first 5 elements.
        List<String> first5 = name.stream().limit(5).toList();
        // System.out.println(first5);

//    14. Check if list contains a specific value.
        int val = 23;
        boolean match = number.stream().anyMatch(a -> a == val);
        // System.out.println(match);

//    15. Count total elements in a list.
        long totalCount = number.stream().count();
         //System.out.println(totalCount);


        //----------------------------------------------------------------------------------------------------

         List<String> list = List.of("Apple","Boy","Cat","Dog","Elephant","Fish","Gun");

//        16. Filter strings starting with "A".
        List<String> startWithA = list.stream().filter(a -> a.startsWith("A")).toList();
        //System.out.println(startWithA);


//       17.  Filter strings ending with "n".

        List<String> endWithN = list.stream().filter(a -> a.endsWith("n")).toList();
        //System.out.println(endWithN);

//        18. Filter empty strings from list.
        List<String> list2 = new ArrayList<>(list);
        list2.add("");
        list2.add(null);
        List<String> nonEmptyString = list2.stream().filter(a->Objects.nonNull(a)&&a!="").toList();
//        System.out.println(nonEmptyString);

//        19. Filter null values from list.
        List<String> notNull = list2.stream().filter(Objects::nonNull).toList();
        //System.out.println(notNull);
//        20. Filter prime numbers from a list.

           List<Integer>primeNumbers = number.stream().filter(StreamPracticeQuestion::checkPrime).toList();
           //System.out.println(primeNumbers);

//        21. Filter palindrome strings.
        List<String> list1 = List.of("moon","pop","noon");
        List<String> palindromeList = list1.stream().filter(a->a.contentEquals(new StringBuilder(a).reverse())).toList();
       // System.out.println(palindromeList);

//       22. Filter employees with salary > 50000.
         List<Employee> employeeList = List.of(new Employee(1,"Rakesh",50000,"Sales",34),
                 new Employee(2,"Raj",30000,"IT",25),
                 new Employee(3,"Ramesh",55000,"HR",32),
                 new Employee(4,"Rakesh",60000,"IT",30));
        List<Employee> employees = employeeList.stream().filter(a -> a.salary > 50000).toList();
        //System.out.println(employees);

//      23.  Filter students with marks above 80.
        List<Student> studentList = List.of(new Student(1,"Ram",87),new Student(2,"Rajan",64),new Student(3,"Vishal",81));
        List<Student> students = studentList.stream().filter(a -> a.marks > 80).toList();
        //System.out.println(students);

//       24. Filter names having length > 5.
        List<String> nameLengthMoreThan5 = name.stream().filter(a -> a.length() > 5).toList();
        //System.out.println(nameLengthMoreThan5);

//      25.  Filter numbers divisible by both 3 and 5.
        List<Integer> divisibleBy3And5 = number.stream().filter(a -> a % 3 == 0 && a % 5 == 0).toList();
        //System.out.println(divisibleBy3And5);


//        -------------------------------------------------------------------------------------------

//        26. Square each number in a list.
        List<Integer> squareOfNumbers = number.stream().map(a -> a * a).toList();
        //System.out.println(squareOfNumbers);

//       27. Cube each number in a list.
        List<Integer> cubeOfNumbers = number.stream().map(a -> a * a * a).toList();
        //System.out.println(cubeOfNumbers);
//       28. Add 10 to every number.
        List<Integer> add10ToEvery = number.stream().map(a -> a+10).toList();
        //System.out.println(add10ToEvery);

//       29. Convert list of integers to strings.
        List<String> intergerToString = number.stream().map(Object::toString).toList();
        //System.out.println(intergerToString);

//        30 Convert list of strings to their lengths.
        List<Integer> stringsLength = name.stream().map(String::length).toList();
        //System.out.println(stringsLength);

//        31. Extract first character of every string.
        List<Character> list3 = name.stream().map(a -> a.charAt(0)).toList();
        //System.out.println(list3);

//        32. Extract domain names from email addresses.
        List<String>emailAddresses = List.of("rahul@gmail.com","rahul@gamix.com","rahul@xcelore.com","rahul@google.com");
        List<String> list4 = emailAddresses.stream().map(a -> a.split("@")[1]).toList();
        //System.out.println(list4);

//        33. Convert list of employees to list of names.
        List<String> listName = employeeList.stream().map(a -> a.name).toList();
        //System.out.println(listName);

//        34. Create map of employee id and name.
        Map<Integer, String> employeeMap = employeeList.stream().collect(Collectors.toMap(employee -> employee.id, employee -> employee.name));
        // System.out.println(employeeMap);
//       35.  Create list of uppercase names.

        List<String> list5 = name.stream().map(String::toUpperCase).toList();
        // System.out.println(list5);

        //----------------------------------------------------------------------------------------------------

//       36. Sort strings alphabetically.
        List<String> sortedName = name.stream().map(String::toLowerCase).sorted().toList();
        //System.out.println(sortedName);

//       37. Sort strings by length.
        List<String> sortedByLength = name.stream().sorted((a, b) -> a.length() - b.length()).toList();
        //System.out.println(sortedByLength);

//       38. Sort employees by salary.
        List<Employee> employeeSortedBySalary = employeeList.stream().sorted((a, b) -> (int) (a.salary - b.salary)).toList();
        System.out.println(employeeSortedBySalary);

//        Sort employees by age.
        List<Employee> employeeSortedByAge = employeeList.stream().sorted((a, b) -> (int) (a.age - b.age)).toList();
        System.out.println(employeeSortedByAge);
//        Sort map by keys.
         Map<Integer,Integer> map = new HashMap<>();
          map.put(23,23);
          map.put(22,22);
          map.put(9,9);
          map.put(10,10);
          map.put(15,15);

//        Map<Integer, Integer> sortedMapByKeys = map.entrySet().stream().collect(Collectors.toCollection(LinkedHashMap::new))
//        Reverse sort a list.
//        Sort names ignoring case.
//        Sort numbers and remove duplicates.
//        Multi-level sorting using Comparator.


    }


}
