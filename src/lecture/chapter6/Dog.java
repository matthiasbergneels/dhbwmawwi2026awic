package lecture.chapter6;

public class Dog extends Animal{

  private String breed;

  public Dog(float size, float weight, String name, String breed) {
    super(size, weight, name);
    this.breed = breed;
  }

  public void bark(){
    System.out.println("Der Hund " + getName() + " bellt! *wuff*");
  }

  public String getBreed() {
    return breed;
  }

  public void setBreed(String breed) {
    this.breed = breed;
  }
}
