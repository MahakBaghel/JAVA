//DPA and method overiding and runtime poly.
class Foo
{
void m()
{
System.out.println("Hello Foo");
}
} 

class Doo extends Foo
{
void m()
{
System.out.println("Hello Doo");
}
}

class Test {
public static void main(String[] args)
 {
Foo f=new Doo();
f.m();
}
}