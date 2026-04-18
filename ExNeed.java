public class ExNeed 
{
    public static void main(String[] args) 
    {
        try
        {
        int  a=Integer.parseInt(args[0]);
        int  b=Integer.parseInt(args[1]);
        
        
            System.out.println("The result is: " + a / b);
        }
            catch(Exception e)
        {
            System.out.println(e);
        }
            System.out.println("normal flow...");
        
   }
}