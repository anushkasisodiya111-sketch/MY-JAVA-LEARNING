// PROGRAM TO PRINT ALL THE ELEMENTS OF ARRAY

class Demo
{
    public static void main(String args[])
    {
        /*int a[] = {10,20,30,40,50,60,70,80,90,100};

        for(int i=0; i<a.length; i++)
        {
            System.out.println(a[i]);
        }*/



       //Using for each loop

       int a[] = {10,20,30,40,50,60,70,80,90,100};
       for(int i:a)
       {
        System.out.println(a[i]);
       }

        
    }
}