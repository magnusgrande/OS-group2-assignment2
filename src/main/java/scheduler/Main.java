package scheduler;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * Entry point for the CPU scheduling simulation.
 *
 * <p>Runs three predefined test cases (or accepts user-provided processes) through
 * each of the three scheduling algorithms: FCFS, SJF, and SRTF. Results are
 * printed to the console and written to {@code results.txt}.
 */
public class Main {

  /** Output file name for written results. */
  private static final String OUTPUT_FILE = "results.txt";

  /**
   * Application entry point.
   *
   * <p>Runs the predefined test cases automatically and then offers the user the
   * option to enter a custom set of processes.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {
    try (PrintWriter writer = new PrintWriter(new FileWriter(OUTPUT_FILE))) {
      runTestCases(writer);
      runUserInput(writer);
    } catch (IOException e) {
      System.err.println("Could not open output file: " + e.getMessage());
    }
    System.out.println("\nResults also written to " + OUTPUT_FILE);
  }

  /**
   * Executes all three predefined test cases for each scheduling algorithm.
   *
   * @param writer the file writer to mirror console output
   */
  private static void runTestCases(PrintWriter writer) {
    // --- Case 1: All processes arrive at time 0 ---
    List<Process> case1 = Arrays.asList(
        new Process("P1", 0, 8),
        new Process("P2", 0, 4),
        new Process("P3", 0, 2),
        new Process("P4", 0, 6),
        new Process("P5", 0, 3));
    runCase("Case 1: All processes arrive at time 0", case1, writer);

    // --- Case 2: One long process followed by short processes ---
    List<Process> case2 = Arrays.asList(
        new Process("P1", 0, 20),
        new Process("P2", 1, 2),
        new Process("P3", 2, 2),
        new Process("P4", 3, 1),
        new Process("P5", 4, 3));
    runCase("Case 2: One long process followed by short processes", case2, writer);

    // --- Case 3: Continuous arrival of short processes ---
    List<Process> case3 = Arrays.asList(
        new Process("P1", 0, 20),
        new Process("P2", 1, 2),
        new Process("P3", 2, 2),
        new Process("P4", 3, 2),
        new Process("P5", 4, 2),
        new Process("P6", 5, 2));
    runCase("Case 3: Continuous arrival of short processes", case3, writer);
  }

  /**
   * Runs all three scheduling algorithms for the given process list.
   *
   * @param title     descriptive title for this test case
   * @param processes input process list
   * @param writer    file writer for output
   */
  private static void runCase(String title, List<Process> processes, PrintWriter writer) {
    String heading = "\n" + "=".repeat(70) + "\n" + title + "\n" + "=".repeat(70);
    System.out.println(heading);
    writer.println(heading);

    Scheduler fcfs = new FCFSScheduler();
    Scheduler sjf = new SJFScheduler();
    Scheduler srtf = new SRTFScheduler();

    fcfs.printResults("FCFS (Non-Preemptive)", fcfs.schedule(processes), writer);
    sjf.printResults("SJF  (Non-Preemptive)", sjf.schedule(processes), writer);
    srtf.printResults("SRTF (Preemptive)", srtf.schedule(processes), writer);
  }

  /**
   * Reads a custom set of processes from standard input and runs all algorithms.
   *
   * @param writer file writer for output
   */
  private static void runUserInput(PrintWriter writer) {
    try (Scanner scanner = new Scanner(System.in)) {
      System.out.println("\n" + "=".repeat(70));
      System.out.print("Enter the number of custom processes (0 to skip): ");

      if (!scanner.hasNextInt()) {
        return;
      }
      int n = scanner.nextInt();
      if (n <= 0) {
        return;
      }

      System.out.println("For each process enter: <ProcessID> <ArrivalTime> <BurstTime>");
      List<Process> processes = new java.util.ArrayList<>();
      for (int i = 0; i < n; i++) {
        System.out.printf("Process %d: ", i + 1);
        String pid = scanner.next();
        int arrival = scanner.nextInt();
        int burst = scanner.nextInt();
        processes.add(new Process(pid, arrival, burst));
      }

      runCase("Custom Input", processes, writer);
    }
  }
}
