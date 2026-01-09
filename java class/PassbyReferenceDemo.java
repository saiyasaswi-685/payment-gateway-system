class Test{
    int x;
    public Test(int x){
        this.x = x;
    }
}
class Modify{
    public void update(Test t){
        t.x = 20;

    }
}
public class PassbyReferenceDemo {
    public static void main(String[] args) {
        Test t1 = new Test(10);
        Modify m = new Modify();
        System.out.println("Before call update: x= "+t1.x);
        m.update(t1);
        System.out.println("After calling update: x= "+t1.x);
    }
}