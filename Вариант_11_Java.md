# Контрольная работа по Java - вариант 11

## Часть A. Короткие вопросы

### A1

```text
3345
12
195c
```

В первой строке `1 + 2` вычисляется как сумма чисел, затем начинается конкатенация со строкой. Во второй строке пустая строка сразу переводит операции `+` в конкатенацию. В третьей строке символы складываются как числа: `97 + 98 = 195`, после чего добавляется строка `"c"`.

### A2

Класс не компилируется. Статический метод `add` обращается к нестатическому полю `balance`. Метод следует сделать нестатическим:

```java
void add(int x) {
    balance += x;
    total += x;
}
```

### A3

Ошибки: нельзя создать объект абстрактного класса `Shape`; класс `Circle` не реализует абстрактный метод `area()`.

```java
class Circle extends Shape {
    double r = 1;

    @Override
    double area() {
        return Math.PI * r * r;
    }
}

// В main:
Shape c = new Circle();
```

### A4

Будет выведено:

```text
finally
```

`withdraw` выбрасывает `IllegalArgumentException`, а блок `catch` перехватывает только `ArithmeticException`. Поэтому строки `after` и `end` не выполняются, а исключение продолжает распространяться после выполнения `finally`.

### A5

Строка 1 не компилируется, поскольку в параметрах типа нельзя использовать примитивы. Нужно написать `List<Integer>`.

В строке 3 значение `int` автоматически преобразуется в `Integer`. В строке 4 значение `Integer` преобразуется в `int`. Для обобщённых типов Java требует тип-обёртку `Integer`.

### A6

```text
true
false
```

`equals(Point)` является перегрузкой, а не переопределением `equals(Object)`. Поэтому прямой вызов возвращает `true`, но `List.contains` использует `equals(Object)` и не считает объекты равными.

```java
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof Point)) return false;
    Point other = (Point) obj;
    return x == other.x && y == other.y;
}

@Override
public int hashCode() {
    return 31 * x + y;
}
```

### A7

```text
book cup pen 
```

`reversed()` разворачивает порядок компаратора. Список сортируется по цене от большей к меньшей.

### A8

Будет выведено:

```text
true Ufa
false none
```

Затем `b.get()` выбросит `NoSuchElementException`, так как `b` пустой. `orElse` возвращает запасное значение для пустого `Optional`, а `get` в этом случае вызывает исключение.

## Часть B. Найдите и исправьте ошибки

### 1. Счётчик выданных книг

`issued` объявлен `static`, поэтому общий для всех библиотек. По условию счётчик должен принадлежать объекту `Library`.

```java
private int issued;
```

### 2. Проверка остатка при выдаче

Если книги нет в `stock`, `get` возвращает `null`, который нельзя присвоить переменной типа `int` без ошибки при распаковке. Проверка также должна запрещать выдачу при остатке `0`.

```java
void issue(String title) {
    Integer left = stock.get(title);
    if (left == null || left <= 0) {
        throw new IllegalStateException("Нет в наличии: " + title);
    }
    stock.put(title, left - 1);
    issued++;
}
```

### 3. Отрицательное число экземпляров

`addBook` позволяет добавить отрицательное количество экземпляров. Проверка не позволяет нарушить остаток.

```java
void addBook(String title, int copies) {
    if (copies < 0) {
        throw new IllegalArgumentException("Количество не может быть отрицательным");
    }
    stock.put(title, stock.getOrDefault(title, 0) + copies);
}
```

## Часть C. Практическое задание

Каждый класс следует сохранить в отдельном файле без объявления пакета.

### `Course.java`

```java
import java.util.Objects;

public final class Course {
    private final String code;
    private final String title;
    private final String teacher;
    private final int credits;
    private final int students;

    public Course(String code, String title, String teacher, int credits, int students) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Код курса не должен быть пустым");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название курса не должно быть пустым");
        }
        if (teacher == null || teacher.isBlank()) {
            throw new IllegalArgumentException("Имя преподавателя не должно быть пустым");
        }
        if (credits < 1 || credits > 10) {
            throw new IllegalArgumentException("Число кредитов должно быть от 1 до 10");
        }
        if (students < 0) {
            throw new IllegalArgumentException("Число студентов не может быть отрицательным");
        }

        this.code = code;
        this.title = title;
        this.teacher = teacher;
        this.credits = credits;
        this.students = students;
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public String getTeacher() { return teacher; }
    public int getCredits() { return credits; }
    public int getStudents() { return students; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Course)) return false;
        Course other = (Course) obj;
        return code.equals(other.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}
```

### `Catalog.java`

```java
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
```

### `Main.java`

```java
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();

        Course java = new Course("CS101", "Java Basics", "Ivanova", 5, 28);
        Course algorithms = new Course("CS202", "Algorithms", "Petrov", 6, 24);
        Course databases = new Course("CS203", "Databases", "Ivanova", 5, 19);
        Course networks = new Course("CS301", "Computer Networks", "Sidorov", 4, 17);
        Course testing = new Course("CS204", "Software Testing", "Ivanova", 4, 31);

        catalog.add(java);
        catalog.add(algorithms);
        catalog.add(databases);
        catalog.add(networks);
        catalog.add(testing);

        System.out.println(catalog.getAll());
        System.out.println(catalog.findByCode("CS202"));
        System.out.println(catalog.findByCode("CS999"));
        System.out.println(catalog.titlesByTeacher("Ivanova"));
        System.out.println(catalog.groupByCredits());

        List<Course> copy = catalog.getAll();
        copy.clear();
        System.out.println("Курсов после очистки копии: " + catalog.getAll().size());

        try {
            new Course("", "Bad Course", "Ivanova", 5, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка конструктора: " + e.getMessage());
        }

        try {
            catalog.add(new Course("CS101", "Duplicate", "Petrov", 3, 5));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }

        System.out.println(catalog.remove("CS301"));
        System.out.println(catalog.remove("CS301"));
    }
}
```
