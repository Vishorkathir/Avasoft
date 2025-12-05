class Palindrom{
    public static void main(String[] args){
        int num = 221;
        int originalnum = num;
        int rev =0;

        while(num>0){
            rev = rev*10 + num%10;
            num=num/10;
        }
        if(originalnum == rev){
            System.out.println("It is Palindrom");
        }
        else{
            System.out.println("It is not a palindrom");
        }
    }
}