//WAP to print Fibonacci series
class Fibo
{
    public static void main(String args[]){
   int a=0, b=1, c, i=1, n=20;
   /*System.out.print(a+" "+b+" ");
   while(i<=n-2)
   {
    c=a+b;
    System.out.print(c+" ");
    a=b;
    b=c;
    i++;
   }*/




    



//but agar pehle se hi 0 aur 1 nhi print krwane wala program puch liya

while(i<=n){
    c=a+b;
    System.out.print(a+" ");
    a=b;
    b=c;
    i++;

}
    }
}