import java.util.Scanner;
class PrimeOrNot{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value :");
        int val = sc.nextInt();

        int count =0;

        if(val>1){

            for(int i=1;i<=val;i++){ 
                if(val%i==0){
                    count++;
                }

            }

            if(count<=2){
                System.out.println("Prime number");
            }
            else{
                System.out.println("it is not a prime number");
            }

        }
        else{
            System.out.println("It's not a palindrom number");
        }




    }
}