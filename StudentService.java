import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentService {

    private final ArrayList<Student> students = new ArrayList<>();
    private static final String FILE_NAME = "students.txt";

    public StudentService() {
        loadFromFile();
    }

    // returns false if the id already exists or if saving to file fails
    public boolean addStudent(Student s) {
        if (findById(s.getId()) != null) {
            return false;
        }
        students.add(s);
        if (!saveToFile()) {
            students.remove(s); // undo, because file was not updated
            return false;
        }
        return true;
    }

    public Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public boolean updateStudent(int id, String name, int age, String course) {
        Student s = findById(id);
        if (s == null) {
            return false;
        }
        // keep the old values so we can go back if saving fails
        String oldName = s.getName();
        int oldAge = s.getAge();
        String oldCourse = s.getCourse();

        s.setName(name);
        s.setAge(age);
        s.setCourse(course);

        if (!saveToFile()) {
            s.setName(oldName);
            s.setAge(oldAge);
            s.setCourse(oldCourse);
            return false;
        }
        return true;
    }

    public boolean deleteStudent(int id) {
        Student s = findById(id);
        if (s == null) {
            return false;
        }
        int position = students.indexOf(s);
        students.remove(s);
        if (!saveToFile()) {
            students.add(position, s); // put it back
            return false;
        }
        return true;
    }

    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(new ArrayList<>(students));
    }

    private boolean saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                pw.println(s.toFileString());
            }
            return !pw.checkError();
        } catch (IOException e) {
            System.out.println("Error while saving file: " + e.getMessage());
            return false;
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return; // first run, no file yet
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    String[] parts = line.split(",");
                    if (parts.length != 4) {
                        throw new IllegalArgumentException("expected 4 values");
                    }
                    int id = Integer.parseInt(parts[0].trim());
                    int age = Integer.parseInt(parts[2].trim());
                    Student s = new Student(id, parts[1], age, parts[3]);

                    if (findById(id) != null) {
                        System.out.println("Line " + lineNumber + " skipped: duplicate ID " + id);
                    } else {
                        students.add(s);
                    }
                } catch (IllegalArgumentException e) {
                    
                    System.out.println("Line " + lineNumber + " skipped: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }
}
