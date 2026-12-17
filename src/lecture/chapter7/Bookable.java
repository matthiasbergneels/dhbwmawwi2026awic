package lecture.chapter7;

public interface Bookable {

  int MAX_BOOKING_COUNT = 25;

  boolean book(int slots);
  int freeSlots();
  default boolean reserve(int slots){
    return false;
  }

  default String freeSlotsStatusMessage(int slots){
    if(this.freeSlots() > slots){
      return "Genug freie Plätze";
    } else {
      return "Nicht genug freie Plätze";
    }
  }

}
