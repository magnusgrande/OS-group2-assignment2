package scheduler;

/**
 * Represents a process for CPU scheduling simulation.
 *
 * <p>Stores the process ID, arrival time, and burst time as given by the user,
 * as well as computed scheduling metrics (completion time, turnaround time,
 * waiting time, and remaining time for preemptive algorithms).
 */
public class Process {

  private final String processId;
  private final int arrivalTime;
  private final int burstTime;
  private int remainingTime;
  private int completionTime;
  private int turnaroundTime;
  private int waitingTime;

  /**
   * Constructs a new Process with the given identifiers and timing values.
   *
   * @param processId   unique process identifier (e.g. "P1")
   * @param arrivalTime time at which the process arrives in the ready queue
   * @param burstTime   total CPU time required by the process
   */
  public Process(String processId, int arrivalTime, int burstTime) {
    this.processId = processId;
    this.arrivalTime = arrivalTime;
    this.burstTime = burstTime;
    this.remainingTime = burstTime;
  }

  /**
   * Creates a deep copy of this process, resetting computed scheduling metrics.
   *
   * @return a new {@code Process} instance with the same ID, arrival, and burst time
   */
  public Process copy() {
    return new Process(processId, arrivalTime, burstTime);
  }

  /**
   * Returns the process identifier.
   *
   * @return process ID string
   */
  public String getProcessId() {
    return processId;
  }

  /**
   * Returns the arrival time of the process.
   *
   * @return arrival time
   */
  public int getArrivalTime() {
    return arrivalTime;
  }

  /**
   * Returns the total burst (CPU) time required.
   *
   * @return burst time
   */
  public int getBurstTime() {
    return burstTime;
  }

  /**
   * Returns the remaining CPU time (used by preemptive algorithms).
   *
   * @return remaining time
   */
  public int getRemainingTime() {
    return remainingTime;
  }

  /**
   * Sets the remaining CPU time.
   *
   * @param remainingTime new remaining time value
   */
  public void setRemainingTime(int remainingTime) {
    this.remainingTime = remainingTime;
  }

  /**
   * Returns the completion time assigned by the scheduler.
   *
   * @return completion time
   */
  public int getCompletionTime() {
    return completionTime;
  }

  /**
   * Sets the completion time (CT).
   *
   * @param completionTime the time at which the process finishes execution
   */
  public void setCompletionTime(int completionTime) {
    this.completionTime = completionTime;
  }

  /**
   * Returns the turnaround time (CT - arrival time).
   *
   * @return turnaround time
   */
  public int getTurnaroundTime() {
    return turnaroundTime;
  }

  /**
   * Sets the turnaround time (TAT).
   *
   * @param turnaroundTime completion time minus arrival time
   */
  public void setTurnaroundTime(int turnaroundTime) {
    this.turnaroundTime = turnaroundTime;
  }

  /**
   * Returns the waiting time (TAT - burst time).
   *
   * @return waiting time
   */
  public int getWaitingTime() {
    return waitingTime;
  }

  /**
   * Sets the waiting time (WT).
   *
   * @param waitingTime turnaround time minus burst time
   */
  public void setWaitingTime(int waitingTime) {
    this.waitingTime = waitingTime;
  }
}
