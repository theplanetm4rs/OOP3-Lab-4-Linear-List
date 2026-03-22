package exercise2;

public class MyNode<E>
{

	private E element;
	private MyNode<E> next;
	private MyNode<E> prev;
	// constructor - creates a new node with the given element
    // sets next and prev to null because a new node is not linked yet
    public MyNode(E element)
    {
    	// store the data
        this.element = element;   
        this.next = null;         
        this.prev = null;        
    }

    // returns the data stored in this node 
    public E getElement()
    {
        return element;
    }

    // changes the data stored in this node
    public void setElement(E element)
    {
        this.element = element;
    }

    // returns the node that comes after this one
    public MyNode<E> getNext()
    {
        return next;
    }

    // links this node to a new next node
    public void setNext(MyNode<E> next)
    {
        this.next = next;
    }

    // returns the node that comes before this one
    public MyNode<E> getPrev()
    {
        return prev;
    }

    // links this node to a new previous node
    public void setPrev(MyNode<E> prev)
    {
        this.prev = prev;
    }
}
