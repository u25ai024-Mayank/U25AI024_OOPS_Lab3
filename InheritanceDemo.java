import java.util.Scanner;
class Figure
{
    double r;
    double a;
    double v;

    public void dispArea()
    {
        System.out.println("Area : " + a);
    }

    public void dispVolume()
    {
        System.out.println("Volume : " + v);
    }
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
}

public class InheritanceDemo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Cone c = new Cone();

        System.out.print("Enter radius: ");
        c.r = sc.nextDouble();

        System.out.print("Enter height: ");
        c.h = sc.nextDouble();

        System.out.print("Enter slant height: ");
        c.s = sc.nextDouble();

        c.calcArea();
        c.calcVolume();

        c.dispArea();
        c.dispVolume();
    }
}
