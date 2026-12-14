import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class Catalog {
    private final Map<String, Course> courses = new HashMap<>();

    public void add(Course x) {
        Objects.requireNonNull(x, "Курс не должен быть null");
        if (courses.containsKey(x.getCode())) {
            throw new IllegalArgumentException("Курс с таким кодом уже есть: " + x.getCode());
        }
        courses.put(x.getCode(), x);
    }

    public Optional<Course> findByCode(String code) {
        return Optional.ofNullable(courses.get(code));
    }

    public boolean remove(String code) {
        return courses.remove(code) != null;
    }

    public List<Course> getAll() {
        return new ArrayList<>(courses.values());
    }

    public List<String> titlesByTeacher(String teacher) {
        return courses.values().stream()
                .filter(course -> course.getTeacher().equals(teacher))
                .sorted(Comparator.comparingInt(Course::getStudents).reversed()
                        .thenComparing(Course::getTitle))
                .map(Course::getTitle)
                .collect(Collectors.toList());
    }

    public Map<Integer, List<Course>> groupByCredits() {
        return courses.values().stream()
                .collect(Collectors.groupingBy(Course::getCredits));
    }
}
