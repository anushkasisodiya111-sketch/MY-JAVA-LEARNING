//WAP to print all the digits of given number in reverse order
class Reverse
{
    public static void main(String args[])
   /* {
        long n=153,r;
        while(n!=0)
        {
            r=n%10;
            System.out.print(r);
            n=n/10;
        }
    }*/


                           //OR


{
    long n=153,r,sum=0;
    while(n!=0)
    {
        r=n%10;
        sum=sum*10+r;
        n=n/10;
    }
    System.out.print(sum);
}
}