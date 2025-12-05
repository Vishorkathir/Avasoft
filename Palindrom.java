// import java.util.Scanner;
// class Palindrom{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the number: ");
//         int num = sc.nextInt();
//         int rev=0;
//         int Originalnum = num;

//         while(num!= 0){
//             rev=rev*10 + num%10;  // rev =0 *10 num= 1010%10 = 0 
//             num = num/10;
//         }
//         System.out.println(rev);

//         if(Originalnum != rev){
//             System.out.println("Is it not a  palindrom");
//         }else{
//             System.out.println("Is it palindrom");
//         }


//     }
// }
class Palindrom {
  public static void main (String[] args){
    int x=121;
        int rev = 0;
        int original = x;
       while(x != 0){ //121 >0
        rev= rev*10 +x%10; //  121%10 = 1 // 
        x=x/10; // x=121/10 == 12
       }
       if(rev == original){
        System.out.println(rev);
       }
    //    else{
    //     return false;
    //    }
// return true;
    }
}