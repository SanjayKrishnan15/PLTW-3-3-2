
public class TileTester
{
  private static String[] tileValues =
  { "lion", "lion",
    "penguin", "penguin",
    "dolphin", "dolphin",
    "fox", "fox",
    "monkey", "monkey",
    "turtle", "turtle" }; 

  public static void main(String[] args)
  {
    Tile[][] gameboard = new Tile[3][4];
    for (int i = 0; i< gameboard.length; i++)
    {
      for (int j = 0; j< gameboard[i].length; j++)
      {
        int index = i * gameboard[i].length + j;
        gameboard[i][j] = new Tile(tileValues[index]);
      }
    }
    for (int i = 0; i < gameboard.length; i++) {
        for (int j = 0; j < gameboard[i].length; j++) {
            System.out.print(gameboard[i][j] + " ");
        }
        System.out.println();
    }
    
  }
}
