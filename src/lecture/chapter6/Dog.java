package lecture.chapter6;

import java.io.Serializable;

public class Dog extends Animal{

  private String breed;

  public Dog(float size, float weight, String name, String breed) {
    super(size, weight, name);
    this.breed = breed;
  }

  @Override
  public void eat(){
    super.eat();
    System.out.println("Hunde fressen Fleisch");
  }

  // Überladene eat() Methode zu Animal eat()
  public void eat(float amount){
    this.eat();
    System.out.println("und zwar " + amount + "g");
  }

  @Override
  public void breathe(){
    System.out.println("Der Hund " + getName() + " atmet!");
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

  @Override
  public String toString(){
    return super.toString() + ", Rasse: " + breed;
  }
}
