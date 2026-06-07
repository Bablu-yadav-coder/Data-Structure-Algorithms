import java.util.*;

public class Bablu {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter year  : ");
        int year = sc.nextInt();
        sc.close();
        //  A year is a leap year if it is divisible by 4,
        // but not divisible by 100, unless it is also divisible by 400.
       
        if((year % 4 == 0 && year % 100 != 0 )|| year % 400 == 0) {
            System.out.println("This year is a leap year "+ year);
        } else {
            System.out.println("Not leap year");
        }

        // switch(day) {
        //     case 1 :  {
        //         System.out.println("Monday");
        //         break;
        //     }
        //     case 2 : {
        //         System.out.println("Tuesday");
        //         break;
        //     }
        //     case 3 : {
        //         System.out.println("Wednesday");
        //         break;
        //     }
        //     case 4 : {
        //         System.out.println("Thursday");
        //         break;
        //     } 
        //     case 5: {
        //         System.out.println("Friday");
        //         break;
        //     } 
        //     case 6: {
        //         System.out.println("Saturday");
        //         break;
        //     }
        //     case 7 : {
        //         System.out.println("Sunday");
        //         break;
        //     }
        //     default : {
        //         System.out.println("Invalid Number!");
        //     }
        // }


        // if(a > b) {
        //     if(a > c) {
        //         System.out.println(a + " is grater than " + b +" and " + c);
        //     }
        // } else if(b > c) {
        //     System.out.println(b + " is grater than " + a +" and " + c);
        // } else {
        //     System.out.println(c + " is grater than " + b +" and " + a);
        // }

       
        // variable
        // Data types
        // operator

        // assignment operator  =, +=, -=, *=, /=;
        // Logical operator : && , ||,
        // unary operator: +,*,-, /, ++, --,  !
        // relational operator :  <, >, <=, >= != == 


        // find area, parameter, of squre and circle

       
        // System.out.print("Enter value of radius : ");
        // int radius = sc.nextInt();
        // System.out.print("Enter value of b : ");
        // int b = sc.nextInt();


        // int area = a * b;
        // int parameter =  2 * (a + b);

        // System.out.println("area of a square : " + area);
        // System.out.println("parameter of square : "+ parameter);
        // System.out.println("");

        // float PI = 3.14f;
        // float volume =  PI * radius * radius;
        // float parimeter = 2 * PI * radius;

        // System.out.println("Area of circle : "+ volume);
        // System.out.println("Parameter of circle : "+ parimeter);



        // conditional statement


        // if(age > 16 && age <= 30) {
        //     System.out.println("You are adult");
        //     System.out.println("You have lots of energy, use it to build yourself");
        // } else if(age >= 30 && age < 50) {
        //     System.out.println("You are a responsible person");
        //     System.out.println("you need to take resposbility of your family!");
        // } else if(age >= 50){
        //     System.out.println("you are old, u need to take rest");
        // } else {
        //     System.out.println("You are teenager, enjoy yourself");
        // }

    }
}
