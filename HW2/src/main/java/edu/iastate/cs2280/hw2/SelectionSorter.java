/**
 * @author Aariv Patel
 */
package edu.iastate.cs2280.hw2;

public class SelectionSorter extends AbstractSorter {
    /**
     * sets algorithm type and takes in array from superclass
     * @param students
     */
    public SelectionSorter(Student[] students) {
        super(students);
        this.algorithm = Algorithm.SelectionSort.toString();
    }

    /**
     * Sorts the algorithm by iterating through the array comparing to a single index, and swapping with indicies that are larger or smaller than the current index and returning the sorted array
     */
    @Override
    public void sort(){
        for (int i = 0; i < students.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < students.length; j++) {
                if(studentComparator.compare(students[j], students[minIndex]) < 0){
                    minIndex = j;
                }
            }

            if(minIndex != i){
                swap(i, minIndex);
            }
        }
    }
}
