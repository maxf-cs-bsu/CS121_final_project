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
    parseJson(result)

    start();

```
### readStringFromURL()
```
take query as URL, open a connection, and put all returned data into a string
```
### start()
```
show all fetched sales with displayGames(); 
while(keepGoing)
  call gameMenu() for UI
  if gameMenu(response = 0)
    keepGoing = false
  else if gameMenu(response = 1)
    prompt user to input the index of the displayed games to get more info (IE: "12) Left 4 Dead 2" "Enter index to get more info on sale: 12")
    displayGameInfo(game[12])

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


