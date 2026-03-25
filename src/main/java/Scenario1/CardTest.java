package Scenario1;

public class CardTest {

    public static void main(String[] args) {

        Card card1 = new Card();
        Card card2 = new Card();

        System.out.println("Generated Cards:");
        System.out.println("Card 1: " + card1);
        System.out.println("Card 2: " + card2);

        System.out.println();

        // Use compareTo() to compare the rank of two cards
        int result = card1.compareTo(card2);

        // Interpret result: 1, -1, or 0
        if (result == 1) {
            System.out.println("Card 1 is higher than Card 2");
        } else if (result == -1) {
            System.out.println("Card 1 is lower than Card 2");
        } else {
            System.out.println("Both cards have the same rank");
        }
    }
}

