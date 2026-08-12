import java.util.Scanner;
interface Client{
    void input();
    void output();
}
public class A {
    String name;
    double sal;
    public void input(){
        Scanner r = new Scanner(System.in);
        System.out.print("Enter Username: ");
        name = r.nextLine();
        System.out.print("Enter salary: ");
        sal = r.nextDouble();

        r.close();
    }

    public void output(){
        System.out.println(name+ " " +sal);
    }
    
    public static void main(String[] args) {
        A c = new A();
        c.input();
        c.output();
    }

}
