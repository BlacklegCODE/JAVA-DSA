//Simple square pattern printing
class Main
{
    public static void main(String[] args)
    {
        for(int i = 0;i<5;i++)
        {
            for(int j = 0;j<5;j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

//Diagonal printing pattern
class Main
{
    public static void main(String[] args)
    {
        for(int i = 0;i<5;i++)
        {
            for(int j = 0;j<5;j++)
            {
                if(i == j)
                {
                    System.out.print("x");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}

//Non diagonal printing pattern
class Main
{
    public static void main(String[] args)
    {
        for(int i = 0;i<5;i++)
        {
            for(int j = 0;j<5;j++)
            {
                if(i != j)
                {
                    System.out.print("x");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}

//lower triangle pattern
class Main
{
    public static void main(String[] args)
    {
        for(int i = 0;i<5;i++)
        {
            for(int j = 0;j<5;j++)
            {
                if(i >= j)
                {
                    System.out.print("x");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
//upper triangle pattern
class Main
{
    public static void main(String[] args)
    {
        for(int i = 0;i<5;i++)
        {
            for(int j = 0;j<5;j++)
            {
                if(i <= j)
                {
                    System.out.print("x");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
