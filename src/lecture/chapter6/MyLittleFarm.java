package lecture.chapter6;

public class MyLittleFarm {

  public static void main(String[] args) {

    Animal myAnimal = new Animal(55.4f, 78.f, "Urs");

    myAnimal.eat();
    myAnimal.breathe();
    myAnimal.move();

    Dog myDog = new Dog(50.f, 45.f, "Bello", "Schäferhund");

    myDog.eat();
    myDog.breathe();
    myDog.move();
    myDog.bark();




  }
}
