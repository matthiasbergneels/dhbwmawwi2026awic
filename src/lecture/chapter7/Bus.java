package lecture.chapter7;

public class Bus implements Bookable {

  private static final int SEATS_PER_ROW = 4;

  private boolean[][] seats;

  public Bus(int rows) {
    seats = new boolean[SEATS_PER_ROW][rows];
  }

  @Override
  public boolean book(int slots) {
    if (slots > MAX_BOOKING_COUNT || slots > freeSlots()) {
      return false;
    }

    int booked = 0;
    outer:
    for (int row = 0; row < seats[0].length; row++) {
      for (int seat = 0; seat < SEATS_PER_ROW; seat++) {
        if (!seats[seat][row]) {
          seats[seat][row] = true;
          booked++;
          if (booked == slots) {
            break outer;
          }
        }
      }
    }

    return true;
  }

  @Override
  public int freeSlots() {
    int free = 0;
    for (int row = 0; row < seats[0].length; row++) {
      for (int seat = 0; seat < SEATS_PER_ROW; seat++) {
        if (!seats[seat][row]) {
          free++;
        }
      }
    }
    return free;
  }
}
