package scheduler;

import java.io.PrintWriter;
import java.util.List;

/**
 * Abstract base class for CPU scheduling algorithms.
 *
 * <p>Subclasses implement the {@link #schedule(List)} method and can use
 * {@link #printResults(String, List, PrintWriter)} to display computed metrics.
 */
public abstract class Scheduler {

  /**
   * Schedules the provided processes and returns an ordered result list with
   * completion time, turnaround time, and waiting time filled in.
   *
   * <p>Implementations must not modify the original list elements; they should
   * operate on copies obtained via {@link Process#copy()}.
   *
   * @param processes the input processes in the order they were provided
   * @return a list of scheduled processes with computed metrics
   */
  public abstract List<Process> schedule(List<Process> processes);

  /**
   * Prints a formatted results table for the given scheduling run to both the
   * console ({@code System.out}) and the supplied {@link PrintWriter}.
   *
   * <p>Output includes per-process CT, TAT, and WT values as well as averages.
   *
   * @param algorithmName display name of the scheduling algorithm
   * @param results       list of processes produced by {@link #schedule(List)}
   * @param writer        destination writer for file output (may be {@code null}
   *                      to skip file output)
   */
  public void printResults(String algorithmName, List<Process> results, PrintWriter writer) {
    String header = String.format(
        "\n=== %s ===\n%-6s %-12s %-12s %-12s %-12s %-12s",
        algorithmName, "PID", "Arrival", "Burst", "CT", "TAT", "WT");
    String separator = "-".repeat(68);

    output(header, writer);
    output(separator, writer);

    double totalWt = 0;
    double totalTat = 0;
    for (Process p : results) {
      String row = String.format(
          "%-6s %-12d %-12d %-12d %-12d %-12d",
          p.getProcessId(),
          p.getArrivalTime(),
          p.getBurstTime(),
          p.getCompletionTime(),
          p.getTurnaroundTime(),
          p.getWaitingTime());
      output(row, writer);
      totalWt += p.getWaitingTime();
      totalTat += p.getTurnaroundTime();
    }

    output(separator, writer);
    int n = results.size();
    if (n == 0) {
      output("No processes to display.", writer);
      return;
    }
    output(String.format("Average Waiting Time    : %.2f", totalWt / n), writer);
    output(String.format("Average Turnaround Time : %.2f", totalTat / n), writer);
  }

  /**
   * Writes a line to both {@code System.out} and the optional writer.
   *
   * @param line   the text to output
   * @param writer optional {@link PrintWriter}; ignored if {@code null}
   */
  private void output(String line, PrintWriter writer) {
    System.out.println(line);
    if (writer != null) {
      writer.println(line);
    }
  }
}
