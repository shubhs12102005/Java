public class emp_details {
    int empID;
    String empName;
    int Salary;
    static String OfficeName = "Google";
    char Gradescale;

    emp_details(int id,String empname,int salary){
        if(salary <= 49000){
            Gradescale = 'C';
        }
       else if(salary >= 50000 && salary <= 99000){
            Gradescale = 'B';
        }
     else {
            Gradescale = 'A';
        }
        empID = id;
        empName = empname;
        Salary = salary;
    }

    void display1(){ 
        System.out.println(empID+" "+empName+ " " +Salary+ " " +Gradescale);
    }
    void display2(){ 
        System.out.println(empID+" "+empName+ " " +Salary+ " " +Gradescale+ " "+OfficeName);
    }

    public static void main(String[] args) {
        emp_details s1 = new emp_details(1, "Shubham", 60000);
        emp_details s2 = new emp_details(2, "Neel", 9000);
        emp_details s3 = new emp_details(3, "Nitin", 100000);
        emp_details s4 = new emp_details(4, "Mukesh", 30000);
        emp_details s5 = new emp_details(5, "Whatever", 80000);

        s1.display1();
        s2.display2();
        s3.display2();
        s4.display2();
        s5.display2();
        
    }
}
