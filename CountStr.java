import java.util.Scanner;
class CountStr{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string: ");
        String str = sc.nextLine();
        String rev = "";
        int count = 0;

        for(int i=0;i<=str.length()-1;i++){
             rev = rev +str.charAt(i);
            count = count+1;
        }
System.out.println(count);
    }
}