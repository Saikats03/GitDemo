class Employee{
    int salary;
    String name;

    public int get_salary(){
        System.out.println("Salary:"+salary);
        return salary;
    }

    public String get_name(){
        System.out.println("Name:"+name);
        return name;
    }

    public void set_name(String n){
        name=n;
    }
}
public class Opps{
    public static void main(String[] args) {
        Employee ob = new Employee();
        ob.set_name("Saikat Sarkar");
        ob.get_name();
        ob.salary = 200000;
        ob.get_salary();
    }
}