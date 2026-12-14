import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Service {

  public void addStudent(Student student) throws IOException {
    var f = new FileWriter("db.txt", true);
    var b = new BufferedWriter(f);
    b.append(student.ToString());
    b.newLine();
    b.close();
  }

  public Collection<Student> getStudents() throws IOException {
    var ret = new ArrayList<Student>();
    var f = new FileReader("db.txt");
    var reader = new BufferedReader(f);
    String line = "";
    while (true) {
      line = reader.readLine();
      if (line == null)
        break;
      if (line.trim().isEmpty())
        continue;
      ret.add(Student.Parse(line));
    }
    reader.close();
    return ret;
  }

  public Student findStudentByName(String name) throws IOException {
    var students = this.getStudents();
    for (Student current : students) {
      if (current.GetName().equals(name)) {
        return current;
      }
    }
    return null;
  }

  public boolean removeStudent(String name, String surname) throws IOException {
    var students = this.getStudents();
    boolean removed = false;

    var f = new FileWriter("db.txt", false);
    var b = new BufferedWriter(f);

    for (Student current : students) {
      if (current.GetName().equals(name) && current.GetSurname().equals(surname)) {
        removed = true;
        continue;
      }
      b.write(current.ToString());
      b.newLine();
    }

    b.close();
    return removed;
  }
}