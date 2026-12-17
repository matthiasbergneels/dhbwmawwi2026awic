package lecture.chapter7.clonefactory;

public class CloneFactoryRun {

  public static void main(String[] args) throws CloneNotSupportedException {

    Sheep dolly = new Sheep("Dolly", 5);

    Sheep dollyClone = dolly.clone();

    System.out.println("Original: " + dolly.getName()  + " " + dolly.getAge());
    System.out.println(dolly);
    System.out.println("Clone: " + dollyClone.getName()  + " " + dollyClone.getAge());
    System.out.println(dollyClone);

  }
}
