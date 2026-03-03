import java.util.Scanner;
class Calculator
{
  public static void main(String args[])
  {
    int a,b,c,ch;
    Scanner sc = new Scanner(System.in);
    System.out.println("Press 1 for Addition");
    System.out.println("Press 2 for Subtruction");
    System.out.println("Press 3 for Multiply");
    System.out.println("Press 4 for Division");
    System.out.println("Enter the choice ");
    ch=sc.nextInt();
    System.out.println("Enter the two value");
    a=sc.nextInt();
    b=sc.nextInt();
    swich(ch)
  {
    case 1:
    c=a+b;
    System.out.println("Addition:"+c);
    break;
   
    case 2:
    c=a-b;
    System.out.println("Subtraction:"+c);
    break;

    case 3:
    c=a*b;
    System.out.println("Multiplication:"+c);
    break;

    case 4:
    c=a/b;
    System.out.println("Division:"+c);
    break;
    default:
    System.out.println("You Enter thge wrong value");
   }
  }
}
   


   
 