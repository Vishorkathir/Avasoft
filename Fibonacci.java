// 0 1   1 2 3 5 8 13 21

class Fibonacci{
    public static void main(String[] args){
        int n1=0,n2=1,sum=0;

        System.out.print(n1+" "+n2);

        for(int i=2;i<10;i++){
           sum=n1+n2; // 0+1  1+1 1+2 2+3 3+5 5+8
           System.out.print(" "+sum); //1 2 3 5 8 13
           n1=n2; // n1=1  n1=1 n1=2 n1=3 n1=5
           n2=sum; // n2=1 n2=2 n2=3 n2=5 n2=8
        }
    }
}