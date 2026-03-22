package exercise2;

public class MyDList<E>
{

	private MyNode<E> head;
	private MyNode<E> tail;
	private int size;
	// constructor - creates an empty list
    public MyDList()
    {
        head = null;  
        tail = null;
        // list starts empty
        size = 0;      
    }

    // returns the head node
    public MyNode<E> getHead()
    {
        return head;
    }

    // adds a new element to the front of the list
    public void addFirst(E item)
    {
    	// create a new node with the data
        MyNode<E> newNode = new MyNode<>(item);  
        // if list is empty, both head and tail point to the new node
        if (isEmpty())                           
        {
            head = tail = newNode;               
        }
        // new node points forward to current head and current head points backward to new node
        else                                     
        {
            newNode.setNext(head);               
            head.setPrev(newNode);     
            // new node becomes the new head
            head = newNode;                      
        }
        // increase the size counter
        size++;                                  
    }

    // adds a new element to the end of the list
    public void addLast(E item)
    {
    	// create a new node with the data
        MyNode<E> newNode = new MyNode<>(item); 

        // if list is empty both head and tail point to the new node
        if (isEmpty())                           
        {
            head = tail = newNode;               
        }
        // new node points backward to current tail, current tail points forward to new node
        else                                    
        {
            newNode.setPrev(tail);               
            tail.setNext(newNode);
            // new node becomes the new tail
            tail = newNode;                      
        }
        // increase the size counter
        size++;                                  
    }

    // removes and returns the first element in the list
    public E removeFirst()
    {
    	// if empty return null as a safety check
        if (isEmpty())                          
        {
            return null;
        }
        // save the data we are removing
        E item = head.getElement();   
        
        // if this is the only node, the list becomes empty
        if (size == 1)                           
        {
            head = tail = null;                  
        }
        // more than one node, move head pointer forward
        else                                     
        {
            head = head.getNext();  
            // new head has no previous node
            head.setPrev(null);                  
        }
        // decrease the size counter
        size--;
        // return the removed element
        return item;                             
    }

    // removes and returns the last element in the list
    public E removeLast()
    {
    	// if empty return null as a safety check
        if (isEmpty())                           
        {
            return null;
        }
        // save the data we are removing
        E item = tail.getElement();              
        // if this is the only node, list becomes empty
        if (size == 1)                           
        {
            head = tail = null;                  
        }
        // more than one node, move tail pointer backward
        else                                     
        {
            tail = tail.getPrev();
            // new tail has no next node
            tail.setNext(null);                  
        }
        // decrease the size counter
        size--;
        // return the removed element
        return item;                             
    }

    // returns the current number of elements in the list
    public int size()
    {
        return size;
    }

    // returns true if the list has no elements
    public boolean isEmpty()
    {
        return size == 0;
    }
}
