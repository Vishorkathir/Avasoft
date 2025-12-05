class EvenOrOddArray{
    public static void main(String[] args){
        int arr[] = {4,5,6,7,8,2};

        for(int i=0;i<=arr.length-1;i++){
            if(arr[i]%2==0){
                System.out.println(arr[i] + " is Even number");
            }
            else{
                System.out.println(arr[i]+" is odd number");
            }
        }
    }
}