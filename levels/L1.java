import java.util.*;

public class L1{
    public static void main(String[] args){
        System.out.println("Level 1!");
        boolean play = false;
        Random rand = new Random();
        Scanner scan = new Scanner(System.in);
        String[] notes = {"A", "B", "C", "D", "E", "F", "G"};
        System.out.println("Would you like to play? \nType y for yes or n for no:");
        String user = scan.nextLine();
        if (user.equals("y")){
            play = true;
        }
        while (play == true){
            System.out.println("Finger: " + (rand.nextInt(5)+1));
            System.out.println("Note: " + notes[rand.nextInt(7)]);
            System.out.println("Play again?\nType y for yes or n for no:");
            user = scan.nextLine();
            if (user.equals("n")){
                play = false;
            }

        }

    }
}