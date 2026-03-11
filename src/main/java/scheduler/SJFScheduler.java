package scheduler;

import java.util.ArrayList;
import java.util.List;

/**
 * Shortest Job First (SJF) non-preemptive CPU scheduling algorithm.
 *
 * <p>When the CPU becomes free, the process with the shortest burst time among
 * all currently arrived processes is selected next. Ties are broken by arrival
 * time and then by input order. Once started, a process runs to completion
 * without preemption.
 */
public class SJFScheduler extends Scheduler {

  /**
   * Schedules processes using the SJF (non-preemptive) algorithm.
   *
   * @param processes the input processes in the order they were provided
   * @return a list of processes with CT, TAT, and WT computed, in execution order
   */
  @Override
  public List<Process> schedule(List<Process> processes) {
    // Build a working copy list to track unscheduled processes.
    List<Process> pending = new ArrayList<>();
    for (Process p : processes) {
      pending.add(p.copy());
    }

    int currentTime = 0;
    List<Process> results = new ArrayList<>();

    while (!pending.isEmpty()) {
      // Collect all processes that have arrived by currentTime.
      List<Process> ready = new ArrayList<>();
      for (Process p : pending) {
        if (p.getArrivalTime() <= currentTime) {
          ready.add(p);
        }
      }

      if (ready.isEmpty()) {
        // No process has arrived yet; advance time to the next arrival.
        currentTime = pending.stream()
            .mapToInt(Process::getArrivalTime)
            .min()
            .orElse(currentTime);
        continue;
      }

      // Select process with shortest burst time.
      // Ties: prefer earlier arrival time, then original input order.
      Process selected = ready.get(0);
      for (int i = 1; i < ready.size(); i++) {
        Process candidate = ready.get(i);
        if (candidate.getBurstTime() < selected.getBurstTime()
            || (candidate.getBurstTime() == selected.getBurstTime()
                && candidate.getArrivalTime() < selected.getArrivalTime())) {
          selected = candidate;
        }
      }

      pending.remove(selected);
      currentTime += selected.getBurstTime();
      selected.setCompletionTime(currentTime);
      selected.setTurnaroundTime(selected.getCompletionTime() - selected.getArrivalTime());
      selected.setWaitingTime(selected.getTurnaroundTime() - selected.getBurstTime());
      results.add(selected);
    }

    return results;
  }
}
