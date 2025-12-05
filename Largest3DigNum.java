class Largest3DigNum{
    public static void main(String[] args){
        int a=100,b=200,c=300;

        // Logic

        if(a>b && a>c){
            System.out.println(a+ " is largest number");
        }
        else if(b>c && b>a){
            System.out.println(b+" second largrest number");
        }
        else{
            System.out.println(c+"third largest number");
        }
    }
}