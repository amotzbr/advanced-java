import java.util.Random;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/*
This class is the base of the game.
It controls every action threw the game
*Creating Deck of cards
*shuffle  Deck of cards
*Dealing cards to both players
*Compare cards to decide who won the round(in case its not a tie)
*Handle war-to decide who won the war (until it is decided in any case).
*Game winner is the player the has all the cards.
*Important rule: if the game goes to war and one of the players has less then 3 cards to add, he will lose the game.
 */
public class DeckOfCards {
    private static final int NUMBER_OF_CARDS = 52;
    private static final int Amount_of_each_type = 13;
    static Random random = new Random();
    private final ArrayList<Card> deck = new ArrayList<>();

    //---------------- Deck of cards constructor ---------------//
    public DeckOfCards() {
        int[] values = {2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14};  //Cards values (ACE is 14)//
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};  // Cards type
        //Creating deck of cards with 52 cards  total and 13 from each type
        for (int count = 0; count < NUMBER_OF_CARDS; count++) {
            deck.add(new Card(values[count % Amount_of_each_type], suits[count / Amount_of_each_type]));
        }
    }

    //-----------------Cards shuffling ----------------------//
    //This function shuffle the cards of the game deck using the function Random//
    void shuffle() {
        for (int firstCard = deck.size() - 1; firstCard > 0; firstCard--) { //Going threw all the cards from end to start
            int secondCard = random.nextInt(firstCard + 1);      //Picking random card to swap with the first card
            Card temp = deck.get(firstCard);                           //Swapping the cards
            deck.set(firstCard, deck.get(secondCard));
            deck.set(secondCard, temp);

        }
    }

    //------------------ Deal cards function --------------//
//Function receives 2 array list represents 2 player decks, and gives each player half of total cards.
    void dealCards(ArrayList<Card> player1, ArrayList<Card> player2) {
        int i = 0;
        while (!deck.isEmpty()) {
            if (i % 2 == 0) {                        //if index is even
                player1.add(deck.remove(0));  //player 1 gets a card

            } else {                                //player 2 gets a card
                player2.add(deck.remove(0));

            }
            i++;
        }
    }

    //------------------- Compare cards function --------------------//
    //Receives 2 decks of both player and comparing the top card
    //If one card has greater value then the other player,both cards will add to the end of the winner deck of cards
    //If cards are equal (case 0) -> move to handleWar function
    void compareCards(ArrayList<Card> playerOneDeck, ArrayList<Card> playerTwoDeck) {
        int result = Integer.compare(playerOneDeck.get(0).getValue(), playerTwoDeck.get(0).getValue());//Which top card is greater
        final int cardOneIsBigger = 1;//case 1 - card 1 has higher value
        final int cardTwoIsBigger = -1;//case 2 - card 2 has higher value
        final int cardsAreEqual = 0;//case 3 - Cards are equal

        switch (result) {
            case cardOneIsBigger:           //player 1 won the round
                JOptionPane.showMessageDialog(null, "Player 1 card: " + playerOneDeck.get(0) + "\n" + "Player 2 card: " + playerTwoDeck.get(0) + "\n" + "Player 1 won the round");
                playerOneDeck.add(playerOneDeck.remove(0));// Removing player 1 top card and adding  him to end of player 1 deck
                playerOneDeck.add(playerTwoDeck.remove(0));// Removing player 2 top card and adding  him to end of player 1 deck
                break;

            case cardTwoIsBigger:         //player 2 won the round
                JOptionPane.showMessageDialog(null, "Player 1 card: " + playerOneDeck.get(0) + "\n" + "Player 2 card: " + playerTwoDeck.get(0) + "\n" + "Player 2 won the round");
                playerTwoDeck.add(playerTwoDeck.remove(0));// Removing player 2 top card and adding  him to end of player 2 deck
                playerTwoDeck.add(playerOneDeck.remove(0));// Removing player 1 top card and adding  him to end of player 2 deck
                break;

            case cardsAreEqual:         //Cards are equal
                JOptionPane.showMessageDialog(null, "Player 1 card: " + playerOneDeck.get(0) + "\n" + "Player 2 card: " + playerTwoDeck.get(0) + "\n" + "War");
                int warSize = Math.min(playerOneDeck.size(), playerTwoDeck.size());//Checking if players have enough cards to war
                handleWar(playerOneDeck, playerTwoDeck, Math.min(warSize, 4));//Go to handleWar function
                break;
        }
    }

    //-------------------- handleWar function ------------------------//
