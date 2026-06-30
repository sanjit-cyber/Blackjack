//Importing to access scanner to read input
import java.util.*;
//Test runs the Blackjack class
public class BlackjackRunner{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to online Blackjack simulator!");
        System.out.println("");
        //2 objects created to represent player and dealer
        Blackjack player = new Blackjack(true);
        Blackjack dealer = new Blackjack(false);
        String card;
        int test = 0;
        String play = "Y";
        //loop continues the game based on user's preferance to continue round
        while(play.toUpperCase().equals("Y")){
            //Initialize deck each round
            Blackjack.initialize();
            //p represents player's balance
            int p = 0;
            //d represents dealer's balance
            int d = 0;
            while (player.turn()){
                //Randomly draws a card by choosing a random index to choose from the deck
                int num = (int) (Math.random() * player.getSize());
                card = player.drawCard(num);
                //switch case to modify the balance based on card drawn
                switch(card){
                    //Card drawn is Ace
                    case("A"):
                        System.out.println("You drew Ace. 11 or 1");
                        boolean notValid = true;
                        //loop repeatedly asks user for input until valid input
                        while(notValid){
                            //try catch to prevent program crash upon invalid input type
                            try{
                                test = input.nextInt();
                                input.nextLine();
                                if(test == 1 || test == 11){
                                    notValid = false;
                                }else{
                                    System.out.print("Invalid input. Enter again: ");
                                }
                            }catch(Exception e){
                                System.out.print("Invalid input. Enter again: ");
                                input.nextLine();
                            }
                            
                        }
                        //updates balance and prints it
                        p += test;
                        System.out.println("Your current balance: " + p);
                        break;
                    //Card drawn is Jack
                    case("J"):
                        p += 10;
                        System.out.println("You drew Jack. Your current balance: " + p);
                        break;
                    //Card drawn is Queen
                    case("Q"):
                        p += 10;
                        System.out.println("You drew Queen. Your current balance: " + p);
                        break;
                    //Card drawn is King
                    case("K"):
                        p += 10;
                        System.out.println("You drew King. Your current balance: " + p);
                        break;
                    //Card drawn is a number card
                    default:
                        //use parseInt to convert String number into an int
                        p += Integer.parseInt(card);
                        System.out.println("You drew " + card + ". Your current balance: " + p);
                        break;
                }
                //user loses as balance goes over 21
                if (p > 21){
                    System.out.println("You lost!");
                    //update score (increment dealer's score) and turn
                    dealer.updateScore();
                    player.updateTurn();
                    break;
                }
                //Asks user if they prefer to draw another card
                System.out.println("Hit or Stay: ");
                String t = input.nextLine();
                //loop to validate user input
                while (!t.toLowerCase().equals("stay") && !t.toLowerCase().equals("hit")){
                    System.out.print("Error. Enter again: ");
                    t = input.nextLine();
                }
                //ends user's turn with "stay"
                if (t.toLowerCase().equals("stay")){
                    player.updateTurn();
                    dealer.updateTurn();
                }
            }
            System.out.println("");
            //Dealer is computer
            while (dealer.turn()){
                //dealer randomly picks a card
                System.out.println("Dealer drawing");  
                int num = (int) (Math.random() * dealer.getSize());
                card = dealer.drawCard(num);
                switch(card){
                    case("A"):
                        //dealer analyzes whether to pick 11 or 1 for ace based on current balance
                        if (d + 11 <= 21){
                            d += 11;
                        }else{
                            d += 1;
                        }
                        break;
                    case("J"):
                        d += 10;
                        break;
                    case("Q"):
                        d += 10;
                        break;
                    case("K"):
                        d += 10;
                        break;
                    default:
                        //parseInt to convert string to an int
                        d += Integer.parseInt(card);
                        break;
                }
                System.out.println("Dealer's balance: " + d);
                //Dealer loses if balance goes over 21
                if (d > 21){
                    System.out.println("Dealer lost! You won!");
                    //Player's score increases
                    player.updateScore();
                    dealer.updateTurn();
                    player.updateTurn();
                    break;
                }
                //Dealer stops drawing and ends turn once balance reaches 16+
                if (d >= 16){
                    dealer.updateTurn();
                    player.updateTurn();
                }
            }
            //updates score if both dealer and player didn't go over 21
            if (d <= 21 && p <= 21){
                //Dealer won as more close to 21
                if (d > p){
                    dealer.updateScore();
                    System.out.println("Dealer won");
                //Player won as more close to 21
                }else if (p > d){
                    player.updateScore();
                    System.out.println("Dealer lost! You won!");
                //Ties goes to dealer
                }else{
                    System.out.println("Tie, dealer wins");
                    dealer.updateScore();
                }
            }
            if (p > 21){
                player.updateTurn();
            }else{
                System.out.println("");
            }
            //Prints results of round and total games
            System.out.println("Total Games: " + Blackjack.getTScore() + "; Your Score: " + player.getScore() + "; Dealer: " + dealer.getScore());
            System.out.println("Dealer win stat: " + Math.round((double)dealer.getScore()/Blackjack.getTScore()*100) + "%");
            System.out.println("Player win stat: " + Math.round((double)player.getScore()/Blackjack.getTScore()*100) + "%");
            //Asks user if they want to play another round
            System.out.println("Do you want to play another round?(Y/N)");
            play = input.nextLine();
            //loop to validate input
            while(!play.toUpperCase().equals("Y") && !play.toUpperCase().equals("N")){
                System.out.println("Invalid. Enter Again. (Y or N)");
                play = input.nextLine();
            }
            System.out.println("");
        }
        //Closes scanner
        input.close();
    }
}
