//Anonymous class
class Foo
{
void m()
{
System.out.println("Hello Foo");
}
void n()
{
System.out.println("Welcome Foo");
}
}


class Test {
public static void main(String[] args)
 {
Foo f=new Foo(){
void m()
{
System.out.println("Hello Anonymous");
}
void n()
{
System.out.println("Welcome Anonymous");
}
};
f.m();
f.n();
}
}