import java.util.Scanner;
class X
{
    int i;
    int j;

    public X(){}

    public X(int i,int j)
    {
        this.i=i;
        this.j=j;
    }

    int FindSum()
    {
        return i+j;
    }
}

class Y extends X
{
    public Y(int i,int j)
    {
        super(i,j);
    }
    int FindProduct()
    {
        return i*j;
    }
}

class Z extends Y
{
    public Z(int i,int j)
    {
        super(i,j);
    }
    int FindSubtract()
    {
        return i-j;
    }
}
public class MultilevelInheritanceDemo 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter i:");
        int i = sc.nextInt();
        System.out.println("Enter j:");
        int j = sc.nextInt();
        Z op=new Z(i,j);
        System.out.println("Sum : "+op.FindSum());
        System.out.println("Multiply : "+op.FindProduct());
        System.out.println("Subtraction : "+op.FindSubtract());
    }
}