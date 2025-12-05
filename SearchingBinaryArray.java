import java.util.Scanner;
class SearchingBinaryArray{
    public static void main(String[] args ){
        int arr[]={10,20,30,40,50,60,70,80};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value :");
        int key=sc.nextInt();

        int low = 0; //0
        int high =arr.length-1; //7



//find position 
        while(low<=high){
            // find mid value
        int mid = (low+high)/2; //0+7/2  // 5+7/2
        System.out.println("middle value is :" + mid); //3

        // find equal value
        if(arr[mid]==key){  //40==80 false
            System.out.println("the element is founded"+ mid); 
            break;
        }
        if(key>arr[mid]){  // 80>40
            low = mid+1; // 3+1
        }
        if(key<arr[mid]){
            high=mid-1;
        }

        }   


    }
}