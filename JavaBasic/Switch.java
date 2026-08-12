import java.util.Scanner;
class Switch{
    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);
        int opt;
        System.out.print("Enter option between 1 to 3: ");
        opt = S.nextInt();
        switch(opt){
            case 1:
            System.out.println("One");
            break;
        
        case 2:
        System.out.println("Two");
        break;

        case 3:
        System.out.println("Three");
        break;

        default:
        System.out.println("Wrong Input");
        break;
        
    }
    S.close();
    
    }
}