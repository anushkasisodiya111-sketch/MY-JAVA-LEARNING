class Summa
{
    public static void main(String args[])
    {            //0  1   2  3  4  5  6  7  8  9
        int a[] = {10,20,30,40,50,60,70,80,90,100},sum=0;

        /*for(int i=0; i<a.length; i++)
        {
            sum = sum + a[i];
        }
        System.out.println(sum);*/



        //USING FOR EACH LOOP

        for(int i:a)
        {
            sum = sum  + a[i];
        }
         System.out.println(sum);

    }
}