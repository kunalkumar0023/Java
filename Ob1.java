public class Ob1 {
    static int a;
    int b;
    public void display()
    {
        System.out.println("Hello java");
    }
    public static void main(String[] args) {
        int c=a;
        System.out.println("Local variable="+c);
        System.out.println("class member value="+Ob1.a);
        Ob1 x1=new Ob1();
        x1.display();
        System.out.println("instance member="+Ob1.b);
    }
}
