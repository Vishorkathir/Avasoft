import java.util.Scanner;

// linear search

class SearchingElementArray{
    public static void main(String[] args){
        int arr[] = {2,3,4,5,6,7};
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value:");
        int val = sc.nextInt();
        boolean flag=false;

        for(int i=0;i<=arr.length-1;i++){
            if(val == arr[i]){
                System.out.println("the searching element is founded in : "+i);
                flag=true;
                break;
            }
        }
        if(flag == false){
            System.out.println("no element found");
        }
    }
}