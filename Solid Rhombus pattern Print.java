class Main
{
    public static void main(String[] args)
    {
        int i,j,n = 5;
        for( i = n;i>=1;i--)
        {
            for(int c = 1;c<i;c++)
            {
                System.out.print(" ");
            }
            for(j = 1;j<n;j++)
            {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
}
