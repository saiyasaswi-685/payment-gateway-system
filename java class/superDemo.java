class father
{
    String fname;
    int age;
    public father(String fname, int age)
    {
        this.fname = fname;
        this.age = age;

    }
    public void displayInfo()
    {
       System.out.println("father name"+fname);
       System.out.println("father age"+age);

    }
    class child extends father{
        String cname;
        int age;
        public child(String fname, int fage,String cname,int cage)
        {
               this.cname = cname;
               this.age = age;

        }
        @Override
        public void displayInfo()
        {
           
        }

    }
}
public class superDemo {
    
}
