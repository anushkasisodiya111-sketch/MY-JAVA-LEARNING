class Searchh2
{
    public static void main(String args[])
    {
        int a[] = {50,40,10,20,30};
        System.out.println("before swaping");
        for(int i:a)
        {
            System.out.print(i+" ");
        }

        for(int i=0; i<a.length-1; i++)
        {
            for(int j=i+1;  j<a.length; j++)
            {
                if(a[i]>a[j])
                {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        System.out.println("\nAfter swaping");
        for(int i:a)
        {
            System.out.print(i+" ");
        }

    }
}