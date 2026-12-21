class Prime
{
    public static void main(String a[])
    {
        int n = 7;
        boolean f = false;
        for(int i=2; i<=n/2;i++)
        {
            if(n/2%i==0)
            {
                f=true;
                break;
            }
            if(f)
           {
            System.out.println(n +"is  non prime number");
           }
           else
           {
             System.out.println(n +"is prime number");
           }
        }
    }
}