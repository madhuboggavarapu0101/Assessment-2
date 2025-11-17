class A {
    int x;

    public A(int x) {
        this.x = x;
        System.out.println("Calling A Constructor");
    }

    public void displayA() {
        System.out.println("Value OF X = " + x);
    }
}
class B extends A{
    int y;
    public B(int x, int y){
        super(x);
        this.y = y;
        System.out.println("Calling B constructor");
    }
    public void displayB(){
        super.displayA();
        System.out.println("Value OF Y = " + y);
    }

}
public class SuperKeyword {
    public static void main(String[] args){
        B object = new B(20,30);

        object.displayB();
    }
}
