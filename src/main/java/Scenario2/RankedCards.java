package Scenario2;
import Scenario1.*;

public class RankedCards {
    public static void main(String[] args) {
        // Step 1: Create an array to store 5 Card objects
        Card[] cards = new Card[5];
        // Step 2: Generate 5 random cards and store them in the array
        for (int i = 0; i < cards.length; i++) {cards[i] = new Card();}

        // Print original cards (before any processing)
        System.out.println("Original cards:");
        for (int i = 0; i < cards.length; i++) {
            System.out.println("Position " + i + ": " + cards[i]);
        }
        System.out.println();

        int highestIndex = 0;    // Step 3: Assume the first card is the highest initially

        // Step 4: Loop through the remaining cards to find the highest rank
        for (int i = 1; i < cards.length; i++) {
            if (cards[i].compareTo(cards[highestIndex]) == 1) {highestIndex = i;}
        }

        // Step 5: Swap the highest card with the last card in the array
        Card temp = cards[highestIndex];
        cards[highestIndex] = cards[cards.length - 1];
        cards[cards.length - 1] = temp;

        // Step 6: Print all cards in the array after swapping
        System.out.println("Cards after moving highest rank card to last position:");

        for (int i = 0; i < cards.length; i++) {
            System.out.println("Position " + i + ": " + cards[i]);
        }
    }
}
