public class RepositoryDemo {
    public static void main(String[] args) {

        StudentRepository repo = new StudentRepositoryImpl();
        StudentService service = new StudentService(repo);

        service.addStudent(new Student(1, "Sangeevan"));

        Student student = service.getStudent(1);
        System.out.println(student.getName());
    }
}
