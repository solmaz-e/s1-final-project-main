import java.util.ArrayList;
import java.util.Random;
import java.util.jar.Attributes.Name;
import java.awt.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Snowman extends JPanel {
    private String wordToGuess;
    private String userString = "";
    // private int wrongLetter = 0;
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

        JFrame myFrame = new JFrame();
        myFrame.setSize(300, 300);
        myFrame.add(this);
        myFrame.setVisible(true);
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

    public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        BufferedImage currentImage;
        try {
            currentImage = ImageIO.read(new File("images/snowman_1.jpg")); // Draw the active image at coordinates (0,
                                                                            // 0)
            g2d.drawImage(currentImage, 0, 0, this);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

    public String update() {
        int wrongCount = 0;
        String wrongLettersList = "";
        while (wrongCount < 12 && !userString.equalsIgnoreCase(wordToGuess)) {
            String s = this.askForInput(
                    "Word: " + userString +
                            "Wrong guesses (" + wrongCount + "/12): " + wrongLettersList +
                            "Guess a letter:");
            int x = 0;
            int matchesFound = 0;
            while (x < wordToGuess.length()) {
                String currentLetter = wordToGuess.substring(x, x + 1);
                if (s.equalsIgnoreCase(currentLetter)) {
                    userString = userString.substring(0, x) + currentLetter + userString.substring(x + 1);
                    matchesFound++;
                }
                x++;
            }
            if (matchesFound == 0) {
                wrongCount++;
                wrongLettersList += s.toUpperCase() + " ";
                repaint();

            }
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
