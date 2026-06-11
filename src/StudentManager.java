import java.util.ArrayList;

public class StudentManager {
private ArrayList<Student> students = new ArrayList<>();


public void addStudent(Student student){
students.add(student);
System.out.println("Studnent added successfully");
}

public void viewStudent(){
if(students.isEmpty()){
System.out.println("No student found");
return;
}

for(Student student:students){
student.display();
}
}

public Student searchById(int id){
for(Student student: students){
 if(student.getId()==id){
return student;
 }
}
return null;
}

public void deleteStudent(int id){
Student student=searchById(id);

if(student==null){
    System.out.println("student not found");
}
else{
students.remove(student);
System.out.println("Student removed successfully");
}
}

public void updateStudent(int id, String name, int age, double cg){
    Student student=searchById(id);
    if(student==null){
        System.out.println("Student not found");
    }
    else{
        student.setName(name);
        student.setCG(cg);
       student.setAge(age);
       System.out.println("student updated successfully");
    }
}
}
