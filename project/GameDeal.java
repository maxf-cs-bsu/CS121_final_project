// !javac -cp gson-2.8.9.jar:. %
// !java -cp gson-2.8.9.jar:. %<

import java.util.*;
import java.net.*;
import java.io.*;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;


public class GameDeal {
  Scanner input = new Scanner(System.in);

  public static void main(String[] args){
    new GameDeal();
  } // end of main

  public GameDeal(){
    Gson gson = new Gson();    

    boolean keepGoing = true;

    while(keepGoing){
      String response = menu();

      if (response.equals("0")){
        System.out.println("Exiting...");
	keepGoing = false;
      } else if (response.equals("1")){
        System.out.print("Enter Maximum price for a sale: ");
	String maxPrice = input.nextLine();

        String query = "https://www.cheapshark.com/api/1.0/deals?storeID=1&upperPrice=" + maxPrice;
	String result = readStringFromURL(query);
        Game[] games = gson.fromJson(result, Game[].class);
	//ArrayList<Game> games = new ArrayList<>();

        if (games == null || games.length == 0){
          System.out.println("No sales found...");
	} else {
	  boolean keepGoing2 = true;	
	  displayGames(games);

	  while(keepGoing2){
            String gameResponse = gameMenu();
            
            if (gameResponse.equals("0")){
              keepGoing2 = false;
	    } else {
              
	      int gameIndex = Integer.parseInt(gameResponse);
	      if (gameIndex >= 0 && gameIndex < games.length){
                displayGameInfo(games[gameIndex]);
	      } else {
                System.out.println("Invalid selection...");
	      } // end of gameIndex if

	    } // end of gameResponse if
	  } // end of keepGoing2

	  } // end of for
	} else {
        System.out.println("Please enter 0 or 1...");
      } // end of if 
    } // end of while
  } // end of constructor

 // old constructor, not very good.
 
  public String readStringFromURL(String query){
    String result = "";

    try {
      URL url = new URL(query);
      URLConnection connection = url.openConnection();

      connection.setRequestProperty("User-Agent", "GameDeal/Student Project (max.fleck@bsu.edu)");

      InputStreamReader iReader = new InputStreamReader(connection.getInputStream());
      BufferedReader reader = new BufferedReader(iReader); 
      String line;
      while ((line = reader.readLine()) != null){
        result += line + "\n";
      } // end while
      
      reader.close();
      iReader.close();
    } catch (IOException e){
      System.out.println("Something went wrong...");
      e.printStackTrace();
    } // end try
    return result;
  } // end readString


  public void displayGames(Game[] games){
    for (int i = 0; i < games.length; i++){
      Game game = games[i];
      System.out.println(i + ") " + game.title + " - $" + game.salePrice);
    } // end of for
  } // end of display games


  public void displayGameInfo(Game game){
    System.out.println("");
    System.out.println(game.title);
    System.out.println("   On sale for $" + game.salePrice + "- Standard Price $" + game.normalPrice);
    System.out.println("   Savings: " + game.savings + "%");
    System.out.println("   Steam Review Score: " + game.steamRatingText + "(" + game.steamRatingPercent + ") with " + game.steamRatingCount + " reviews!");
    System.out.println("");
  } // end of displayGameInfo

  public String menu(){
    System.out.println("");
    System.out.println("- Steam Sale Fetcher -");
    System.out.println("");
    System.out.println("0) Exit");
    System.out.println("1) Search for a Sale");
    System.out.println("");
    System.out.print("Action: ");
    String response = input.nextLine();

    return response;
  } // end of menu
  
  public String gameMenu(){ 
    System.out.println("");
    System.out.println("- Games on Sale -");
    System.out.println("");
    System.out.println("0) Exit");
    System.out.println("");
    System.out.print("Enter Index of a sale for more info: ");
    String gameResponse = input.nextLine();
	  
    return gameResponse;
  } // end of gameMenu

} // end of GameDeal class

class Game {
  String internalName;
  String title;
  String gameID;
  String salePrice;
  String normalPrice;
  String savings;
  String steamRatingText;
  String steamRatingPercent;
  String steamRatingCount;
  String steamAppID;

} // end of Game
