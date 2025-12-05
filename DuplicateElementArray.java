class DuplicateElementArray{
    public static void main(String[] args){
        int arr[] ={2,3,9,5,3};
        int dup=0;
        boolean flag = false;


        for(int i=0;i<=arr.length-1;i++){
            for(int j=i+1;j<=arr.length-1;j++){
                // System.out.println(arr[i] + " "+ arr[j]);
                if(arr[i] == arr[j]){
                    System.out.println("The duplicate value is : "+arr[i]);
                    flag=true;
                }
            }
        }
        if(flag==false){
            System.out.println("Duplicate value is not found");
        }



        // for(int i=1;i<=arr.length-1;i++){
        //     if(dup == arr[i]){
        //         dup=arr[i];
        //     }
        // }
        // System.out.println("duplicate element is :"+dup);
    }
}