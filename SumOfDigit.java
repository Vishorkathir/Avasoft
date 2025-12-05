import java.util.Scanner;

class SumOfDigit{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbers : ");
        int num = sc.nextInt();
        int rem = 0;
        int add = 0;

        // logic
        while(num!=0){
             rem = num%10;  // 1234 123
             add = rem+add;  // 4+0 = 4  3+4=7
             num=num/10; // 1234 123 12
        }
        System.out.println(add);

    }
}