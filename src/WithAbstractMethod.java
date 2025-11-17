abstract class M{
    abstract void show();
}
class N extends M{
    void show(){
        System.out.println("show method implemented abstract method");
    }
}

public class WithAbstractMethod {
    public static void main(String[] args){
        M obj = new N();
        obj.show();
    }
}
