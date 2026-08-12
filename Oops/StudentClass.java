package Oops;
public class StudentClass {

    public static class Student{  // Class is like a Structure in C.It is a blue print
        String name;
        int rollno;
        int per;

        public Student(String name,int rollno,int per){  //Costructure of Student class
            this.name = name;
            this.rollno = rollno;
            this.per = per;
        }

        public Student(){

        }
    }

    public static void Print(Student x){
        System.out.println(x.name);
        System.out.println(x.rollno);
        System.out.println(x.per);
    }

    public static void main(String[] args) {
        // Method 1 This running because we create empty constructure
        Student s1 = new Student();  // Object of the student class || Declaration
        s1.name = "Shubham";         // Initialisation
        s1.rollno = 17;
        s1.per = 76;

         // Printing Method 1  
         System.out.println(s1.name); 
         // Printing Method 2: We create a method for printing
         Print(s1);

        // Method 2 with Constructure
        // In this Declaration and Initialisation happens at same time
        Student s2 = new Student("Shubham",57,76); 
        Print(s2);

       
    }
    
}
