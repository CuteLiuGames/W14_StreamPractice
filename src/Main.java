import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Student {
    private int sid;
    private String name;
    private int grade;

    public Student(int sid, String name, int grade) {
        this.sid = sid;
        this.name = name;
        this.grade = grade;
    }

    public int getSid() {
        return this.sid;
    }

    public String getName() {
        return this.name;
    }

    public int getGrade() {
        return this.grade;
    }

    @Override
    public String toString() {
        return "sid: " + sid + ", name: " + name + ", grade: " + grade;
    }


}

public class Main {
    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(111, "A", 70),
                new Student(222, "BB", 90),
                new Student(333, "CCC", 50),
                new Student(444, "DDDD", 80),
                new Student(555, "EEEEE", 55)
        );

        //Collect: Collect Passed Students
        List<Student> passedStudents = students.stream().filter(g -> g.getGrade() >= 60).collect(Collectors.toList());

        System.out.println("Passed: "); // map
        passedStudents.stream().map(Student::getName).forEach(System.out::println);

        Map<Boolean, List<Student>> partitionPassStudent = students.stream().collect(Collectors.partitioningBy(student -> (student.getGrade() >= 60)));

        System.out.println("Partitioned Passed Students: " + partitionPassStudent);


        //Reduce: Calculate Sum and Average.
        int totalGrade = students.stream().map(Student::getGrade).reduce(0, Integer::sum);

        System.out.println("Grade Sum: " + totalGrade);

        double average = (double) totalGrade / students.size();

        System.out.println("Average: " + average);

        //Distinct: remove duplicate items
        List<Integer> grades = List.of(50, 60, 60, 70, 80, 80, 90);

        List<Integer> distinctGrades = grades.stream().distinct().collect(Collectors.toList());

        System.out.println("Distinct Grades: ");
        distinctGrades.forEach(System.out::println);

        //Limit: Select the first 3 elements in the list.
        System.out.println("First 3: ");
        distinctGrades.stream().limit(3).forEach(System.out::println);


        //Combined: top 3 students

        List<Student> top3 = students.stream().sorted((s1, s2) -> Integer.compare(s2.getGrade(), s1.getGrade())).limit(3).collect(Collectors.toList());

        System.out.println("Top 3 Students:");
        top3.forEach(System.out::println);
        System.out.println();


        //Comparison: Pass List with loops.

        //Loops:
        List<Student> passListLoop = new ArrayList<>();

        for(Student s : students){
            if(s.getGrade() >= 60) passListLoop.add(s);
        }

        System.out.println("Using Loops: Passed Students:");
        System.out.println(passListLoop);

        //Streams:

        List<Student> passListStream = students.stream().filter(g -> g.getGrade() >= 60).collect(Collectors.toList());

        System.out.println("Using Streams: Passed Students:"); // map
        System.out.println(passListStream);




    }
}