class main{

      String resulting(String name){
          String result ="";

        for(int i=0;i<name.length();i++){
            char ch =name.charAt(i);

            if((ch >= 'a' && ch <='z')|| (ch >='A' && ch<='Z') || (ch>='0' && ch<='9')){
                result = result + ch;
            }

        }
      return result;

    }}

class RemoveSpecialChar{
    public static void main(String[] args){
         String name= "ka#thir$";
         main obj = new main();
         String result = obj.resulting(name);
         System.out.println(result);
    }
}
