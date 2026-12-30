class Searchh
{
    public static void main(String args[])
    {
        int a[] = {10,30,20,50,40,70,60,100,90,80};
        int n=70,i;
        boolean f=false;
        for(i=0; i<a.length; i++)
        {
         if(a[i]==n)
         {
            f = true;
            break;
         }
        }
        if(f)
        {
        System.out.println(n+" found at index "+i);
        }
        else
        {
       System.out.println(n+" not found");
        }
    }
}