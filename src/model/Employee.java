package model;
public class Employee {
    private String name;
    private int age;
    private Department department;

    public Employee(String name, int age, Department department) {
        setName(name);
        setAge(age);
        setDepartment(department);
    }
    @Override
    public String toString() {
        return "Employee: " + name + " | Age: " + age + " | Dept: " + department;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public Department getDepartment(){
        return department;
    }
    public void setAge(int age){
        if(age<0){
            System.out.println("Age can not be negative.");
        }
        else{
        this.age=age;
        }
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

}
