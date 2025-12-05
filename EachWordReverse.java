class Main{
    String reverse(String name){

        String reverseing ="";

        String[] spilted = name.split(" ");

        for(String w:spilted){

            String spiltedWord="";

            for(int i=w.length()-1;i>=0;i--){
                spiltedWord = spiltedWord+ w.charAt(i);
            }
            reverseing = reverseing+spiltedWord +" ";
        }
        return reverseing;

    }
}

class EachWordReverse{
    public static void main(String[] args){
        String name="hello java";

        Main obj = new Main();
        String result = obj.reverse(name);
        System.out.println(result);


    }
}