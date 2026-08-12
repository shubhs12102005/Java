package Oops;

public class Fraction {

    public static fraction add(fraction f1,fraction f2){
        int numeritor = f1.num*f2.den + f2.num*f1.den;
        int denominator = f1.den * f2.den;
        fraction f3 = new fraction(numeritor, denominator);
        return f3;
    }

   public static int gcd(int num,int den){
    int min = Math.min(num, den);
    for(int i=min;i>=1;i--){
        if(num%i==0 && den%i == 0) return i;
    }
return min;
    }

    public static class fraction{     //Structure in C
        int num;
        int den;

        public fraction(int num,int den){  //Constructure
            this.num = num;
            this.den = den;
            simplify();
        }

         void simplify(){
            int hcf = gcd(num,den);
            num /= hcf;
            den /= hcf;
     }

    }

    public static void main(String[] args) {
        fraction f1 = new fraction(35, 21);
        System.out.println(f1.num+"/"+f1.den);
        fraction f2 = new fraction(7, 3);
        System.out.println(f2.num+"/"+f2.den);
        fraction f3 = add(f1,f2);
        System.out.println(f3.num+"/"+f3.den);

    }

    
}
