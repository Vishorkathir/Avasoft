import java.util.Scanner;

class CountEvOdd{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();
        int count1 = 0;
        int count2=0;
        int num1=0;
     

        while(num!=0){
            num1 = num%10; //12345678 
            if(num1%2 == 0){
                count1=count1+1;
            }else{
                count2=count2+1;
            }
            num=num/10;
           
           
        }
        System.out.println("Even count: " + " " + count1);
        System.out.println("odd count :" + " " + count2);
    }
}