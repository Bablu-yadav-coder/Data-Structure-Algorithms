package OOPS;

 class Complex {
    
    int real;
    int imag;

    Complex(int real, int imag) {
        this.real = real;
        this.imag = imag;
    }

    // return addition & subtarction of two complex numbers
    
    public static Complex add(Complex a, Complex b) {
        Complex c = new Complex(0,0);
        c.real = a.real + b.real;
        c.imag = a.imag + b.imag;

        return c;
    }

    public static Complex sub(Complex a, Complex b) {
        Complex c = new Complex(0,0);
        c.real = a.real - b.real;
        c.imag = a.imag - b.imag;

        return c;
    }

     // multiplication of two complex num
     // (x + yi) * (p + qi) == (xp - yq) + i(yp + xq)  // formula 
    public static Complex mul(Complex a, Complex b) {
       
        int x = a.real;
        int y = a.imag;

        int p = b.real;
        int q = b.imag;

        Complex c = new Complex(0, 0);

        c.real = x*p - y*q;
        c.imag = y*p + x*q;

        return c;

    }


    // print complex number

    public void printComplex() {
        if(real == 0 && imag != 0) {
            System.out.println(imag+ "i");
        } else if(real != 0 && imag == 0) {
            System.out.println(real);
        } else {
            System.out.println(real + "+" + imag + "i");
        }
    }
}


public class ComplexNumber {
    public static void main(String args[]) {
        Complex a = new Complex(7, 5);
        Complex b = new Complex(8, 3);

        Complex m = Complex.add(a,b);
        System.out.print("Addition of two Complex Number : ");
        m.printComplex();

        Complex n = Complex.sub(a,b);
        System.out.print("Subtraction of two Complex Number : ");
        n.printComplex();

        Complex o = Complex.mul(a, b);
        System.out.print("Multiplication of two Complex Number : ");
        o.printComplex();
    }
}
