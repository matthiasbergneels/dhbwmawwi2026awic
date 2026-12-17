package lecture.chapter7.conflict;

public class ConflictingClass implements Aable, Bable{



  public static void main(String[] args) {
    ConflictingClass conflictingClass = new ConflictingClass();

    //System.out.println("Stupid Constant: " + ConflictingClass.STUPID_CONSTANT);
    System.out.println("Stupid Constant: " + Aable.STUPID_CONSTANT);
    System.out.println("Stupid Constant: " + Bable.STUPID_CONSTANT);

    conflictingClass.printStupidStuff();
  }

  @Override
  public void printStupidStuff() {
    System.out.println("Aable and Bable stupid stuff:");
    Aable.super.printStupidStuff();
    Bable.super.printStupidStuff();
  }
}
