package java8.streamlearning;


import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.LongStream;
import java.util.stream.Stream;


// Use parallel stream if we have to process large amount of data otherwise use normal stream.
// we can simply convert sequential stream into parallel stream using--> .parallel() or parallelStream()



public class ParallelStream {

    private static void parallelStreamExample(List<Employee> employees){
        long startTime1 = System.currentTimeMillis();
        employees.stream()
                .parallel()
                .filter(e-> {
                    System.out.println("Filter :  "+e.name+" Thread Name : "+Thread.currentThread().getName());
                    return e.salary > 50000;
                })
                .map(e->{
                    System.out.println("Map :  "+e.name+" Thread Name : "+Thread.currentThread().getName());
                    return e.name;
                })
                .forEach((e)-> System.out.println("ForEach :  "+e+" Thread Name : "+Thread.currentThread().getName()));
        System.out.println("Time taken with parallel stream "+ (System.currentTimeMillis()-startTime1));

    }
    private static void sequentialExample(){
        // Converting parallel stream to sequential -> .sequential()

        // last is final
        List<Integer> integerList = List.of(1,2,3,4,5,6,7,8,9,10);
        Stream<Integer> doubleStream = integerList.stream()
                .parallel()
                .map(e -> {
                    System.out.println("Map :  "+e+" Thread Name : "+Thread.currentThread().getName());
                    return e ;
                })
                .sequential()
                .filter(e -> {
                            System.out.println("Filter :  "+e+" Thread Name : "+Thread.currentThread().getName());
                            return e >0;
                        }
                )
                .parallel()
                ;
        System.out.println(doubleStream.isParallel());
        System.out.println(doubleStream.toList());
    }

    private static void forEachOrderedExample(){
        //getting ordered output in parallel stream -> forEachOrdered()

        // in case of sorting like operation we can use forEachOrdered

        List<Integer> integerList = List.of(3,5,1,2,6,2,8,4,9);

        integerList.stream()
                .parallel()
                .sorted()
                .forEachOrdered((e)-> System.out.println("ForEachOrdered :  "+e+" Thread Name : "+Thread.currentThread().getName()));

    }

    private static void threadSafetyExample(){
        // Thread safety

        ArrayList<Integer> nums = new ArrayList<>();  // arraylist is not thread safe so take special care while using paraller stream
        // so we can use other data structure like vector that is thread safe or like Use Collections.sychronizedList();

//        for(int i = 0;i<5;i++){
//            nums.clear();
//            Stream.iterate(1,n->n<=20,n->n+1).parallel().forEach(nums::add);
//            System.out.println(nums);
//            System.out.println(nums.size());
//        }

        // ------------------ways to ensure thread safety----------------------------

//        1.  Using forEachOrdered() method----------------------------------------

//        for(int i = 0;i<5;i++){
//            nums.clear();
//            Stream.iterate(1,n->n<=20,n->n+1).parallel().forEachOrdered(nums::add);
//            System.out.println(nums);
//            System.out.println(nums.size());
//        }

//        2. Using Collections.synchronizedList() method--------------------------------------------

//         List<Integer> syncNums = Collections.synchronizedList(new ArrayList<>());

//        for(int i = 0;i<5;i++){
//            syncNums.clear();
//            Stream.iterate(1,n->n<=20,n->n+1).parallel().forEach(syncNums::add);
//            System.out.println(syncNums);
//            System.out.println(syncNums.size());
//        }

 //        3.  Using Thread-safe collection like vector--------------------------------------------------
//        Vector<Integer>  integerVector  = new Vector<>();
//
//        for(int i = 0;i<5;i++){
//            integerVector.clear();
//            Stream.iterate(1,n->n<=20,n->n+1).parallel().forEachOrdered(integerVector::add);
//            System.out.println(integerVector);
//            System.out.println(integerVector.size());
//        }

//        4. Using collect() method but it return a new list

        for(int i = 0;i<5;i++){
            nums.clear();
            List<Integer> ans = Stream.iterate(1,n->n<=20,n->n+1).parallel().collect(Collectors.toList());
            System.out.println(ans);
            System.out.println(ans.size());
        }

    }

    private static void useCaseParallelStream(){
        long startTime1 = System.currentTimeMillis();
        long sequentialSum = LongStream.rangeClosed(1,20000000).sum();
        System.out.println("Sequential sum : "+sequentialSum+" time taken : "+(System.currentTimeMillis()-startTime1));

        long startTime = System.currentTimeMillis();
        long parallelSum = LongStream.rangeClosed(1,20000000).parallel().sum();
        System.out.println("Parallel sum : "+parallelSum+" time taken : "+(System.currentTimeMillis()-startTime));

            }
    public static void main(String[] args) {
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee(101, "Rahul Sharma", 55000, "IT"));
        employeeList.add(new Employee(102, "Priya Verma", 62000, "HR"));
        employeeList.add(new Employee(103, "Amit Singh", 48000, "Finance"));
        employeeList.add(new Employee(104, "Sneha Kapoor", 71000, "Marketing"));
        employeeList.add(new Employee(105, "Vikas Mehta", 53000, "Sales"));
        employeeList.add(new Employee(106, "Anjali Gupta", 68000, "IT"));
        employeeList.add(new Employee(107, "Rohit Jain", 59000, "Support"));
        employeeList.add(new Employee(108, "Neha Arora", 75000, "Management"));
        employeeList.add(new Employee(109, "Karan Malhotra", 46000, "Finance"));
        employeeList.add(new Employee(110, "Pooja Nair", 61000, "HR"));
        employeeList.add(new Employee(111, "Arjun Patel", 72000, "IT"));
        employeeList.add(new Employee(112, "Meera Iyer", 50000, "Operations"));
        employeeList.add(new Employee(113, "Sanjay Rao", 67000, "Sales"));
        employeeList.add(new Employee(114, "Divya Khanna", 58000, "Marketing"));
        employeeList.add(new Employee(115, "Nitin Das", 64000, "Support"));

//        parallelStreamExample(employeeList);
//        sequentialExample();
//        forEachOrderedExample();
        threadSafetyExample();
//        useCaseParallelStream();
    }
}

