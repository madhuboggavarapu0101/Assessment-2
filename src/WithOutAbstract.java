abstract class Ab{
    void show(){
        System.out.println("Non Abstract Method");
    }
}
class Abc extends Ab {
    void showAbc() {
        System.out.println("Child class");
    }
}
public class WithOutAbstract {
    public static void main(String[] args){
        Abc obj = new Abc();
        obj.show();
    }
}
