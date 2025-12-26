/**
 * @author Aariv Patel
 */
package edu.iastate.cs2280.hw2;

/**
 * This class implements the quicksort algorithm for an array of Student objects.
 * It uses a median-of-three pivot selection strategy to improve performance and
 * avoid worst-case scenarios with already sorted or reverse-sorted data.
 */
public class QuickSorter extends AbstractSorter {
  public QuickSorter(Student[] students) {
    super(students);
    this.algorithm = Algorithm.QuickSort.toString();

  }
  @Override
  public void sort(){
    if(students.length < 2 || students == null ) return;
    quickSortRec(0, students.length-1);
  }


  /**
   *  iterated and sorted the array by choosing pivots at each smaller array and sorting it around that chosen pivot point
   * @param low lowest index of the subarray
   * @param high highest index of the subarray
   */
  private void quickSortRec(int low, int high){
    if(low >= high) return;
    int size = high - low + 1;
    if(size == 2){
      if(studentComparator.compare(students[low], students[high]) > 0){
        swap(low, high);
      }
      return;
    }

    medianOfThree(low, high);
    int pivot = partition(low, high);
    quickSortRec(low, pivot - 1);
    quickSortRec(pivot + 1, high);
  }

  /**
   * Selects a pivot using the median-of-three strategy. It considers the first,
   * middle, and last elements of the subarray, sorts them, and uses the median
   * as the pivot. The pivot is swapped to the second-to-last position (last - 1)
   * to simplify the partition step.
   *
   * @param first The starting index of the subarray.
   * @param last  The ending index of the subarray.
   */


  /**
   * Gets the median of the array between the first index and the last array
   * @param first first index of the array
   * @param last last index of the array
   */
  private void medianOfThree(int first, int last) {
    int mid = first + (last - first) / 2;

    // Sort first, mid, last so that first ≤ mid ≤ last
    if (studentComparator.compare(students[mid], students[first]) < 0) {
      swap(first, mid);
    }
    if (studentComparator.compare(students[last], students[first]) < 0) {
      swap(first, last);
    }
    if (studentComparator.compare(students[last], students[mid]) < 0) {
      swap(mid, last);
    }


    swap(mid, last - 1);
  }

  /**
   * rearranges the current array by chosing a pivot and sorting everything larger or smaller than the pivot and swapping them
   * @param low lowest index
   * @param high highest index
   * @return the integer of the partition pivot
   */
  private int partition(int low, int high) {
    Student pivot = students[high - 1];
    int i = low;
    int j = high - 2;

    while (true) {
      while (i <= j && studentComparator.compare(students[i], pivot) < 0) {
        i++;
      }
      while (j >= i && studentComparator.compare(students[j], pivot) > 0) {
        j--;
      }
      if (i >= j) {
        break;
      }
      swap(i++, j--);
    }
    swap(i, high - 1);
    return i;
  }


}
