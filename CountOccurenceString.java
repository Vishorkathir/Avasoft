class Main{
    int Countletter(String name,char find){
        int count =0;

        for(int i=0;i<name.length();i++){
            char ch = name.charAt(i);

            if(find == ch){
                count=count+1;
            }
        }

    return count;
    }
}

class CountOccurenceString{
    public static void main(String[] args){
        String name="java";
        char find='a';

        Main obj=new Main();
        int countno = obj.Countletter(name, find);
        System.out.println(countno);
        

    }
}