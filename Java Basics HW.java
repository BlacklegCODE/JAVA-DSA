import java.util.Scanner;
class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = 10;
        for(int i = 0;i<n;i++)
        {
            System.out.print(i + " ");
        }
        System.out.println();
        for(int i = n;i>=1;i--)
        {
            System.out.print(i + " ");
        }
        System.out.println();
        for(int i = 0;i<=10;i++)
        {
                System.out.print(n*i+" ");
        }
        System.out.println();
        int i = 1;
        while(i <= 100)
        {
            if(i % 2 != 0)
            {
                System.out.print(i + " ");
            }
            i++;
        }
        System.out.println();
        do
        {
            if(i % 2 == 0)
            {
                System.out.print(i + " ");
            }
            i++;
        }while(i<=100);
        System.out.println();

        while(i<=n)
        {
            i += i;
            i++;
        }
        System.out.println(i);

        for(i = 50;i<=100;i++)
        {
            if(i % 7 == 0)
            {
                System.out.print(i + " ");
            }
        }

    }
}
