/*

 ## Useful Array Methods in Java

 import java.util.Arrays;

### 1. `Arrays.toString(array)`

- **Use Case:** Converts an array to a readable string.
- **Example:**

int[] numbers = {1, 2, 3};
System.out.println(Arrays.toString(numbers)); // Output: [1, 2, 3]



### 2. `Arrays.sort(array)`

- **Use Case:** Sorts the array in ascending order.
- **Example:**

int[] numbers = {3, 1, 2};
Arrays.sort(numbers);
System.out.println(Arrays.toString(numbers)); // Output: [1, 2, 3]



### 3. `Arrays.binarySearch(array, key)`

- **Use Case:** Searches for a key in a sorted array. Returns the index if found, otherwise a negative value.
- **Example:**

int[] numbers = {1, 2, 3};
int index = Arrays.binarySearch(numbers, 2);
System.out.println(index); // Output: 1



### 4. `Arrays.copyOf(array, newLength)`

- **Use Case:** Copies the array into a new array with the specified length.
- **Example:**

int[] numbers = {1, 2, 3};
int[] copy = Arrays.copyOf(numbers, 5);
System.out.println(Arrays.toString(copy)); // Output: [1, 2, 3, 0, 0]


### 5. `Arrays.fill(array, value)`

- **Use Case:** Fills the array with the specified value.
- **Example:**

int[] numbers = new int[3];
Arrays.fill(numbers, 5);
System.out.println(Arrays.toString(numbers)); // Output: [5, 5, 5]



### 6. `Arrays.equals(array1, array2)`

- **Use Case:** Checks if two arrays are equal in content.
- **Example:**

int[] numbers1 = {1, 2, 3};
int[] numbers2 = {1, 2, 3};
System.out.println(Arrays.equals(numbers1, numbers2)); // Output: true


===================================================================================================


ARRAYLIST

Common ArrayList Methods in Java

 import java.util.Arrays;

1. **Adding Elements**
- `add(E e)` : Adds the specified element to the end of the list.
- `add(int index, E element)` : Inserts the specified element at the specified position in the list.


2. **Accessing Elements**
- `get(int index)` : Returns the element at the specified index.
- `set(int index, E element)` : Replaces the element at the specified position with the specified element.


3. **Removing Elements**
- `remove(int index)` : Removes the element at the specified index.
- `remove(Object o)` : Removes the first occurrence of the specified element from the list.
- `clear()` : Removes all elements from the list.


4. **Size and Capacity**
- `size()` : Returns the number of elements in the list.
- `isEmpty()` : Returns true if the list contains no elements.


5. **Checking for Presence of Elements**
- `contains(Object o)` : Returns true if the list contains the specified element.
- `indexOf(Object o)` : Returns the index of the first occurrence of the specified element.
- `lastIndexOf(Object o)` : Returns the index of the last occurrence of the specified element.


6. **Sublist and Copying**
- `subList(int fromIndex, int toIndex)` : Returns a view of the portion of the list between the specified fromIndex and toIndex.
- `clone()` : Creates a shallow copy of the ArrayList.


7. **Sorting**
- `sort(Comparator<? super E> c)` : Sorts the elements of the list according to the order specified by the provided Comparator.
- `reverse()` : Reverses the order of elements in the list (available through Collections class).


8. **Converting to Array**
- `toArray()` : Converts the ArrayList to an array.
- `toArray(T[] a)` : Converts to an array of a specific type.


9. **Other Utility Methods**
- `addAll(Collection<? extends E> c)` : Adds all the elements from the specified collection to the list.
- `removeAll(Collection<?> c)` : Removes all the elements in the list that are contained in the specified collection.
- `retainAll(Collection<?> c)` : Retains only the elements in the list that are contained in the specified collection.
- `forEach(Consumer<? super E> action)` : Performs the specified action for each element in the list.


*/