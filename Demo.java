package FigPackage;
import java.util.Scanner;
abstract class Figure
{
    double r;
    double a;
    double v;

    public abstract void dispArea();

    public abstract void dispVolume();

    public abstract void calcArea();

    public abstract void calcVolume();
}

class Cone extends Figure
{
    double h;
    double s;
    double p = Math.PI;
    public void calcArea()
    {
        a = (p * r * s) + (p * r * r);
    }

    public void calcVolume()
    {
        v = (p * r * r * h) / 3;
    }

    public void dispArea()
    {
        System.out.println("Area : " + a);
    }

    public void dispVolume()
    {
        System.out.println("Volume : " + v);
    }
}

class Sphere extends Figure
{
    double p=Math.PI;
    public void calcArea()
    {
        a = (4*p*r*r);
    }

    public void calcVolume()
    {
        v = (4*p * r * r * r) / 3;
    }

    public void dispArea()
    {
        System.out.println("Area : " + a);
    }

    public void dispVolume()
    {
        System.out.println("Volume : " + v);
    }
}

class Cylinder extends Figure
{
    double h;
    double p=Math.PI;
    public void calcArea()
    {
        a = (2*p*r)*(h+r);
    }

    public void calcVolume()
    {
        v = (p * r * r *h );
    }

    public void dispArea()
    {
        System.out.println("Area : " + a);
    }

    public void dispVolume()
    {
        System.out.println("Volume : " + v);
    }
}

public class Demo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Cone c = new Cone();
        Sphere s =new Sphere();
        Cylinder cl=new Cylinder();

        System.out.print("Enter radius: ");
        double r = sc.nextDouble();
        c.r=r;
        System.out.print("Enter height: ");
        double h = sc.nextDouble();
        c.h=h;

        System.out.print("Enter slant height: ");
        double sl = sc.nextDouble();
        
        s.r=r;
        cl.r=r;
        cl.h=h;
        c.calcArea();
        c.calcVolume();

        c.dispArea();
        c.dispVolume();

        s.calcArea();
        s.calcVolume();

        s.dispArea();
        s.dispVolume();

        cl.calcArea();
        cl.calcVolume();

        cl.dispArea();
        cl.dispVolume();
    }
}