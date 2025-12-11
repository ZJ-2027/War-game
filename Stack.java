
public class Stack 
{
	private Card head = null;
	
	public void push (Card c)
	{
		c.setNext(null);
		if (head != null)
		{
			c.setNext(head);
		}
		head = c;
	}
	
	public Card pop()
	{
		Card c = null;

		if (!isEmpty())
		{
		c = head;
		head = c.getNext();
		}
		return c;

	}
	
	public boolean isEmpty()
	{
		if (head == null)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
	public int countCards() 
	{
	    int count = 0;
	    Card current = head;

	    while (current != null) 
	    {
	        count++;   // counts all cards in given stack;
	        current = current.getNext(); 
	    }
	    
	    return count;
	}
	
}
