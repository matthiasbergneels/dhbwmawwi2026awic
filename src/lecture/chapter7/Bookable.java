package lecture.chapter7;

public interface Bookable {

  int MAX_BOOKING_COUNT = 25;

  boolean book(int slots);
  int freeSlots();

}
