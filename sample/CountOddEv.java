
   
class CountOddEv{
    public static void main(String[] args){
        int num = 12345678;
         int odd = 0;
        int even = 0;
        int num1=0;
        while(num !=0){
            num1 = num%10;
            if(num1%2==0){
                odd = odd +1;
            }
            else{
                even=even+1;
            }
            num=num/10;
        }
        System.out.println(odd);

    
    }
}