class MaxMinInArray{
    public static void main(String[] args){
        
        int arr[] = {2,4,1,8,2,3};
        int max=arr[0];
        int min=arr[0];

        for(int i=1;i<=arr.length-1;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("Maximum value is : "+max + " "+" Minimum value is:"+ min);



        // int sum =0;

        // for(int i=0;i<=arr.length-1;i++){  //2
        //     for(int j=0;j<=arr.length-1;j++){  //2 4 1 8
        //         if(i<=j){ //true //false // 2  
        //             sum = arr[i];
        //         }
        //         break;
        //     }
        // }
        // System.out.println(sum);
    }
}