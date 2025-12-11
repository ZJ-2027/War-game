import java.util.Random;
import java.util.Scanner;

public class Wargame 
{
	public static Scanner s = new Scanner(System.in);
	public static final int DECK_SIZE = 52;
	public static final int MAX_PLAYERS = 10;
	public static final int MAX_ROUNDS = 10000;

	
	public static void main(String[] args) 
	{
		int roundCount = 1;
		int numPlayers = 2;
		boolean playing = true;
		Card[] deck = new Card[DECK_SIZE];	
		Stack[] p = new Stack[MAX_PLAYERS];		
		Stack[] w = new Stack[MAX_PLAYERS];		

		makeDeck(deck);
		shuffle(deck);
		//listCards(deck);
		numPlayers = promptPlayers();
		
		String[] pNames = new String[numPlayers];
		getNames(pNames);
		
		deal(deck, p, w,numPlayers);
		
		while (playing)
		{
		checkDecks(p,w,numPlayers, pNames);
		System.out.println("Round " + roundCount + ": \n");
		playCards(p, numPlayers, w, pNames);
		roundCount++;
		if (roundCount >= MAX_ROUNDS)
		{
			playing = false;
			int winner = showCards(p, w, pNames);
			System.out.println("Player " + pNames[winner] + " has won the game");
		}
		else
		{
		playing = !checkWin(pNames);
		}
		}
		for (int x = 0; x < pNames.length;x++)
		{
			if(!pNames[x].equals("Loser")  && roundCount < MAX_ROUNDS)
			{
				System.out.println("Player " + pNames[x] + " has won the game");
			}
		}
		
		
		s.close();
	}
	
	private static int showCards(Stack[] p, Stack[] w, String[] pNames) 
	{
		System.out.println("\nTotal # of Cards remaining in player deck:\n");
		int max = -1;

        for (int i = 0; i < pNames.length; i++) 
        {
            if (!pNames[i].equals("Loser")) 
            {
                int playerCount = p[i].countCards() + w[i].countCards(); //add the cards left in player stack and win stack
                System.out.println(pNames[i] + " has " + playerCount + " cards.");
                if (playerCount > max)
                {
                max = i;
                }
            }
        }
                
		return max;
	}

	private static boolean checkWin(String[] pNames) 
	{
		boolean win = false;
		int alive = 0;
		for (int x = 0; x < pNames.length;x++)
		{
			if(!pNames[x].equals("Loser"))
			{
				alive++;
			}
		}
		
		if (alive == 1)
		{
			win = true;
		}
		return win;
		
	}
	
	private static int battle(Stack[] p, Stack[] w, int a, int b, String[] pNames, int numPlayers)
	{
		int winner = -1;
		int cardCount = 0;
		
		System.out.println("\n******************\nBATTLE\n******************\n");
		
		Card[] bTable = new Card[8];
		int i = 0;
		
		for (int x = 0; x < 8; x+=2)
		{
			checkDecks(p,w,numPlayers,pNames);
			// if players have run out if card in middle they lose
			if (pNames[a].equals("Loser"))
			{
				winner = b;
				System.out.println(pNames[b] + " wins...");
				break;
			}
			else if (pNames[b].equals("Loser"))
			{
				winner = a;
				System.out.println(pNames[a] + " wins...");
				break;
			}
			else
			{
				// if they both have the cards
				bTable[x] = p[a].pop();
	            bTable[x + 1] = p[b].pop();
				System.out.printf("%s: \t%s%c\n",pNames[a],bTable[x].getNumber(),bTable[x].getSuit());
				System.out.printf("%s: \t%s%c\n",pNames[b],bTable[x+1].getNumber(),bTable[x+1].getSuit());
				cardCount += 2;

			}
		} 
		
		if (winner < 0)
		{
			//if a second draw occurs
			if (bTable[6].getValue() == bTable[7].getValue())
			{
				winner = battle(p,w,a,b,pNames,numPlayers);
				System.out.println(pNames[winner] + " wins...");
			}
			else if (bTable[6].getValue() > bTable[7].getValue())
			{
				winner = a;
			}
			else
			{
				winner = b;
			}

		}
		
		for (int x = 0; x < cardCount; x++)
		{
			System.out.println("card " + x + " is " + bTable[x].getNumber());
			w[winner].push(bTable[x]);
		}
		System.out.println(pNames[winner] + " wins...");

		
		return winner;
	}

	private static void getNames(String[] pNames) 
	{
		for (int x = 0; x < pNames.length; x++)
		{
		System.out.println("Name of Player " + (x+1) + ": ");
		pNames[x] = s.nextLine();
		}
	}

