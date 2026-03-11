package scheduler;

import java.util.ArrayList;
import java.util.List;

/**
 * Shortest Remaining Time First (SRTF) preemptive CPU scheduling algorithm.
 *
 * <p>At each time unit the process with the shortest remaining burst time among
 * all arrived processes is selected. If a newly arrived process has a shorter
 * remaining time than the currently running process, the current process is
 * preempted. Ties in remaining time are resolved by keeping the currently
 * running process; if no process is running, the one with the earlier arrival
 * time (and then earlier input order) is preferred.
 *
 * <p>The simulation advances one time unit at a time to handle all possible
 * preemption points correctly.
 */
public class SRTFScheduler extends Scheduler {

  /**
   * Schedules processes using the SRTF (preemptive) algorithm.
   *
   * @param processes the input processes in the order they were provided
   * @return a list of processes with CT, TAT, and WT computed, in completion order
   */
  @Override
  public List<Process> schedule(List<Process> processes) {
    // Build working copies; track original index for stable tie-breaking.
    List<Process> pending = new ArrayList<>();
    for (Process p : processes) {
      pending.add(p.copy());
    }

    int totalBurst = pending.stream().mapToInt(Process::getBurstTime).sum();
    int maxArrival = pending.stream().mapToInt(Process::getArrivalTime).max().orElse(0);
    int timeLimit = maxArrival + totalBurst + 1;
    int currentTime = 0;
    Process running = null;
    List<Process> results = new ArrayList<>();

    while (results.size() < pending.size()) {
      // Determine which processes have arrived by currentTime.
      Process best = null;
      for (Process p : pending) {
        if (p.getArrivalTime() > currentTime || p.getRemainingTime() == 0) {
          continue;
        }
        if (best == null) {
          best = p;
        } else if (p.getRemainingTime() < best.getRemainingTime()) {
          best = p;
        } else if (p.getRemainingTime() == best.getRemainingTime()) {
          // Prefer the currently running process to avoid unnecessary preemption.
          if (p == running) {
            best = p;
          } else if (best != running && p.getArrivalTime() < best.getArrivalTime()) {
            best = p;
          }
        }
      }

      if (best == null) {
        // CPU idle; advance to the next process arrival.
        int nextArrival = pending.stream()
            .filter(p -> p.getRemainingTime() > 0)
            .mapToInt(Process::getArrivalTime)
            .min()
            .orElse(currentTime + 1);
        currentTime = nextArrival;
        continue;
      }

      running = best;
      running.setRemainingTime(running.getRemainingTime() - 1);
      currentTime++;

      if (running.getRemainingTime() == 0) {
        running.setCompletionTime(currentTime);
        running.setTurnaroundTime(running.getCompletionTime() - running.getArrivalTime());
        running.setWaitingTime(running.getTurnaroundTime() - running.getBurstTime());
        results.add(running);
        running = null;
      }

      // Safety guard to avoid infinite loop on bad input.
      if (currentTime > timeLimit) {
        break;
      }
    }

    return results;
  }
}
