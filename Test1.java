import java.util.Scanner;
public class Test1 {
    static int a;
    int b,c;

    public void add()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Two numbers");

        b=sc.nextInt();
        c=sc.nextInt();
        
        System.out.println("Addition is="+(b+c));
    }
    public static void main(String[] args) {
        Test1 o1=new Test1();
        Test1 o2=new Test1();
        Test1 o3=new Test1();
        o1.add();
        o2.add();
        o3.add();
    }
}
