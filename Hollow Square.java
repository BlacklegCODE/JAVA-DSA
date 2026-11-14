class Main
{
    public static void main(String[] args)
    {
        int i,j,k;
        for( i = 1;i<5 ;i++)
        {

            for(j = 1;j<5;j++)
            {
                if(i == 1 || i == 4 || j == 4 || j == 1)
                {
                    System.out.print("*" + " ");
                }
                else if(j != 4)
                {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }
}
