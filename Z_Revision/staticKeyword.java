 class student {
    int roll;
    String name ;
    static String Institute = "Patna university";
    student(int roll ,String name){
        this.roll = roll;
        this.name = name;
    }
    void show(){
        System.out.println("Student roll = "+roll +" Name "+name+" Institute "+Institute);
    }
}

public class staticKeyword{
    public static void main(String args[]){
       student s = new student(10, "uday");
       s.show();

    }
}


/* static keyword:- static keyword is used to create variables and methods that belong to the class rather than to any specific instance of the class */
