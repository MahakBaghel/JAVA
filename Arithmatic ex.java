class Arithmatic ex
{
  public static void main(String args[])
  {
    try
    {
     int c;
     c = 10/0;
     System.out.println(c);
     }
    catch(Exception ex)
    {
     System.out.println("Exception handle");
    }
     System.out.println("Hello");
   }
}