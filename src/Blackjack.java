import java.util.*;
//Class stores info about player objects in Blackjack game
public class Blackjack{
    private int score;
    private boolean isPlayer;
    //Static variable to keep track of total games
    private static int totalGames = 0;
    //Static list to use a common deck for both the dealer and player
    private static ArrayList<String> deck = new ArrayList<>();
    private static int deckSize;
    
    //Initialize deck
    public static void initialize(){
        for (int i = 1; i <= 4; i++){
            deck.add("A");
            for (int j = 2; j <= 10; j++){
                deck.add("" + j);
            }
            deck.add("J");
            deck.add("Q");
            deck.add("K");
        } 
        deckSize = deck.size();
    }
    
    //Constructer initialize Blackjack objects
    public Blackjack(boolean isPlayer){
        this.score = 0;
        this.isPlayer = isPlayer;
    }
    //updates Score
    public void updateScore(){
        score++;
        totalGames++;
    }
    //Access method for total games
    public static int getTScore(){
        return totalGames;
    }
    //Access method for individual player scores
    public int getScore(){
        return score;
    }
    //Access method for determining turn
    public boolean turn(){
        return isPlayer;
    }
    // Draws a card from the deck
    public String drawCard(int index){
        String temp = deck.get(index);
        deck.remove(index);
        deckSize--;
        return temp;
    }
    //Access method for getting size of the deck
    public int getSize(){
        return deckSize;
    }
    //Modifies and updates the turn of a player
    public void updateTurn(){
        isPlayer = !isPlayer;
    }
}

