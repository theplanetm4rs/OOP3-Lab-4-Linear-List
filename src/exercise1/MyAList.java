package exercise1;

import java.util.ArrayList;
import java.util.Iterator;

public class MyAList<E> implements Iterable<E>
{
	// internal ArrayList that stores the data
	private ArrayList<E> list;  

    // constructor - creates a new empty MyAList
    public MyAList()
    {
    	// initialize the ArrayList
        list = new ArrayList<>();  
    }

    // adds an item to the end of the list
    public void add(E item)
    {
        list.add(item);
    }

    // adds every element from another MyAList to this list
    public void addAll(MyAList<E> items)
    {
    	// uses the iterator implemented
        for (E item : items)       
        {
            list.add(item);
        }
    }

    // returns the element at the given index
    public E get(int index)
    {
        return list.get(index);
    }

    // removes the element at the given index
    public void remove(int index)
    {
        list.remove(index);
    }

    // replaces the element at the given index with a new item
    public void set(int index, E item)
    {
        list.set(index, item);
    }

    // returns how many elements are in the list
    public int size()
    {
        return list.size();
    }

    // returns true if the list is empty
    public boolean isEmpty()
    {
        return list.isEmpty();
    }

    // returns an object array containing all elements
    public Object[] toArray()
    {
        return list.toArray();
    }

    // removes all elements from the list
    public void clear()
    {
        list.clear();
    }

    // returns an Iterator so we can use enhanced for-loops and manual iteration
    @Override
    public Iterator<E> iterator()
    {
    	// delegate to ArrayList's iterator
        return list.iterator();  
    }

}
