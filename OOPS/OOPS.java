package OOPS;   // 31/07/2025

public class OOPS {

    public static void reverseVowels(String str) {
        

    }
    public static void main(String agrs[]) {

        Student s1 = new Student();
        s1.name = "bablu yadav";
        s1.marks[0] = 98;
        s1.marks[1] = 95;

        System.out.println(s1.name);

        Student s2 = new Student(s1);

        System.out.println(s2.marks[1]);


    }
}

// static keyword

// class Student {
//     String name;
//     int age;

//     static String schoolName ;

//     static int percentage(int phy, int math, int che) {
//         return (phy + math + che) / 3;
//     }

//     void setName(String name) {
//         this.name = name;
//     }

//     String getName() {
//         return this.name;
//     }
// }


// inheritance

class Animal {
    void eat() {
        System.out.println("they can eat");
    }

    void breathe() {
        System.out.println("they can breathe");
    }
}

class Bird extends Animal {
    String name;
    void fly() {
        System.out.println("they can fly!");
    }
}

class Peacock extends Bird {
    void color() {
        System.out.println("this is blue");
    }
}


class Mammal extends Animal{
    void legs() {
        System.out.println("they have 4 legs");
    }
}

class Dog extends Mammal {
    void bark() {
        System.out.println("they can bark");
    }
}




// constructor
class Student {

    String name;
    int roll;
    int marks[] = new int[3];
    

    Student() {
        
    }

    // shallow copy constructor

    Student(Student s1) {
        this.name = s1.name;
        this.roll = s1.roll;
        this.marks = s1.marks;
    }


    // deep copy constructor

    // Student(Student s1){
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    //     for(int i=0; i<marks.length; i++) {
    //         this.marks[i] = s1.marks[i];
    //     }
    // }

    Student(int roll) {
        this.roll = roll;
    }

    Student(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }

}






class Pen {
    private String color;
    private int tip;

    void setColor(String color) {   // setter
        this.color = color;
    }

    String getColor() {   // getter
        return this.color;
    }

    void setTip(int tip) {
        this.tip = tip;
    }

    int getTip() {
        return this.tip;
    }
}

