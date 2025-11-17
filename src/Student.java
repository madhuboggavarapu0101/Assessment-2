import java.util.Scanner;

class S{
    private int rollno;
    private String name;
    private int age;
    private String mail;


    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }
}

public class Student {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);


        System.out.println("Enter Roll number ");
        int rollno = scanner.nextInt();

        System.out.println("Enter Name");
        String name = scanner.next();

        System.out.println("Enter Age");
        int age = scanner.nextInt();

        System.out.println("Enter Mail Id");
        String mail = scanner.next();

        S obj = new S();
        obj.setRollno(rollno);
        obj.setName(name);
        obj.setAge(age);
        obj.setMail(mail);

        System.out.println("Roll Number :" +obj.getRollno());
        System.out.println("Name :" + obj.getName());
        System.out.println("Age :" + obj.getAge());
        System.out.println("Mail :" + obj.getMail());
    }

}
