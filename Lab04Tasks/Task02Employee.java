package Lab04Tasks;

public class Task02Employee {
    int ID;
    String name;
    Task02Employee(int ID,String name){
        this.ID = ID;
        this.name = name;
    }
    Task02Employee(Task02Employee employee){
        this.ID = new int;
        this.ID = employee.ID;
        this.name = new String(employee.name);
    }
}
