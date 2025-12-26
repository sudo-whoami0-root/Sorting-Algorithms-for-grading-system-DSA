/**
 * @author Aariv Patel
 */
package edu.iastate.cs2280.hw2;

import java.io.*;
import java.util.*;

/**
 * This class serves as the main driver for the sorting algorithm comparison application.
 * It provides a prompt interface for users to generate or load student data,
 * run four different sorting algorithms (Selection, Insertion, Merge, Quick),
 * and compare their performance based on execution time. The results can be
 * displayed in the console and optionally exported to a CSV file.
 */
public class CompareSorters {

  /**
   * The main entry point of the application. It presents a menu to the user to
   * choose between generating random student data, reading data from a file, or exiting.
   * For each set of data, it runs the sorting algorithms and prints their performance statistics.
   * Should handle InputMismatchExceptions and FileNotFoundExceptions gracefully.
   *
   * @param args Command-line arguments (not used).
   */
  public static void main(String[] args) {
    System.out.println("Sorting Algorithms Performance Analysis using Student Data\n");
    System.out.println("keys:  1 (random student data)  2 (file input)  3 (exit)");
    Scanner scan = new Scanner(System.in);
    Random rand = new Random();

    int trialNum = 1;

    while(true){
      System.out.print("Trial " + trialNum + ": ");
      if(!scan.hasNextInt()) return;
      String choice = scan.nextLine().trim();

      switch(choice){
        case "1":
          try {
            randomStudents(scan, rand);
            trialNum++;
          } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
          }
          break;

        case "2":
          fileHandling(scan);
          trialNum++;
          break;
        case "3":
          System.out.println("Exiting program.");
          scan.close();
          return;
        default:
          System.out.println("Invalid choice. Please enter 1, 2, or 3.");
          break;
      }
    }
  }

  /**
   * helper method to help take in file inputs, throws an exception if the file contents are empty
   * @param sc scanner object
   */
  private static void fileHandling(Scanner sc){
    System.out.print("File name: ");
    String fileName = sc.nextLine().trim();

    try{
      Student[] students = readStudentsFromFile(fileName);
      if(students.length == 0){
        System.out.println("Error: Input file format is incorrect. File is empty or contains no valid student data.");
        return;
      }
      runScanners(sc, students);

    } catch (FileNotFoundException e){
      System.out.println("Error: File not found: " + fileName);
    } catch (Exception e){
      System.out.println("Error: Input file format is incorrect. " + e.getMessage());
    }
  }

  /**
   * goes through each algorithm and preforms a array sort and assembles visual representations of array runtimes
   * @param sc
   * @param students
   */
  private static void runScanners(Scanner sc, Student[] students){
    Algorithm[] alg = Algorithm.values();
    StudentScanner[] scanners = new StudentScanner[alg.length];
    for(int i = 0; i < alg.length; i++){
      scanners[i] = new StudentScanner(students, alg[i]);
      scanners[i].scan();
    }

    System.out.printf("%-15s %-5s %-10s%n", "algorithm", "size", "time (ns)");
    System.out.println("------------------------------------");
    for(StudentScanner s : scanners){
      System.out.println(s.stats());
    }
    System.out.println("------------------------------------");
    System.out.println("Median Student Profile: " + scanners[0].getMedianStudent());
    handleExportOption(sc, scanners);
  }

  /**
   * Handles the user prompt for exporting sorting performance results to a CSV file.
   * This method catches and handles a {@link FileNotFoundException} if the specified
   * output file cannot be created or written to, printing an error message to the console.
   *
   * @param scan     The Scanner object to read user input.
   * @param scanners An array of StudentScanner objects containing the performance stats.
   */
  private static void handleExportOption(Scanner scan, StudentScanner[] scanners) {
    System.out.print("Export results to CSV? (y/n): ");
    String ans = scan.nextLine().trim().toLowerCase();
    if(ans.equals("y")){
      System.out.print("Enter filename for export (e.g., results.csv): ");
      String filename = scan.nextLine().trim();
      try(PrintWriter pw = new PrintWriter(new FileWriter(filename))){
        pw.println("algorithm,size,time(ns)");
        for(StudentScanner s: scanners){
          pw.println(s.stats().replaceAll("\\s+", ","));
        }
        System.out.println("Data exported successfully to " + filename);
      } catch(IOException e){
        System.out.println("Error exporting data: " + e.getMessage());
      }
    }
  }

  /**
   * assigns random students to an array defined by n number of student objects
   * @param sc
   * @param rand
   * @throws IllegalArgumentException
   */
  private static void randomStudents(Scanner sc, Random rand) throws IllegalArgumentException {
    System.out.print("Enter number of random students: ");
    String input = sc.nextLine().trim();
    try{
      int n = Integer.parseInt(input);
      if(n < 1){
        System.out.println("Number of students must be at least 1.");
        return;
      }
      Student[] randStudents = generateRandomStudents(n, rand);
      runScanners(sc, randStudents);

    } catch(NumberFormatException e){
      System.out.println("Invalid number. Please enter an integer.");
    }
  }

  /**
   * Generates an array of Student objects with random GPA and credit values.
   *
   * @param numStudents The number of random students to generate.
   * @param rand        The Random object to use for generating values.
   * @return An array of randomly generated Student objects.
   * @throws IllegalArgumentException if numStudents is less than 1.
   */
  public static Student[] generateRandomStudents(int numStudents, Random rand){
    Student[] randomStudents = new Student[numStudents];

    for(int i = 0; i < numStudents; i++){
      double gpa = Math.round(rand.nextDouble() * 400) / 100.0;
      int credits = rand.nextInt(121);
      randomStudents[i] = new Student(gpa, credits);
    }
    return randomStudents;
  }

  /**
   * Reads student data from a text file. Each line of the file should contain a
   * GPA (double) followed by credits taken (int), separated by whitespace.
   *
   * @param filename The name of the file to read from.
   * @return An array of Student objects created from the file data.
   * @throws FileNotFoundException    if the specified file does not exist.
   * @throws InputMismatchException   if the file content is not in the expected format
   * (e.g., non-numeric data, empty file).
   */
  private static Student[] readStudentsFromFile(String filename) throws FileNotFoundException, Exception {
    List<Student> list = new ArrayList<>();
    File file = new File(filename);
    Scanner fileScanner = new Scanner(file);

    while(fileScanner.hasNextLine()){
      String line = fileScanner.nextLine().trim();
      if(line.isEmpty()) continue;
      String[] slice = line.split("\\s+");
      if(slice.length != 2){
        fileScanner.close();
        throw new Exception("File format error: Invalid GPA format. Expected a double.");
      }
      double gpa;
      int creds;
      try{
        gpa = Double.parseDouble(slice[0]);
      } catch(NumberFormatException e){
        fileScanner.close();
        throw new Exception("File format error: Invalid GPA format. Expected a double.");
      }
      try{
        creds = Integer.parseInt(slice[1]);
      } catch(NumberFormatException e){
        fileScanner.close();
        throw new Exception("File format error: Invalid credits format. Expected an integer.");
      }
      list.add(new Student(gpa, creds));
    }
    fileScanner.close();
    return list.toArray(new Student[list.size()]);
  }
}