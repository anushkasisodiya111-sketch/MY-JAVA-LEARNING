//WAP TO FIND OUT THE MININMUM VALUED ELEMEMNT FROM THE GIVEN ARRAY 
class Min
{
public static void main(String args[])
{

int a[] = {50,40,60,20,70,10,100,30,80,90};

/*int min = a[0];
for(int i=1; i<a.length; i++)
{
    if(min>a[i])

    min = a[i];
}
System.out.println("Minimum= "+min);*/



//WAP TO FIND OUT THE MININMUM VALUED ELEMEMNT FROM THE GIVEN ARRAY 

int max = a[0];
for(int i=0; i<a.length; i++)
{
    if(max<a[i])
    max = a[i];
}
     System.out.println("Maxmum= "+max);


}
}