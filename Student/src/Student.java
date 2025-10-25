public class Student {
    private int studentNo;
    private String name;
    private String depart;
    private int entryYear;

    public Student(){
        this.studentNo = 0;
        this.name = "unknown";
        this.depart = "undefined";
        this.entryYear = 2025;
    }
    public Student(int studentNo,String name){
        this(studentNo,name,"undefined",2025);


    }
    public Student(int studentNo,String name,String part,int entryYear){
        this.studentNo = studentNo;
        this.name = name;
        this.depart = part;
        this.entryYear = entryYear;

    }
    public void writetheInfo(){
        System.out.println("Student's student no is: "+studentNo);
        System.out.println("Student's name is: "+name);
        System.out.println("Student's depart is: "+depart);
        System.out.println("Student's entry year is: "+entryYear);


    }
}
