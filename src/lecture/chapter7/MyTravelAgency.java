package lecture.chapter7;

public class MyTravelAgency {

  public static void main(String[] args) {


    Hotel motelOne = new Hotel(100);
    Airplane airplaneOne = new Airplane(50);
    Opera tristanAndIsolde = new Opera(20, 50);
    Bus flixBus = new Bus(75);

    Bookable[] bookableEntities = new Bookable[4];

    // Upcast
    bookableEntities[0] = motelOne;
    bookableEntities[1] = airplaneOne;
    bookableEntities[2] = flixBus;
    bookableEntities[3] = tristanAndIsolde;

    int slotsToBook = 5;
    for(Bookable currentBookableEntity : bookableEntities) {
      System.out.println("Aktuell zur Buchung: " + currentBookableEntity);
      System.out.println("Freie Plätze: " + currentBookableEntity.freeSlots());
      boolean successfulBooking = currentBookableEntity.book(slotsToBook);
      if(successfulBooking) {
        System.out.println("Buchung hat geklappt bei " + currentBookableEntity);
      } else {
        System.out.println("Nicht genug freie Plätze!");
        System.out.println("Prüfe Prioritäts Buchung:");
        if(currentBookableEntity instanceof PriorityBookable) {
          PriorityBookable priorityBookable = (PriorityBookable) currentBookableEntity;
          successfulBooking = priorityBookable.priorityBooking(slotsToBook);

        }
      }

      if(currentBookableEntity instanceof Hotel) {
        Hotel currentHotel = (Hotel)currentBookableEntity;
        currentHotel.cleanRoom();
      }


      System.out.println("Freie Plätze: " + currentBookableEntity.freeSlots());

    }

  }
}
