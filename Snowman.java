import java.util.ArrayList;
import java.util.Random;
import java.util.jar.Attributes.Name;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Snowman {
    private String wordToGuess;
    private String userString = "";
    private int wrongLetter = 0;
    ArrayList<String> word = new ArrayList<>();
    Random rand = new Random();

    public Snowman() {
        word.add(new String("Snowflake"));
        word.add(new String("Reindeer"));
        word.add(new String("Hot Chocolate"));
        word.add(new String("Santa"));
        word.add(new String("Presents"));
        word.add(new String("Candy Cane"));
        word.add(new String("Gingerbread"));
        word.add(new String("Christmas Tree"));
        word.add(new String("Ornament"));
        word.add(new String("Ribbon"));
        word.add(new String("Snowman"));
        word.add(new String("Snow Angel"));
        word.add(new String("Wreath"));
        word.add(new String("Holiday"));
        word.add(new String("Elves"));
        word.add(new String("Menorah"));
        word.add(new String("Icicles"));
        word.add(new String("Rudolph"));
        word.add(new String("Sleighbells"));
        word.add(new String("Stockings"));
        word.add(new String("Mistletoe"));
        word.add(new String("Angel"));
        word.add(new String("Carols"));
        word.add(new String("Coal"));
        word.add(new String("Caroling"));
        word.add(new String("Ice Skates"));
        word.add(new String("Mittens"));
        word.add(new String("Nutcracker"));
        word.add(new String("Jingle Bells"));
        word.add(new String("Snowball"));
        word.add(new String("Scarf"));
        word.add(new String("Gingerbread House"));
        word.add(new String("Garland"));
        word.add(new String("Snow Globe"));
        word.add(new String("Sleigh"));
        word.add(new String("Peppermint"));
        word.add(new String("Eggnog"));
        word.add(new String("Sledding"));
        word.add(new String("Skiing"));
        word.add(new String("Wrapping Paper"));
    }

    public void getWord() {
        int a = rand.nextInt(word.size());
        wordToGuess = word.get(a);
    }

    public void setUpStringForUser() {
        int x = 0;
        while (x != wordToGuess.length()) {
            userString = userString + "_";
            x++;
        }
    }

    public String askForInput(String q) {
        String s = (String) JOptionPane.showInputDialog(
                new JFrame(),
                q,
                "Input Dialog",
                JOptionPane.PLAIN_MESSAGE);
        return s;
    }

    public String update() {
        String s = this.askForInput("The Mystery Word has " + wordToGuess.length() + " letters, what is your first guess?");
        int amount = 0;
        while (amount != 7) {
            int x = 0;
            amount = 0;
            while (x < wordToGuess.length()) {
                if (s.equals(wordToGuess.substring(x, x + 1))) {
                    userString = userString.substring(0, x) + s + userString.substring(x + 1);
                    amount++;
                }
                x++;
            }
            if (amount != 0) {
                wrongLetter++;
            }
            return userString;
        }
        return userString;
    }

    public String getUserString() {
        return userString;
    }

    public String test() {
        return wordToGuess;
    }
}
