import java.util.ArrayList;
import java.util.List;


interface Fruit {}

class Banana implements Fruit{}
class Pineapple implements  Fruit{}
class Apple implements Fruit {}

// Without bridge pattern
class StillLifePainting {
    private Banana banana;
    private Pineapple pineapple;
    private Apple apple;
}

// With bridge pattern
class StillLifePainting2 {
    private List<Fruit> fruits;

    // typically, I would then take the concrete Fruits as constructor parameters
    // but I don't have to
    public StillLifePainting2() {
        // just as an example:
        fruits = new ArrayList<>();
        fruits.add(new Banana()); // polymorphism
    }
}

// (bad idea) do this with inheritance
class EmptyPainting {}

class PaintingWithBanana extends EmptyPainting {}
class PaintingWithPineapple extends EmptyPainting {}
//class PaintingWithPineappleAndBanana extends ?????? {}
// at this point, it becomes unclear how to structure the inheritance hierarchy


enum Day { MONDAY, TUESDAY, WEDNESDAY }

// ...here, ruling out invalid dates become my problem instead
class AlternativePerson {
    private String name;
    private int birthYear;
    private int birthMonth;
    private int birthDay;
}

/*
   The Date class can be responsible once and for all for ruling out things like
      31st February 2026
 */
class Date {
    private int birthYear;
    private int birthMonth;
    private int birthDay;
}

// this is more subdivided: the date makes sense as its own data object,
// and you might want to reuse it in other contexts
// if I want to change the date format, it's not my problem (SRP)
class AlternativePerson2 {
    private String name;
    private Date birthDate;
}


class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Point {
    int x;
    int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

public class EntityExample {
    static void main() {
        Point point1 = new Point(1,1);
        Point point2 = new Point(1,1);

        // Here point1 and point2 are the same point
        /* Because points are *not* entities,
            instead they are *data objects*
            they are uniquely determined by the data they contain
         */

        Person p1 = new Person("Sven-Bertil",72);
        Person p2 = new Person("Jean-Baptiste", 72);;

        // Suppose J-B wants to change his name to S-B:
        p2.setName("Sven-Bertil");
        // Are p1 and p2 the same person?

        /*
           No, because a Person is an *entity*

           An entity is something whose identity matters,
            beyond the data it happens to contain

           E.g. Person is an entity because
             just because two people contain identical data,
             they're still distinct

           A Car can be an entity, .....
         */
    }
}


/*
   State changes:


     Object: A computer that is oven safe
     Bad state: the components melting in the oven
     Change state: using metal with higher melting point than oven capacity

     Objects: Train schedule
     State: excepted departure vs actual departure
     Change state: add a delay to a departure
     Bad state transition:
       actual departure before excepted departure

     Object: A waterbed
     Bad state: fill it with acid
 */