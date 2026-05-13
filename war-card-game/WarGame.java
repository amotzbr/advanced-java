import java.util.ArrayList;

/* WarGame handles the game with the function main creating one game deck and 2 players deck.
First,the game deck is shuffled, then we deal the cards one by one
to each player,after,the game starts and when one player has
all the cards he decided as the winner of the game
**Important: when War is declared and one player has left less than 3 cards
the war winner and the game winner is the other player.
For example : player 1 has 2 card left so player 2 is the winner(player one cannot complete the war).
*/

public class WarGame {

    public static void main(String[] args) {
        ArrayList<Card> player1Deck = new ArrayList<>();//Creating player 1 deck of cards
        ArrayList<Card> player2Deck = new ArrayList<>();//Creating player 2 deck of cards
        DeckOfCards gameDeck = new DeckOfCards();//Creating game deck of cards
        gameDeck.shuffle();//Shuffle game deck of cards
        gameDeck.dealCards(player1Deck, player2Deck);//deal the cards to players
        gameDeck.playGame(player1Deck, player2Deck);//Playing the  moves of the game
        gameDeck.whoWon(player1Deck, player2Deck);//Winner decider


    }
}

