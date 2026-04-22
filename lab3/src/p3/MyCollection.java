package p3;

//Define a generic interface for maximum generality
public interface MyCollection<E> {
 
 // Adds an element to the collection
 boolean add(E element);
 
 // Removes an element from the collection
 boolean remove(E element);
 
 // Checks if the collection contains a certain element
 boolean contains(E element);
 
 // Returns the number of elements in the collection
 int size();
 
 // Checks if the collection is empty
 boolean isEmpty();
 
 // Removes all elements from the collection
 void clear();
 
 // Returns an array of all elements (optional, general view)
 Object[] toArray();
}
