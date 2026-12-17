package lecture.chapter7.conflict;

public interface Aable {

  String STUPID_CONSTANT = "very stupid";

  default void printStupidStuff(){
    System.out.println("Aable - stupid stuff: " + STUPID_CONSTANT);
  }

}
