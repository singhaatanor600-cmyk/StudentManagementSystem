public class Student{
private int id;
private String name;
private int age;
private double cg;

public Student(int id, String name, int age, double cg){
this.id=id;
this.name=name;
this.age=age;
this.cg=cg;
}

public int getId(){
return id;
}

public String getName(){
return name;
}

public int age(){
return age;
}

public double getCG(){
return cg;
}

public void setName(String name){
this.name=name;
}

public void setAge(int age){
this.age=age;
}

public void setCG(double cg){
this.cg=cg;
}

public void display(){
System.out.println("ID: " + this.id + " Name: " + this.name + " age: " + this.age + " CG: " + this.cg);
}
}