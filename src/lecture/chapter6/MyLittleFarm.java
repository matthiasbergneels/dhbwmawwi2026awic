package lecture.chapter6;

public class MyLittleFarm {

  public static void main(String[] args) {

    /* --> Animal ist abstract
    Animal myAnimal = new Animal(55.4f, 78.f, "Urs");

    myAnimal.eat();
    myAnimal.breathe();
    myAnimal.move();

    System.out.println(myAnimal.toString());
     */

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

    // Updcast
    Animal myAnimal = myDog;

    myAnimal.eat();
    myAnimal.breathe();
    myAnimal.move();
    //myAnimal.bark();


    Dog secondDogReference = (Dog)myAnimal;
    secondDogReference.eat();
    secondDogReference.breathe();
    secondDogReference.move();
    secondDogReference.bark();


    Animal[] shelter = new Animal[4];
    // Upcast
    shelter[0] = myDog;
    shelter[1] = myBird;
    shelter[2] = new Dog(30f, 15f, "Wuffi", "Bulldogge");
    shelter[3] = new Bird(30f, 5f, "Pingu", false);

    System.out.println("Tiere am Leben halten: ");
    for(Animal currentAnimal : shelter){
      currentAnimal.move();
      currentAnimal.eat();
      currentAnimal.breathe();

      // Type safe Downcast
      if(currentAnimal instanceof Dog currentDog){
        //Dog currentDog = (Dog)currentAnimal;
        currentDog.bark();
      } else {
        System.out.println("KEIN HUND!!!");
      }


    }




  }
}
