// Exercise 1: Class’s constructors
// First of all, create a public class ArrayDictionary to represent a dictionary where the keys
// are Integer and the values are String. An additional requirement is that neither keys nor
// values can be null (this is quite important for our implementation). The next step is to define
// what will be the internal representation of a dictionary, this time we will be using two arrays,
// one containing the keys and one containing the values. We will have to ensure both arrays will
// be kept in sync, that is the index of the key is the same as the index of the value it is mapped
// to. A value null in the array of keys means that no value is map at that index.
    // • Implement the public constructor ArrayDictionary (). It creates an empty
    //   dictionary with an initial array size of 100 (filled with null). When reaching the
    //   maximum size of the dictionary, it must be extended by 100.
    // • Implement the public constructor ArrayDictionary (int size). It creates an
    //   empty dictionary with an initial array size of size (filled with null). When reaching
    //   the maximum size of the dictionary, it must be extended by size.

package sof2week03softwarelab;

import java.util.ArrayList;

public class ArrayDictionary {
    Integer[] keys;
    String[] values;
    int growth;
    int capacity;
    int initialSize;

    public ArrayDictionary() {
        capacity = 100;
        growth = 100;
        keys = new Integer[capacity];
        values = new String[capacity];
        initialSize = capacity;
    }

    public ArrayDictionary(int size) {
        capacity = size;
        growth = size;
        keys = new Integer[capacity];
        values = new String[capacity];
        initialSize = size;
    } 
    
    private void resize() {
        capacity += growth;
            
        Integer[] newKeys = new Integer[capacity];
        String[] newValues = new String[capacity];

        for (int i = 0; i < keys.length; i++) {
            newKeys[i] = keys[i];
            newValues[i] = values[i];
        }

        keys = newKeys;
        values = newValues;
    }

    // Exercise 2:
    // Another very useful method to write is String toString(). This will enable us to print
    // the content of the instance using the System.out.print methods. The output should look
    // like {key1:value1, key2:value2,…} or {} is the dictionary is empty. The order of
    // the pairs does not matter.

    public String toString() {
        StringBuilder result = new StringBuilder("{");

        for (int i = 0; i < keys.length; i++) {
            result.append(keys[i] + ":" + values[i]);
            if (i != keys.length - 1) result.append(", ");
        }

        result.append("}");

        return result.toString();
    }

    // Exercise 3:
    // Implement the method String put(Integer key, String value) that adds the
    // pair (key,value) to the dictionary. If the key is already in the dictionary, replaces the previous
    // value with the new one, and returns the old value otherwise returns null.
    // Note: if we have reached the maximum size of the arrays, they must be extended by the
    // appropriate amount (see constructor).

    public String put(Integer key, String value) {
        if (value == null) {
            throw new IllegalArgumentException("Value cannot be null");
        }

        for (int i = 0; i < keys.length; i++) {
            if (keys[i] != null && keys[i].equals(key)) {
                String prev = values[i];
                values[i] = value;
                return prev;
            }   
        }

        for (int i = 0; i < keys.length; i++) {
            if (keys[i] == null) {
                keys[i] = key;
                values[i] = value;
                return null;
            }
        }

        resize();
        return put(key, value);
    }

    // Exercise 4:
    // Implement the following methods:
    //     • int size() which returns the number of elements in the dictionary.
    //     • boolean contains(Integer key) which returns true if the key is in the
    //     dictionary, false otherwise.
    //     • boolean isEmpty() which returns true if the dictionary is empty, false otherwise.
    //     • String get(Integer key) which returns the value mapped to key, null
    //     otherwise.
    //     • String remove(Integer key) which removes the mapping of (key, value) and
    //     returns value if the mapping exists, returns null otherwise.
    //     • boolean equals(Object other) which returns true if other is a dictionary
    //     containing the same mapping pairs. Note the order in which the pairs are stored must
    //     not matter. How efficient is your algorithm?
    //     • void clear() which removes all the mapping in the dictionary. Note the arrays
    //     must be reset to their initial size.
    //     • ArrayList<Integer> keys() which returns the list of keys contained in the
    //     dictionary.
    //     • ArrayList<String> values() which returns the list of values contained in the
    //     dictionary.

    public int size() {
        int count = 0;

        for (int i = 0; i < keys.length; i++) {
            if (keys[i] != null) {
                count++;
            }
        }

        return count;
    }

    public boolean contains(Integer key) {
        if (key == null) {
            return false;
        }

        for (int i = 0; i < keys.length; i++) {
            if (keys[i] != null && keys[i].equals(key)) {
                return true;
            }
        }

        return false;
    }

    public boolean isEmpty() {
        for (int i = 0; i < keys.length; i++) {
            if (keys[i] != null) return false;
        }

        return true;
    }

    public String get(Integer key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        for (int i = 0; i < keys.length; i++) {
            if (keys[i] != null && keys[i].equals(key)) {
                return values[i];
            }
        }

        return null;
    }

    public String remove(Integer key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        for (int i = 0; i < keys.length; i++) {
            if (keys[i] != null && keys[i].equals(key)) {
                String removedValue = values[i];

                keys[i] = null;
                values[i] = null;

                return removedValue;
            }
        }

        return null;
    }

    public boolean equals(Object other) {
        if (this == other) return true;

        if (!(other instanceof ArrayDictionary)) return false;

        ArrayDictionary otherDict = (ArrayDictionary) other;

        if (size() != otherDict.size()) return false;

        for (int i = 0; i < this.keys.length; i++) {
            if (this.keys[i] != null) {
                String value = otherDict.get(this.keys[i]);

                if (value == null || !value.equals(this.values[i])) {
                    return false;
                }
            }
        }

        return true;
    }

    public void clear() {
        keys = new Integer[initialSize];
        values = new String[initialSize];
        capacity = initialSize;
    }

    public ArrayList<Integer> keys() {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < keys.length; i++) {
            if (keys[i] != null) {
                list.add(keys[i]);
            }
        }

        return list;
    }

    public ArrayList<String> values() {
        ArrayList<String> list = new ArrayList<>();

        for (int i = 0; i < values.length; i++) {
            if (keys[i] != null) {  // check keys, not values
                list.add(values[i]);
            }
        }

        return list;
    }

    public static void main(String[] args) {
        ArrayDictionary dict = new ArrayDictionary(2);
        System.out.println(dict.put(4, "height"));
        System.out.println(dict);
    }
}