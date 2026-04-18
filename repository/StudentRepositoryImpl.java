import java.util.HashMap;
import java.util.Map;

public class StudentRepositoryImpl implements StudentRepository {
    private Map<Integer, Student> database = new HashMap<>();

    public void save(Student student) {
        database.put(student.getId(), student);
    }

    public Student findById(int id) {
        return database.get(id);
    }

}
