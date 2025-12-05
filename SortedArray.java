// import java.util.Arrays;
// class SortedArray{
//     public static void main(String[] args){
//         int arr[] = {2,5,1,4,3};

//         // for(int i=0;i<=arr.length-1;i++){
//         //     if(arr[i]>arr[i+1]){ //2<5
//         //     arr[i]=arr[i+1];
//         //     }
//             System.out.println(Arrays.toString(arr));
//         // }

//         for(int i=0;i<arr.length-1;i++){ //0
//            for(int j=0;j<arr.length-1;j++){
//                 if(arr[j]>arr[j+1]){ 
//                     int temp=arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=temp;
//                 }
               
//            }
//             // System.out.println(arr[i]);
//         }
//      System.out.println(Arrays.toString(arr));
//     }
// }

import java.util.Arrays;

class SortedArray{
    public static void main(String[] args){
        Integer arr[] = {5,2,9,1,4,6};


        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

    //     for(int i=0;i<arr.length-1;i++){ //2
    //         for(int j=0;j<arr.length-1;j++){
    //             if(arr[j]>arr[j+1]){  //5>2
    //             int temp=arr[j];//temp 5
    //             arr[j]=arr[j+1]; //arr[j]  2
    //             arr[j+1] = temp; //arr[j+1] 5     
    //             }
    //         }
    //     }
    // System.out.println(Arrays.toString(arr));
    }
}