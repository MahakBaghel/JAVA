abstract class Abstractsuper 
{
  abstract void display();
  static int cube(int x)
  {
    return x*x*x;
  }
  Abstractsuper()
  {
    System.out.println("Constructer called");
  }
  final void display1()
  {
    System.out.println("Final method");
  }
}
class Abstractsub extends Abstractsuper
{
  void display()
  {
    display1();
    System.out.println("Method is override");
  }
}
class AbstractionMain
{
  public static void main(String args[])
  {
    Abstractsub as = new Abstractsub();
    as.display();
    System.out.println("cube of number "+ Abstractsuper.cube(3));
  }
}  