```mermaid
classDiagram

class GameDeal{
- new GameDeal
+ readStringFromURL()
}

Game --> GameDeal

class Game {
# internalName : String
# title : String
# gameID : String
# salePrice : String
# normalPrice : String
# savings : String
# steamRatingText : String
# steamRatingPercent : String
# steamRatingCount : String
# steamAppID : String

+ displayGames()
+ displayGameInfo()
+ menu() string
+ gameMenu() string

}
```

# Steam Sale Fetcher Tool
# GameDeal
### GameDeal()
```
keepGoing = true;
while keepGoing
  collect input from menu()
  if menu(response = 0)
    keepGoing = false
  else if menu(response = 1)
    user enters maximum price for a sale for filtering
    get String query from CheapShark.com
    result = readFromString(query)

    keepGoing2 = true;
    while(keepGoing2)
      get response from gameMenu
      if response is 0, keepGoing2 = false
      else
        displayGameInfo on the game from response

```
### readStringFromURL()
```
take query as URL, open a connection, and put all returned data into a string
```
### displayGames()
```
for each game in the ArrayList
  print (game's index number, followed by its sale price)
```
### displayGameInfo()
```
given an index for a game from the list
print all info related to the game (salePrice, normalPrice, appID, reviewScore, etc.)
```
# Game
```
set Strings for all data types returned from query (IE: title, salePrice, normalPrice, etc.)
```


