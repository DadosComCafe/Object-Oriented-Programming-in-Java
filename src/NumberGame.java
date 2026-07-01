import java.util.Scanner;

public class NumberGame {

    public static void main(String [] args) {
        int randomNumber = (int) (Math.random() * 100) + 1;
        boolean hasWon = false;

        System.out.println("I've randomly chosen a number between 1 and 100.");
        System.out.println("Try to guess it");
        //System.out.println(randomNumber);

        Scanner scanner = new Scanner(System.in);
        for (int i = 10; i > 0; i --) {
            System.out.println("You've " + i + " guess(es) left! Choose again! ");
            int guess = scanner.nextInt();

            if (randomNumber < guess) {
                System.out.println("It's smaller than " + guess + " guess.");
            }
            //if (randomNumber > guess) {
            else if (randomNumber > guess){
                System.out.println("It's bigger than " + guess + " guess.");
            }
            //if (randomNumber == guess) {
            else{
                hasWon = true;
                break;
            }
        }
        if (hasWon){
            System.out.println("You Win!");
        } else{
            System.out.println("Game over! You Lose!");
            System.out.println("The number was: " + randomNumber + "!");
        }
    }
}
