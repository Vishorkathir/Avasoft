import java.util.Arrays;
class TwoArrEqualOrNot{
    public static void main(String[] args){
        int arr1[] = {1,2,3,4,5,6};
        int arr2[] = {1,2,3,4,5,9};  

        // int value1[]=0;
        // int value2[]=0;

        // for(int i=0;i<=arr1.length-1;i++){
        //     value1 = arr1[i];
        // }
        // for(int j=0;j<=arr2.length-1;j++){
        //     value2 =arr2[j];
        // }

        if(Arrays.equals(arr1,arr2)){ // arrays.equal(a,b)
            System.out.println("these two arrays are same");
        }else{
            System.out.println("these two are not same");
        }






        // for(int i=0;i<=arr1.length-1;i++){
        //     for(int j=0;j<=arr2.length-1;j++){
        //         if(i==j){
        //             System.out.println("it is equal array");
        //         }
        //         else{
        //             System.out.println("it is not a equal array");
        //         }
        //     }
        // }
    }
}