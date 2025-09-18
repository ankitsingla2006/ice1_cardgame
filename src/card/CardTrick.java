package card;

/**
 * Modifier: Ankit Singla
 * Student Number: 991818782
 * Date: Sept 17, 2025
 */

import java.util.Scanner;

public class CardTrick {
    public static void main(String[] args) {

        Card[] magicHand = new Card[7];
        String[] suitNames = {"Hearts", "Diamonds", "Clubs", "Spades"};

        // Fill magicHand with 7 random cards
        for (int i = 0; i < magicHand.length; i++) {
            Card c = new Card();
            c.setValue((int)(Math.random() * 13) + 1); // 1–13

            // setSuit(int) should exist in this repo; it sets the internal String suit
            c.setSuit(suitNames[(int)(Math.random() * 4)]);       // 0–3

            magicHand[i] = c;

            // c.getSuit() returns a String (e.g., "Clubs"), so print it directly
            System.out.println(c.getSuit() + " " + c.getValue());
        }

        // Ask user to pick a card
        // Hard-coded Lucky Card instead of asking user
            Card luckyCard = new Card();
            luckyCard.setValue(7);         // pick any number 1–13
            luckyCard.setSuit("Clubs");    // pick any suit ("Hearts","Diamonds","Clubs","Spades")

            System.out.println("\nLucky Card is: " + luckyCard.getSuit() + " " + luckyCard.getValue());

            boolean found = false;
            for (Card c : magicHand) {
               if (c.getValue() == luckyCard.getValue() && c.getSuit().equals(luckyCard.getSuit())) {
               found = true;
        break;
    }
}

        if (found) {
            System.out.println("Your card is in the magic hand! 🎉");
        } else {
            System.out.println("Sorry, your card is not in the magic hand.");
        }
    }
}
