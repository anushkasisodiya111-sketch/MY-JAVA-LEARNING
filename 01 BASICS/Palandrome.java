//WAP TO CHECK THAT THE GIVEN NUMBER IS PALANDROME OR NOT
class Palandrome
{
    public static void main(String a[])
    {
        long n=151,r,sum=0,temp=n;
        while(n!=0)
        {
            r=n%10;
            sum=sum*10+r;
            n=n/10;
        }
    if(sum==temp)
    {
        System.out.println("Palandrome.");
    }
    else
    {
        System.out.println("non-palandrome.");
    }
    }
}