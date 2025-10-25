//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        Student student2 = new Student(101,"Betül");
        Student student3 = new Student(202,"Burçin","computer engineering",2023);

        //student1.writetheInfo();
        //student2.writetheInfo();
        student3.writetheInfo();


    }
}