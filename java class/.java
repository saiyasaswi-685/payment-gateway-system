public class ref {
    int data = 10;
    void update(ref r1)
    {
         r1.data = r1 .data+50;

    }
    public static void main()
    {
           ref r1 = new ref();
           System.out.printf("%d",r1.data);
          
    }
}
