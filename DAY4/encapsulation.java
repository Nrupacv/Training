package DAY4;
class Employee
{
    private String name;
    private double salary;
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setSalary(double salary){
        if(salary>0){
            this.salary=salary;
        }
        else{
            System.out.println("Invalid Salary ");
        }
    }
    public double getSalary()
    {
        return salary;
    }
}

public class Encapsulation {
    static void main(String[] args) {

    }
}
