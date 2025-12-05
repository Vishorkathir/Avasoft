import java.util.Scanner;
class PalindromStr{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name: ");
        String str = sc.nextLine();
        String originalStr = str;
        String rev = "";

        for(int i=str.length()-1;i>=0;i--){
            rev = rev+str.charAt(i);
        }
        System.out.println(rev);

        if(originalStr.equals(rev)){
            System.out.println("It is palindromString");
        }else{
            System.out.println("It is  not a  palindromString");
        }
    }
}