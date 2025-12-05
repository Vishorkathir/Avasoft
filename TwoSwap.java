class TwoSwap{
    public static void main(String[] args){
        int a=10,b=20;
        // swapping before
        System.out.println("swapping before "+a+" "+b);

        // logic temp la store pandrathu
        // int temp=a;
        // a=b;
        // b=temp;
        // System.out.println("swapping after "+ a +" "+ b);

        // logic without temp using addition and subraction

        a=a+b; //10+20 30
        b=a-b; //30-20 10
        a=a-b; //30- 10 20
 System.out.println("swapping after "+ a +" "+ b);
    }
}