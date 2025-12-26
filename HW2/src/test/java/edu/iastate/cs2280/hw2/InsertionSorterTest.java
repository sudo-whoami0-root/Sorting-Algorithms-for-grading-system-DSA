/**
 * @Author Aariv Patel
 */
package edu.iastate.cs2280.hw2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InsertionSorterTest {

    /**
     * creates testing objects for test cases
     */
    @Test
    public void testSortByGPA() {
        Student[] students = {
                new Student(2.5, 60),
                new Student(3.8, 90),
                new Student(3.2, 75)
        };

        InsertionSorter sorter = new InsertionSorter(students);
        sorter.setComparator(0);
        sorter.sort();

        assertEquals(3.8, sorter.students[0].getGpa());
        assertEquals(3.2, sorter.students[1].getGpa());
        assertEquals(2.5, sorter.students[2].getGpa());
    }

    /**
     * credit comparator testing (mode 0)
     */
    @Test
    public void testSortByCredits() {
        Student[] students = {
                new Student(2.5, 60),
                new Student(3.8, 90),
                new Student(3.2, 45)
        };

        InsertionSorter sorter = new InsertionSorter(students);
        sorter.setComparator(1);
        sorter.sort();

        assertEquals(45, sorter.students[0].getCreditsTaken());
        assertEquals(60, sorter.students[1].getCreditsTaken());
        assertEquals(90, sorter.students[2].getCreditsTaken());
    }

    @Test
    public void testEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> {
            Student[] students = {};
            new InsertionSorter(students);
        });
    }

    @Test
    public void testSingleElement() {
        Student[] students = {new Student(3.5, 80)};

        InsertionSorter sorter = new InsertionSorter(students);
        sorter.setComparator(0);
        sorter.sort();

        assertEquals(3.5, sorter.students[0].getGpa());
        assertEquals(80, sorter.students[0].getCreditsTaken());
    }

    @Test
    public void testAlreadySortedByGPA() {
        Student[] students = {
                new Student(4.0, 120),
                new Student(3.5, 100),
                new Student(2.0, 60)
        };

        InsertionSorter sorter = new InsertionSorter(students);
        sorter.setComparator(0);
        sorter.sort();

        assertEquals(4.0, sorter.students[0].getGpa());
        assertEquals(3.5, sorter.students[1].getGpa());
        assertEquals(2.0, sorter.students[2].getGpa());
    }

    @Test
    public void testReverseSortedByGPA() {
        Student[] students = {
                new Student(1.5, 30),
                new Student(2.5, 60),
                new Student(3.5, 90)
        };

        InsertionSorter sorter = new InsertionSorter(students);
        sorter.setComparator(0);
        sorter.sort();

        assertEquals(3.5, sorter.students[0].getGpa());
        assertEquals(2.5, sorter.students[1].getGpa());
        assertEquals(1.5, sorter.students[2].getGpa());
    }

    @Test
    public void testAlreadySortedByCredits() {
        Student[] students = {
                new Student(3.5, 30),
                new Student(2.5, 60),
                new Student(4.0, 90)
        };

        InsertionSorter sorter = new InsertionSorter(students);
        sorter.setComparator(1);
        sorter.sort();

        assertEquals(30, sorter.students[0].getCreditsTaken());
        assertEquals(60, sorter.students[1].getCreditsTaken());
        assertEquals(90, sorter.students[2].getCreditsTaken());
    }

    @Test
    public void testReverseSortedByCredits() {
        Student[] students = {
                new Student(3.5, 90),
                new Student(2.5, 60),
                new Student(4.0, 30)
        };

        InsertionSorter sorter = new InsertionSorter(students);
        sorter.setComparator(1);
        sorter.sort();

        assertEquals(30, sorter.students[0].getCreditsTaken());
        assertEquals(60, sorter.students[1].getCreditsTaken());
        assertEquals(90, sorter.students[2].getCreditsTaken());
    }
}