class University{  //outer class
    String universityName;
    String location;
    public University(String universityName, String location){
        this.universityName =  universityName;
        this.location = location;
    }
    public void displayUniversityInfo(){
        System.out.println("University Name:"+universityName);
        System.out.println("University Location:"+location);
    }
    class Department{  //Inner class
        String deptName;
        int courses;
        public Department(String deptName, int courses){
            this.deptName = deptName;
            this.courses = courses;
        }
        public void displayDeptInfo(){
            System.out.println("Department Name: "+deptName);
            System.out.println("No of courses: "+courses);
        }
    }
}
public class NestedclassDemo {
    public static void main(String[] args) {
        University u = new University("Aditya University","AndhraPradesh");

        University.Department d1 = u.new Department("CSE", 6);
        University.Department d2 = u.new Department("IT", 5);
        University.Department d3 = u.new Department("AIML", 4);
        System.out.println("University Information:");
        u.displayUniversityInfo();
        
        System.out.println("Departments of Aditya University");
        d1.displayDeptInfo();
        d2.displayDeptInfo();
        d3.displayDeptInfo();
    }
}