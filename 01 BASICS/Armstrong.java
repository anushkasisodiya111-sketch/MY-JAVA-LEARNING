//WAP TO CHECK THAT THE GIVEN NUMBER IS ARMSTRONG OR NOT
class Armstrong

{
    public static void main(String a[])
    {
        long n=1,r,sum=0,temp=n;
        while(n!=0)
        {
         r=n%10;
         sum=sum=r*r*r;
         n=n/10;
        }
        if(sum==temp)
        {
            System.out.println("Armstrong");
        }
        else
        {
            System.out.println("Non-Armstrong");
        }

    }
}