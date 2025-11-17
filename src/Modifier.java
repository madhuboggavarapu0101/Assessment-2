class AccessModi {
    public String name;
    private int age;
    protected int salary;
    int d;

    public AccessModi(String name, int age, int salary, int d) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.d = d;
    }

    public void printAccessModi() {
        System.out.println("Name " + this.name);
        System.out.println("Age " + this.age);
        System.out.println("Salary" + this.salary);
        System.out.println("Defult " + this.d);
    }
}
public class Modifier {
    public static void main(String[] args){
        AccessModi accessModi = new AccessModi("madhu",30,3000000,90);

        accessModi.printAccessModi();
    }
}

