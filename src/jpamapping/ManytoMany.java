package jpamapping;

public class ManytoMany {
}


//This mapping links multiple rows of one table to multiple rows of another
// (e.g., Students enrolling in multiple Courses). It requires an intermediate
// junction table to map the IDs.

// Owning Side
//@Entity
//public class Student {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
//    @JoinTable(
//            name = "student_course",
//            joinColumns = @JoinColumn(name = "student_id"),
//            inverseJoinColumns = @JoinColumn(name = "course_id")
//    )
//    private Set<Course> courses = new HashSet<>();
//}







// Inverse Side

//@Entity
//public class Course {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToMany(mappedBy = "courses")
//    private Set<Student> students = new HashSet<>();
//}

