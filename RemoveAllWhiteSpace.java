class main{
    String Removespace(String name){
        String result="";

       

        for(int i=0;i<name.length();i++){
             char ch = name.charAt(i);
            if(ch!= ' '){
                result = result+ch;
            }
        }
        
return result;
    }
}

class RemoveAllWhiteSpace{
    public static void main(String[] args){
        String name = "kathir      k a t h i r";
        main obj = new main();
        String result = obj.Removespace(name);
        System.out.println(result);
    }
}



// //s is remove the space
