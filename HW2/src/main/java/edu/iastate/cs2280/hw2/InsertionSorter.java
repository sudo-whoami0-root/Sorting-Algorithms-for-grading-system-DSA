/**
 * @Author Aariv Patel
 */
package edu.iastate.cs2280.hw2;


public class InsertionSorter extends AbstractSorter {

    /**
     * sets algorithm type and gets main array from abstract sorter class
     * @param student
     */
    public InsertionSorter(Student[] student) {
        super(student);
        this.algorithm = Algorithm.InsertionSort.toString();
    }


    /**
     * iterates from index +1 and compares everything lower than the index to current index and preforms a swap is values are less than the current index
     */
    @Override
    public void sort(){
        for(int i = 1; i < students.length; i++){
            Student key = students[i];
            int j = i - 1;
            while(j >= 0 && studentComparator.compare(students[j], key) > 0){
                students[j + 1] = students[j];
                j--;
            }
            students[j + 1] = key;

        }
    }

}
