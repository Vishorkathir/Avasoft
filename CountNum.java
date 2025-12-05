// import java.util.Scanner;
// class CountNum{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter number: ");
//         int num = sc.nextInt();
//         int j=0;

//         // logic 
//         for(int i=0;i<=num.length ;i++){
//             j = 0+i;
//         }
//         System.out.println(j);
//     }
// }
import java.util.Scanner;
class CountNum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number: ");
        int num = sc.nextInt();
        int count =0;
        
        while(num!=0){
           
            num= num/10; //1234 4
            count=count+1;
        }
        System.out.println(count);
    }
}