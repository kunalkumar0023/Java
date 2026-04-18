import java.util.Scanner;

public class TwoDArray1 {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");

        int r=sc.nextInt();
        int c=sc.nextInt();
        int m1[][]=new int[r][c];

        System.out.println("enter the data in matrix");

        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                m1[i][j]=sc.nextInt();
            }
        }

        System.out.println("Our matrix");

        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                System.out.print(m1[i][j]+"/t");
            }
            System.out.println();
        }
    }
}
