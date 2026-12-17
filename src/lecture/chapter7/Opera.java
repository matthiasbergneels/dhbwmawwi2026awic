package lecture.chapter7;

public class Opera implements Bookable {

  // 0 = free, any other value = booking group number
  private int[][] seats;
  private int bookingIdCounter = 0;

  public Opera(int rows, int seatsPerRow) {
    seats = new int[rows][seatsPerRow];
  }

  @Override
  public boolean book(int slots) {
    if (slots > MAX_BOOKING_COUNT || slots > freeSlots()) {
      return false;
    }

    bookingIdCounter++;
    int booked = 0;

    for (int row = 0; row < seats.length && booked < slots; row++) {
      int seatsPerRow = seats[row].length;
      int mid = seatsPerRow / 2;

      for (int offset = 0; offset < seatsPerRow && booked < slots; offset++) {
        int left  = mid - 1 - offset;
        int right = mid + offset;

        if (right < seatsPerRow && seats[row][right] == 0) {
          seats[row][right] = bookingIdCounter;
          booked++;
        }
        if (booked < slots && left >= 0 && seats[row][left] == 0) {
          seats[row][left] = bookingIdCounter;
          booked++;
        }
      }
    }

    return true;
  }

  @Override
  public int freeSlots() {
    int free = 0;
    for (int[] row : seats) {
      for (int seat : row) {
        if (seat == 0) free++;
      }
    }
    return free;
  }
}
