package lecture.chapter7.clonefactory;

public class Sheep implements Cloneable {

  private String name;
  private int age;

  public Sheep(String name, int age) {
    this.name = name;
    this.age = age;
  }

  public String getName() {
    return name;
  }

  public int getAge() {
    return age;
  }

  @Override
  public Sheep clone() throws CloneNotSupportedException {
    Sheep sheep = (Sheep) super.clone();
    sheep.age = 1;
    sheep.name = this.name + "<Clone>";
    return sheep;
  }
}
