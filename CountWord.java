class MainMethod{

    int count(String name){
        int count =1;

        for(int i=0;i<name.length();i++){
            char ch = name.charAt(i);

            if((ch == ' ') && (name.charAt(i+1) !=' ')){
                count=count+1;
                // continue;
            }
        }

    return count;
    } 
}

class CountWord{
    public static void main(String[] args){
        String name = "welcome to java";

        MainMethod obj = new MainMethod();
        int counted = obj.count(name);
        System.out.println("Counted words are:"+ counted)  ;
        
    }
}