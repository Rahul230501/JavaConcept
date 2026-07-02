package jpamapping;

public class ManytoOne {
}


//The most common association where a single entity row is associated with multiple
// rows of another entity (e.g., one Department has many Employees).The @ManyToOne
// side is almost always the owning side that stores the foreign key column.


//// Owning Side (Many Employees belong to one Department)
//@Entity
//public class Employee {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "department_id")
//    private Department department;
//}





//// Inverse Side (One Department houses many Employees)
//@Entity
//public class Department {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
//    private List<Employee> employees = new ArrayList<>();
//}
