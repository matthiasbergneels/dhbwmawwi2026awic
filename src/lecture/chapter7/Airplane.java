package lecture.chapter7;

import java.io.Serializable;

public class Airplane implements Bookable, Serializable, Comparable {

  private boolean[] occupiedSeats;

  public Airplane(int seatCount) {
    occupiedSeats = new boolean[seatCount];
  }

  public void fly(){
    System.out.println("Und ich flieg, flieg, flieg *sing*");
  }


  @Override
  public boolean book(int slots) {
    if(slots > MAX_BOOKING_COUNT || slots > freeSlots()){
      return false;
    }

    for(int i = 0; i < slots; i++){
      if(!occupiedSeats[i]){
        occupiedSeats[i] = true;
        slots--;
      }


      if(slots == 0){
        break;
      }
    }

    return true;
  }

  @Override
  public int freeSlots() {
    int freeSlots = 0;
    for(boolean occupiedSeat : occupiedSeats){
      if(!occupiedSeat){
        freeSlots++;
      }
    }
    return freeSlots;
  }

  @Override
  public int compareTo(Object o) {
    return 0;
  }
}
