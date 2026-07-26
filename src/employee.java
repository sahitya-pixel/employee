public class employee {
    private int id;
    private double salary;
    private String name;
    private boolean fullTime;

    employee(int id,double salary,String name,boolean fullTime){
        this.id=id;
        this.salary=salary;
        this.name=name;
        this.fullTime=fullTime;
    }

    public void display(){
        System.out.println(id);
        System.out.println(salary);
        System.out.println(name);
        System.out.println(fullTime);
        System.out.println( );

    }

}
