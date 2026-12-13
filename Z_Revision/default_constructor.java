public class default_constructor {
    int roll;
    String name;
    double marks;
    boolean status;

    public static void main(String[] args){
        default_constructor obj = new default_constructor();
        System.out.println("Roll: " + obj.roll);
        System.out.println("Name: " + obj.name);
        System.out.println("Marks: " + obj.marks);
        System.out.println("Status: " + obj.status);
    }

}
