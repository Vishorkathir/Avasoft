import java.util.Random;

class RandomNumberGenerate{
    public static void main(String[] args){
        Random rand = new Random();

        int randnum = rand.nextInt(1000);
        System.out.println(randnum);

        System.out.println("Double:");
        Double randDoub=rand.nextDouble();
        System.out.print(randDoub);
    }
}