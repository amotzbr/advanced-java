/*Card class creating Cards objects that has value represents the possible cards values between 2-14(ACE)
and the card suit represents the card type ("Hearts", "Diamonds", "Clubs", "Spades") */

public class Card {
    private final int value;//Card number value
    private final String suit;//Card type

    //card constructor receives value and card suit and creating a card with this values
    public Card(int cardValue, String cardSuit) {
        this.value = cardValue;
        this.suit = cardSuit;
    }

    //Returns card value
    public int getValue() {
        return value;
    }

    //Returns card suit
    public String getSuit() {
        return suit;
    }

    //Returns a string represent card value +suit. this function use checkWhichFace function to translate card value to a string
    public String toString() {
        return checkWhichFace() + " of " + this.getSuit();
    }

    //This function translate card value to a string and handling the cases of representation of Jack,Queen,King and Ace
    public String checkWhichFace() {
        switch (this.value) {
            case 11:
                return "Jack";
            case 12:
                return "Queen";
            case 13:
                return "King";
            case 14:
                return "Ace";
            default:
                return String.valueOf(value);
        }


    }


}





