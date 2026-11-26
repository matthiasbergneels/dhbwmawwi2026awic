package lecture.chapter6;

public class MyLittleFarm {

  public static void main(String[] args) {

    Animal myAnimal = new Animal(55.4f, 78.f, "Urs");

    myAnimal.eat();
    myAnimal.breathe();
    myAnimal.move();

    System.out.println(myAnimal.toString());

    Dog myDog = new Dog(50.f, 45.f, "Bello", "Schäferhund");

    myDog.eat();
    myDog.eat(300f);
    myDog.breathe();
    myDog.move();
    myDog.bark();

    System.out.println(myDog);

    Bird myBird = new Bird(5.f, 0.1f, "Tweety", true);

    myBird.eat();
    myBird.breathe();
    myBird.move();
    myBird.tweet();

    System.out.println(myBird);




  }
}
