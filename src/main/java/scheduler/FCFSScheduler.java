package scheduler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * First Come First Serve (FCFS) non-preemptive CPU scheduling algorithm.
 *
 * <p>Processes are executed in the order they arrive in the ready queue.
 * When multiple processes arrive at the same time, they are served in the
 * order they appear in the input list. The CPU is never taken away from a
 * running process.
 */
public class FCFSScheduler extends Scheduler {

  /**
   * Schedules processes using the FCFS (non-preemptive) algorithm.
   *
   * @param processes the input processes in the order they were provided
   * @return a list of processes with CT, TAT, and WT computed
   */
  @Override
  public List<Process> schedule(List<Process> processes) {
    // Create copies to avoid mutating input, preserving original order for tie-breaking.
    List<Process> queue = new ArrayList<>();
    for (Process p : processes) {
      queue.add(p.copy());
    }

    // Sort by arrival time; preserve input order for equal arrival times.
    queue.sort(Comparator.comparingInt(Process::getArrivalTime));

    int currentTime = 0;
    List<Process> results = new ArrayList<>();

    for (Process p : queue) {
      // If CPU is idle, advance clock to when this process arrives.
      if (currentTime < p.getArrivalTime()) {
        currentTime = p.getArrivalTime();
      }

      currentTime += p.getBurstTime();
      p.setCompletionTime(currentTime);
      p.setTurnaroundTime(p.getCompletionTime() - p.getArrivalTime());
      p.setWaitingTime(p.getTurnaroundTime() - p.getBurstTime());
      results.add(p);
    }

    return results;
  }
}
