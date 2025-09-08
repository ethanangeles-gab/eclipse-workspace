package PlayingCardsSoli;
import java.util.Scanner;
public class PlayingCard {
	
	public static void main(String[] args) 
	{
		
		// Introduction
		
		Scanner game = new Scanner (System.in);
		System.out.println("Good day and thank you for being here. Are you ready to play?");
		System.out.println("This program will now choose a card from a standard deck of 52.");
		System.out.println("Note: JOKERS NOT INCLUDED!");

		// Gather user input
		
		System.out.print("(🃏) Enter your chosen card: ");
		String card = game.nextLine();
		
		// Extracting index
		
		char symbol_a = Character.toUpperCase(card.charAt(0));
		char symbol_b = Character.toUpperCase(card.charAt(1));
		
		// Condition
		
		switch(symbol_a)
		{
			case 'D':
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Ace of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Ace of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Ace of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Ace of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}
				
				break;
			
			case '2': 
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Two of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Two of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Two of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Two of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}
				
				break;
			
			case '3':
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Three of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Three of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Three of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Three of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}
				
				break;

				
			case '4':
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Four of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Four of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Four of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Four of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}
				
				break;
			
			case '5':
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Five of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Five of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Five of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Five of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}
					
				break;
				
			case '6':
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Six of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Six of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Six of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Six of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}
				
				break;
			
			case '7':
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Seven of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Seven of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Seven of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Seven of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}
				
				break;
			
			case '8':
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Eight of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Eight of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Eight of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Eight of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}
			
				break;
			
			case '9': 
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Nine of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Nine of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Nine of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Nine of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}
		
				break;
			
			case 'X': // X is Roman numeral for 10.
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Ten of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Ten of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Ten of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Ten of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}
	
				break;
			
			case 'J':
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Jack of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Jack of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Jack of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Jack of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}

				break;
			
			case 'Q':
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: Queen of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: Queen of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: Queen of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: Queen of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}

				break;
			
			case 'K':
				
				switch(symbol_b)
					{
					case 'D':
						System.out.println("You chose: King of Diamonds!");
						break;
						
					case 'H':
						System.out.println("You chose: King of Hearts!");
						break;
						
					case 'S':
						System.out.println("You chose: King of Spades!");
						break;
						
					case 'C':
						System.out.println("You chose: King of Clubs!");
						break;
						
					default:
						System.out.println("Invalid card type!");
					}

				break;
			
			default:
				{ 
					System.out.print("Invalid code. Program will now end.");
					System.exit(0); 
				}
				
		}
		
	}
}

