package lecture.chapter7;

public class Hotel implements PriorityBookable {

  private int roomCount;
  private int bookedRoomCount;
  private int reservedRoomCount;

  public Hotel(int roomCount) {
    this.roomCount = roomCount;
    this.bookedRoomCount = 0;
  }

  public void cleanRoom(){
    System.out.println("Cleaning room...");
  }

  @Override
  public boolean book(int slots) {

    if(slots > MAX_BOOKING_COUNT || slots > freeSlots()){
      return false;
    }

    bookedRoomCount += slots;

    return true;
  }

  @Override
  public int freeSlots() {
    return roomCount - bookedRoomCount;
  }

  @Override
  public boolean priorityBooking(int slots) {
    return false;
  }
}
