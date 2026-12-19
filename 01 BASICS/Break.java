//BREAK STATEMENT
class Break
{

    public static void main(String a[])
    /*{
        int i=1;
        for(;;)
        {
            if(i>10)

            break;
            System.out.println(i+" ");
            i++;
        }
    }*/


   //CONTINUE

   {
    for(int i=1;i<=10;i++)
    {
        if(i%2==0)
        {
            continue;
        }
        System.out.println(i+" ");
    }
   }
}