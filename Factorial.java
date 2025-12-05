import java.util.Scanner;

class Factorial{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt();

        int fact = 1;
       
        for(int i=1;i<num;i++){ // 0 1 2 3 4 5
            fact = fact*(i+1);// 1=1*0+1  1
          
        }
        System.out.println(fact);
    }
}