/*The function receives 2 players decks of cards and war size int  which equal 4 if players have enough cards or less if not
  As long as top cards of both players are equal it continue to skip 3 cards put them in the war pile until one player hs no cards
  Or there is a war winner  */
    private void handleWar(ArrayList<Card> playerOneDeck, ArrayList<Card> playerTwoDeck, int warSize) {

        while (true) {//Checking that players have enough cards for war
            if (playerOneDeck.size() < warSize || playerTwoDeck.size() < warSize) {
                if (playerOneDeck.size() > playerTwoDeck.size()) {//If player 2 has not enough cards
                    playerOneDeck.addAll(playerTwoDeck); //Move all player 2 cards to player 1 -player 1 win
                    playerTwoDeck.clear();//Remove all cards from player 2
                } else {   //If player 1 has not enough cards
                    playerTwoDeck.addAll(playerOneDeck);//Move all player 1 cards to player 2 -player 2 win
                    playerOneDeck.clear();//Remove all cards from player 1
                }
                return;//Exit to decide the winner (one of the players has empty deck)
            }//else
            //Both players have enough cards
            ArrayList<Card> warPile = new ArrayList<>();//Creating war pile
            for (int i = 1; i < warSize; i++) {//Adding to war pile 2 cards and compare the third card
                if (!playerOneDeck.isEmpty())
                    warPile.add(playerOneDeck.remove(0));//add player one cards to war pile

                if (!playerTwoDeck.isEmpty())
                    warPile.add(playerTwoDeck.remove(0));//add player two cards to war pile

            }
            if (!playerOneDeck.isEmpty() && !playerTwoDeck.isEmpty()) {
                final int cardOneIsBigger = 1;//case 1 - card 1 has higher value
                final int cardTwoIsBigger = -1;//case 2 - card 2 has higher value
                final int cardsAreEqual = 0;//case 3 - Cards are equal
                int result = Integer.compare(playerOneDeck.get(0).getValue(), playerTwoDeck.get(0).getValue());//Which card has higher value check
                Card playerOneTopCARD = playerOneDeck.get(0);
                Card playerTwoTopCARD = playerTwoDeck.get(0);
                warPile.add(playerOneDeck.remove(0));//add player one  third card to war pile
                warPile.add(playerTwoDeck.remove(0));//add player two  third card to war pile
                switch (result) {
                    case cardOneIsBigger://Player 1 won the war
                        JOptionPane.showMessageDialog(null, "Player 1 card: " + playerOneTopCARD.toString() + "\n" + "Player 2 card: " + playerTwoTopCARD.toString() + "\n" + "Player 1 won the War round");
                        playerOneDeck.addAll(warPile); //add all war pile to player 1
                        return;
                    case cardTwoIsBigger://Player 2 won the war
                        JOptionPane.showMessageDialog(null, "Player 1 card: " + playerOneTopCARD.toString() + "\n" + "Player 2 card: " + playerTwoTopCARD.toString() + "\n" + "Player 2 won the War round");
                        playerTwoDeck.addAll(warPile);//add all war pile to player 2
                        return;
                    case cardsAreEqual://Cards are equal
                        JOptionPane.showMessageDialog(null, "Player 1 card: " + playerOneTopCARD.toString() + "\n" + "Player 2 card: " + playerTwoTopCARD.toString() + "\n" + "war round");
                        warSize += 3;//Increase war size by 3 cards
                        break;
                }

            } else {//End if statement
                return;
            }
        }
    }
//-------------------playGame function --------------------//
/*Function receives 2 players decks of cards and as long as both are not empty its continue to compare the cards
and play the game between players */

    void playGame(ArrayList<Card> player1Deck, ArrayList<Card> player2Deck) {

        while (!player1Deck.isEmpty() && !player2Deck.isEmpty()) {//As long as both players have cards
            compareCards(player1Deck, player2Deck);//Compare the cards(including wars)

        }
    }

    //---------------------------whoWon function --------------------//
//This function gets both players decks of cards and checking who is empty to decide the winner of the game
    void whoWon(ArrayList<Card> player1Deck, ArrayList<Card> player2Deck) {
        if (player1Deck.isEmpty()) {//Player 2 won

            JOptionPane.showMessageDialog(null, "Player 2 won the game");
        } else if (player2Deck.isEmpty()) {//Player 1 won

            JOptionPane.showMessageDialog(null, "Player 1 won the game ");
        }

    }
}




