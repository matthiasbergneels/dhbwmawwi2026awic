package lecture.chapter7.conflict;

public interface Bable {

  String STUPID_CONSTANT = "very very stupid";

  default void printStupidStuff(){
    System.out.println("Bable - stupid stuff: " + STUPID_CONSTANT);
  }

}
