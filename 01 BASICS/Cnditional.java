//GREATER BETWEN TWO NO.
class Cnditional
{
    public static void main(String args[])
    /*{
        int a = 10 , b = 20;
        a = a>b ? a : b;
        System.out.println("the greater value is = "+a);

    }*/
   //GREATER BETWEN TWO NO.
   /*{
int a = 10 , b = 20, c = 30;
a = a>b ? a : b;
a = a>c ? a : c;
System.out.println("the greater value is = "+a);
   }*/
  //IN SIMPLEST FORM (1 LINE)
  {
    int a = 10 , b = 20, c = 30;
    a = a>b ?(a>c ? a : b) : (b>c ?  b : c);
    System.out.println("The greater value is = "+a);

  }
}