	private static int checkDecks(Stack[] p, Stack[] w, int numPlayers, String[] pNames) 
	{
		int active = numPlayers;
		for(int x = 0; x < numPlayers; x++)
		{
			
		if((!pNames[x].equals("Loser")) && (p[x].isEmpty()))
		{
			
		if(!flipStack(w[x],p[x]))
		{
		System.out.println(pNames[x] + " is out of cards. And out of the game.");
		pNames[x] = "Loser";
		pause();
		}
		
		}
		
		}
		return active;
	}

	private static boolean flipStack(Stack w, Stack p)
	{
		boolean cardsPresent = true;
		if (w.isEmpty())
		{
			cardsPresent = false;
		}
		else 
		{
		while (!w.isEmpty())
		{
			p.push(w.pop());
		}
		}
		return cardsPresent;
	}
	
	private static void playCards(Stack[] p, int numPlayers, Stack[] w, String[] pNames) 
	{
		Card[] table = new Card[numPlayers];
		int maxValue = 0;
		int maxIndex = -1;
	    boolean tie = false; 

		
		for (int x = 0; x < numPlayers; x++)
		{
			if (pNames[x].equals("Loser") )
			{
				System.out.printf("--\t");
			}
			else
			{
			table[x] = p[x].pop();
			if (table[x].getValue() > maxValue)
			{
				maxValue = table[x].getValue();
				maxIndex = x;
				tie = false;
			}
			else if (table[x].getValue() == maxValue) 
			{
                tie = true; // A tie is detected between players with the same max value
            }
			
			System.out.printf("%s%c\t\t",table[x].getNumber(), table[x].getSuit());
			}
		}
		System.out.println();
		System.out.printf("Max Card: %s%c - ",table[maxIndex].getNumber(), table[maxIndex].getSuit() );
		System.out.println("Winner: " + pNames[maxIndex]);
		
		if (tie) 
		{
	        System.out.println("It's a tie! Resolving battle...");
	        int winner = battle(p, w, maxIndex, (maxIndex + 1) % numPlayers, pNames, numPlayers); 
	        System.out.println("Winner after battle: " + pNames[winner]);
			pause();
	    } 
		else 
	    {
	        winHand(table, w[maxIndex], pNames); 
	    }
	    
		
	}
	
    private static void pause() 
    {
        System.out.println("Press Enter to continue...");
        s.nextLine(); 
    }

	private static void winHand(Card[] table, Stack winner, String[] pNames) 
	{
		for (int x = 0; x < table.length; x++)
		{
			if (!pNames[x].equals("Loser"))
			{
			winner.push(table[x]);
			}
		}
	}

	private static void deal(Card[] deck, Stack[] p, Stack[] w, int numPlayers) 
	{
		for (int x = 0; x < numPlayers; x++)
		{
			p[x] = new Stack();
			w[x] = new Stack();
			
		}
		int stackIndex = 0;
		for (int index = 0; index < DECK_SIZE; index++)
		{
			p[stackIndex].push(deck[index]);
			stackIndex++;
			if (stackIndex == numPlayers)
			{
				stackIndex = 0;
			}
		}
		
		System.out.println("All cards dealt to players");
	}

	private static int promptPlayers() 
	{
		System.out.println("Welcom to WAR!\n\nHow many players?");
		String response = s.nextLine();
		int r = Integer.parseInt(response);
		while ((r < 2) && (r > MAX_PLAYERS))
		{
			System.out.println("\nBetween 2 and 10, please...\n\nHow many players?");
		}
		return r;
	}

	public static void shuffle(Card[] d)
	{
		Random rand = new Random();

		
		for (int i = 0; i < d.length; i++)
		{
			int randomIndexToSwap = rand.nextInt(d.length);
			Card temp = d[randomIndexToSwap];
			d[randomIndexToSwap] = d[i];
			d[i] = temp;
					
		}
	}
	
	public static void listCards(Card[] d)
	{
		for (int x = 0; x < d.length; x++)
		{
			System.out.println(d[x].getNumber() +  d[x].getSuit()  +  " - " + d[x].getValue());
		}
	}
	
	public static void makeDeck(Card[] d)
	{
		String n = "";
		char suit = ' ';
		int cardIndex = 0;
		for (int s = 0; s <= 3; s++)
		{
			switch(s)
			{
			case 0: // Spade
				suit = (char)'\u2660';
				break;
			case 1: // Diamond
				suit = (char)'\u2666';
				break;
			case 2: // Club
				suit = (char)'\u2663';
				break;
			case 3: // Heart
				suit = (char)'\u2764';
				break;
			}
			
			
			for(int v = 2; v <= 14; v++)
			{
				if(v == 11) 
				{
					n = "J";
				}
				
				else if(v == 12) 
				{
					n = "Q";
				}

				else if(v == 13) 
				{
					n = "K";
				}

				else if(v == 14) 
				{
					n = "A";
				}
				else
				{
					n = "" + v;
				}
				
				d[cardIndex++] = new Card (n,suit,v);
				
			}
		}
	}
	

}
