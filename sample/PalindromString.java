class PalindromString{
    public static void main(String[] args){
        String name = "Madam";
        String rev ="";
        String originalname=name;

        for(int i=name.length()-1;i>=0;i--){
            rev = rev+name.charAt(i);
        }
        if(originalname.equals(rev)){
                    System.out.println("it is palindrom String");
        }
        else{
            System.out.println("it is not a palindrom");
        }
    }
}