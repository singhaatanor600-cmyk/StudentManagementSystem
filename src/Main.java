import java.util.Scanner;

public class Main {
public static void main(String[] args) {
    Scanner scanner=new Scanner(System.in);
StudentManager manager= new StudentManager();

while(true){
System.out.println("Student Management System=====");
System.out.println("1. Add student");
System.out.println("2. View students");
System.out.println("3. Search student");
System.out.println("4. Update student");
System.out.println("5. Delete student");
System.out.println("6. Exit");
System.out.println("Choose option");
int choice=scanner.nextInt();

if(choice==1){
System.out.println("Enter ID: ");
int id=scanner.nextInt();

scanner.nextLine();

System.out.println("Enter name: ");
String name=scanner.nextLine();

System.out.print("Enter age: ");
int age= scanner.nextInt();

System.out.println("Enter cg: ");
double cg= scanner.nextDouble();

Student student= new Student(id, name, age, cg);
manager.addStudent(student);
}

else if(choice==2){
manager.viewStudent();
}

else if(choice==3){
System.out.println("ENter ID to search: ");
int id=scanner.nextInt();
Student student=manager.searchById(id);
if(student==null){
System.out.println("Student not found");
}
else{
student.display();
}
}
else if(choice==4){
System.out.println("Enter ID to update: ");
int id=scanner.nextInt();
scanner.nextLine();
System.out.println("Enter new Name: ");
String name= scanner.nextLine();
System.out.println("Enter new Age: ");
int age=scanner.nextInt();
System.out.println("Enter new marks: ");
double maarks=scanner.nextDouble();
manager.updateStudent(id, name,age, maarks);
}
else if(choice==5){
    System.out.println("Enter id to delete: ");
    int id=scanner.nextInt();
    manager.deleteStudent(id);
}
else if(choice==6){
    System.out.println("Goodbye");
    break;
}
else{
System.out.println("Invalid");
}
}
scanner.close();
}
}
