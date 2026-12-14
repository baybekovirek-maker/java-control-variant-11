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
