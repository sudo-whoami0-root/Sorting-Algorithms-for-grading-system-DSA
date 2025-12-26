/**
 * @author Aariv Patel
 */
package edu.iastate.cs2280.hw2;

/**
 * This class orchestrates the process of finding a "median student" from an array
 * of Student objects. It does this by sorting the array twice: once by GPA to find
 * the median GPA, and once by credits taken to find the median number of credits.
 * It then constructs a new Student object with these median values. The class
 * also measures the total time taken for both sorting operations for a specific
 * sorting algorithm.
 */
public class StudentScanner {
  /**
   * A copy of the student data to be processed.
   */
  private final Student[] students;
  /**
   * The sorting algorithm to be used for finding the medians.
   */
  private final Algorithm sortingAlgorithm;
  /**
   * The total time in nanoseconds taken by the two sorting operations.
   */
  protected long scanTime;
  /**
   * The resulting student object with median GPA and median credits.
   */
  private Student medianStudent;

  /**
   * Constructs a StudentScanner. It takes an array of students and the sorting
   * algorithm to use. A deep copy of the students array is made to avoid
   * modifying the original array.
   *
   * @param students The array of students to scan.
   * @param algo  The sorting algorithm to use.
   * @throws IllegalArgumentException if the input students array is null or empty.
   */
  public StudentScanner(Student[] students, Algorithm algo) {
    this.students = students;
    this.sortingAlgorithm = algo;
    this.scanTime = 0L;
    this.medianStudent = null;
  }

  /**
   * Executes the scanning process. It creates an appropriate sorter based on the
   * specified algorithm, sorts the students array by GPA, finds the median GPA,
   * then sorts by credits, and finds the median credits. It calculates the total
   * time and creates the medianStudent.
   */
  public void scan() {
    long startTime = System.nanoTime();

    AbstractSorter gpaSorter = makeSorter(deepCopy(students));
    //gpa condition (order 0)
    gpaSorter.setComparator(0);
    gpaSorter.sort();
    double medianGpa = gpaSorter.getMedian().getGpa();

    AbstractSorter creditSorter = makeSorter(deepCopy(students));
    creditSorter.setComparator(1);
    creditSorter.sort();
    int medianCredits = creditSorter.getMedian().getCreditsTaken();


    this.medianStudent = new Student(medianGpa, medianCredits);
    this.scanTime = System.nanoTime() - startTime;
  }

  /**
   * helper method to help simplify sorting algorithm selection for testing.
   * @param student
   * @return
   */
  private AbstractSorter makeSorter(Student[] student){
    switch (sortingAlgorithm) {
      case SelectionSort:
        return new SelectionSorter(student);
      case InsertionSort:
        return new InsertionSorter(student);
      case MergeSort:
        return new MergeSorter(student);
      case QuickSort:
        return new QuickSorter(student);
      default:
        throw new IllegalStateException("Unsupported algorithm: " + sortingAlgorithm);
    }
  }

  /**
   * helper method to help create a deep copy of student objects
   * @param students
   * @return
   */
  private Student[] deepCopy(Student[] students) {
    Student[] copiedArr = new Student[students.length];
    for(int i = 0; i < students.length; i++){
      copiedArr[i] = students[i];
    }
    return copiedArr;
  }

  /**
   * Returns a formatted string containing the performance statistics of the scan.
   *
   * @return A string with the algorithm name, data size, and total scan time.
   */
  public String stats() {
    return String.format("%-15s %-5d %-10d", sortingAlgorithm, students.length, scanTime);
  }

  /**
   * Gets the calculated median student after a scan has been performed.
   *
   * @return The median student.
   */
  public Student getMedianStudent() {
    return medianStudent;
  }

  /**
   * Provides a string representation of the StudentScanner's result.
   *
   * @return A string indicating the median student profile.
   */
  @Override
  public String toString() {
    return "Median Student: " + medianStudent.toString();
  }
}
