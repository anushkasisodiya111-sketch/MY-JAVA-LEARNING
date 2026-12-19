//WAP TO PRINNT SUMMATIONN OF ALL THE INDIVIDUAL DIGITS OF THE GIVEN NUMBER
class Summation
{
    public static void main(String a[])
    {
        long n=153,r,sum=0;
        while(n!=0)
        {
         r=n%10;
         sum=sum+r;
         n=n/10;
        }
        System.out.print("The summation of the given number is: "+sum);
    }
    
}