public class parameterized_constructor {
    public static void main(String args[]){
        student s1 = new student();
        student s2 = new student(101, "John", 85.5);
        System.out.println("Student 1:");
        s1.display();
        System.out.println("\nStudent 2:");
        s2.display();
    }
}

class student{
    int roll;
    String name;
    double marks;
    student(){
        roll = 0;
        name = "No Name";
        marks = 0.0;
    }
    student(int r, String n, double m){
        roll = r;
        name = n;
        marks = m;
    }

    void display(){
        System.out.println("Roll: " + roll);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}
