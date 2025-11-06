import java.util.Arrays;
/**
 * Finds the count, sum, average, maximum, and index of the maximum of myArray
 * @author April Truong, atruong010@student.sdccd.edu
 * @version v1.1
 * @since 10/29/2025
 */
public class ArrayMethods
{
    private int[] myArray = {7,8,8,3,4,9,8,7};

    /**
     * Finds the total number of elements in myArray
     * @return returns the number of elements in myArray
     */
    public int count()
    {
        int count = 0;
        for (int index : myArray)
            count++;
        return count;
    }

    /**
     * Finds the sum of all of the elements in myArray
     * @return the value of all of the elements added (the sum)
     */
    public int sum()
    {
        int sum = 0;
        for (int i = 0; i < myArray.length; i++)
        {
            sum += myArray[i];
        }
        return sum;
    }

    /**
     * Finds the average of the elements in myArray
     * @return average the sum (casted as a double) divided by the count
     */
    public double average()
    {
        double average = (double)sum()/count();
        return average;
    }

    /**
     * Finds the maximum value in myArray
     * 1) creates int max and sets it to first element in myArray
     * 2) for loop runs for every index of myArray
     * 3) if look sees if max is less than an element at index i, if true, max assigned to myArray[i]
     * @return the max number in myArray
     */
    public int findMax()
    {
        int max = myArray[0];
        for (int i = 0; i < myArray.length; i++)
        {
            if (max < myArray[i])
            {
                max = myArray[i];
            }
        }
        return max;
    }

    /**
     * Finds the index of the maximum value in myArray
     * 1) creates int indexMax and assigns it to 0
     * 2) for loop that runs for every index of myArray
     * 3) if method findMax(), which returns the max, is myArray at index i, indexMax assigned to i
     * @return the index of the maximum
     */
    public int findIndexOfMax()
    {
        int indexMax = 0;
        for (int i = 0; i < myArray.length; i++)
        {
            if (findMax() == myArray[i])
            {
                indexMax = i;
            }
        }
        return indexMax;
    }

    /**
     * prints an int array, nicely formatted
     * @param inArray int array to print
     */
    public void print(int[ ] inArray)
    {
        System.out.print("{");
        int i;
        // print elements before the last, separated by commas
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        // print last element. Careful here to handle length 0
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }

    //Lab 7 pt 2
    /**
     * 1) create int index and assign it to -1
     * 2) for loop that starts on the right hand of the array and moves to the left
     * 3) if myArray[i] == key, then index is assigned to i and i assigned to 0 (ends the loop)
     * @param key the number a user wants to find
     * @return the index of the right most number a user inputs
     */
    public int findLast(int key)
    {
        int index = -1;
        for (int i = myArray.length-1; i > 0; i--)
        {
            if (myArray[i] == key)
            {
                index = i;
                i = 0;
            }
        } 
        return index;
    }
    
    /**
     * 1)create int count
     * 2) for loop that iterates for all of the indexes in myArray
     * 3) if statement that increases count each time key (number the user inputs) is equal to an element of myArray at i
     * 4) new array created the holds count amount of elements
     * 4) int index assigned to 0
     * 6) for loop that iterates for all of the indexes in myArray
     * 7) if myArray[i] == key, assign i to newArray[index] and increase index (this places the indexes in correct order and value)
     * @param key the number a user wants to find
     * @return an array with the indexes each time a number a user inputs appears
     */
    public int[] findAll(int key)
    {
        int count = 0;
        for (int i = 0; i < myArray.length - 1; i++)
        {
            if (myArray[i] == key)
            {
                count++;
            }
        }

        int[] newArray = new int[count];
        int index = 0;
        
        for (int i = 0; i < myArray.length - 1; i++)
        {
            if (myArray[i] == key)
            {
                newArray[index] = i;
                index++;
            }
        }
        
        return newArray;
    }

    /**
     * returns an array
     * @return the original array (myArray)
     */
    public int[] getArray()
    {
        return myArray;
    }

    /**
     * Copies myArray to a new array
     * @return a copy of myArray
     */
    public int[] copyArray()
    {
        int [] copyArray = Arrays.copyOf(myArray, myArray.length);
        return copyArray;
    }
    
    /**
     * 1) for loop that iterates for half of the array length
     * 2) int temp created to temparary store inArray element at i
     * 3) first element (index 0) in inArray assigned to last element (index 7)
     * 4) last element assigned to temp, now first and last elements are flipped
     * 5) repeats until it reaches the middle
     * @param inArray the array a user inputs
     * @return an array a user inputs in reverse
     */
    public int[] reverseArray(int[] inArray)
    {
        for (int i = 0; i < inArray.length/2; i++)
        {
            int temp = inArray[i];
            inArray[i] = inArray[inArray.length - 1 - i];
            inArray[inArray.length - 1 - i] = temp;
        }
        
        return inArray;
    }
} 