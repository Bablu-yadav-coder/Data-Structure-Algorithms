package OOPS;

// multiple inheritance
// interfaces
// abstraction   


public  class Abstraction {
    public static void main(String args[]) {
       String s = "adfs";
       int sum = s.charAt(0);

       System.out.println(sum);
    }
}


// multiple inheritance

interface Herbivore {
    void eatPlants();
}

interface Carnivore {
    void eatMeats();
}

class Omnivore implements Herbivore, Carnivore {
    @Override
    public void eatMeats() {
        System.out.println("they can eat beaf");
    } 

    public void eatPlants () {
        System.out.println("They can eat grass");
    }
}


// interface

interface chessPlayer {
    void moves();
}  

class Queen  implements chessPlayer {
    public void moves() {
        System.out.println("up, down, left, right, diagonal( 4 directions)");
    }
}

class Rook implements chessPlayer {
    public void moves() {
        System.out.println("left, right, up, down");
    }
}



// Abstraction

abstract class Animal {
    String color;
    Animal() {
        System.out.println("Animal constructor called..........");
    }
    abstract void walk();
    void eat() {
        System.out.println("animals can  eat");
    }    
}

class Deer extends Animal {
    
    void walk() {
        System.out.println("Deer walks on 4 legs");
    }

    
    Deer() {
        super();
        System.out.println("Deer constructor called.....");
    }

    void changeColor() {
        color = "dark brown";
    }
    void eat() {
        System.out.println("Deer eats grass");
    }
}

class Sambar extends Deer {
    Sambar() {
        super();
        System.out.println("Sambar constructor called.....");
    }
}

class Dog extends Animal {
    void walk() {
        System.out.println("Dogs walk on 4 legs");
    }

    Dog() {
        System.out.println("Dog constructor called...");
    }

    void bark() {
        System.out.println("they  can bark");
    }
}
