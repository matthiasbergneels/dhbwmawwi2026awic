package lecture.chapter7;

public interface PriorityBookable extends Bookable {

  int PRIORITY_LEVEL_ONE = 1;
  int PRIORITY_LEVEL_TWO = 2;

  boolean priorityBooking(int slots);
}
