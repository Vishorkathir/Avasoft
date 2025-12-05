
class MissingNum{
    public static void main(String[] args){
        int arr1[] ={1,2,4,5};
        int sum1=0;
        int sum2=0;
        int missNum=0;

        for(int i=0;i<=arr1.length-1;i++){  //12
            sum1 = sum1+arr1[i];
        }
        System.out.println(sum1);

        for(int j=1;j<=5;j++){
            sum2 = sum2+j;
        }
        System.out.println(sum2);

        missNum = sum2-sum1;
        System.out.println("Missing Number is : "+ missNum);
    }
}