public class Student {

    private final int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive number");
        }
        this.id = id;
        setName(name);
        setAge(age);
        setCourse(course);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public void setName(String name) {
        this.name = checkText(name, "Name");
    }

    public void setAge(int age) {
        if (age < 1 || age > 100) {
            throw new IllegalArgumentException("Age must be between 1 and 100");
        }
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = checkText(course, "Course");
    }

    
    private String checkText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        if (value.contains(",")) {
            throw new IllegalArgumentException(fieldName + " cannot contain a comma");
        }
        return value.trim();
    }

    public String toFileString() {
        return id + "," + name + "," + age + "," + course;
    }

    @Override
    public String toString() {
        return String.format("%-5d %-20s %-5d %-15s", id, name, age, course);
    }
}
