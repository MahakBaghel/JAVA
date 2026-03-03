abstract class Abstractsuper
{
  abstract void display();
}
class Abstractsub extends Abstractsuper
{
  void display()
  {
    System.out.println("Method is override");
  }
}
class  AbstractionMain
{
  public static void main(String args[])
  {
    Abstractsub as = new Abstractsub();
    as.display();
  }
}