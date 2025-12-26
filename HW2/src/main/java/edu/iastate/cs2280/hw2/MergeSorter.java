/**
 * @author Aariv Patel
 */
package edu.iastate.cs2280.hw2;

public class MergeSorter extends AbstractSorter{

    /**
     * sets sorting array and sets algorithm type
     * @param students array of student objects
     */
    public MergeSorter(Student[] students) {
        super(students);
        this.algorithm = Algorithm.MergeSort.toString();
    }

    /**
     * assembles helper methods to complete a full merge sort, checks to see if the array is empty or only one element.
     */
    @Override
    public void sort(){
        if(students == null || students.length <= 1) return;
        mergeSortRec(0, students.length - 1);
    }


    /**
     * Divides the method and sorts split arrays
     * @param first first index of the array
     * @param last last index of the array
     */
    private void mergeSortRec(int first, int last){
        if(first >= last) return;
        int mid = first + (last - first)/2;
        mergeSortRec(first, mid);
        mergeSortRec(mid + 1, last);
        merge(first, mid, last);

    }


    /**
     * merges split arrays into larger array
     * @param first first index
     * @param middle middle index
     * @param last last index
     */
    private void merge(int first, int middle, int last){
        int size = last - first + 1;
        Student[] temp = new Student[size];
        int i = first;
        int j = middle + 1;
        int k = 0;

        while (i <= middle && j <= last) {
            if(studentComparator.compare(students[i], students[j]) <= 0){
                temp[k++] = students[i++];
            } else {
                temp[k++] = students[j++];
            }
        }

        while (i <= middle) temp[k++] = students[i++];
        while (j <= last) temp[k++] = students[j++];


        for (int t = 0; t < size ; t++) students[first + t] = temp[t];

    }
}
