package lecture.chapter6;

public abstract class Animal  {

  private String name;
  private float weight;
  private float size;

  public Animal(float size, float weight, String name) {
    this.size = size;
    this.weight = weight;
    this.name = name;
  }

  public abstract void breathe();

  public void eat(){
    System.out.println("Das Tier " + name + " frisst!");
  }

  public final void move(){
    System.out.println("Das Tier " + name + " bewegt sich!");
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public float getWeight() {
    return weight;
  }

  public void setWeight(float weight) {
    this.weight = weight;
  }

  public float getSize() {
    return size;
  }

  public void setSize(float size) {
    this.size = size;
  }

  @Override
  public String toString(){
    return "Name: " + name + ", Gewicht: " + weight + ", Größe: " + size;
  }
}
