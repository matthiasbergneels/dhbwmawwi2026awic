package lecture.chapter6;

public final class Bird extends Animal {

  private boolean canFly;

  public Bird(float size, float weight, String name, boolean canFly) {
    super(size, weight, name);
    this.canFly = canFly;
  }

  public void tweet(){
    System.out.println("Der Vogel " + getName() + " zwitschert! *fiepfiep*");
  }

  public boolean canFly() {
    return canFly;
  }

  public void setCanFly(boolean canFly) {
    this.canFly = canFly;
  }
}
