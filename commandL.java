class CommandlineL
{
 public static void main(String args[])
 {
   int a,i,sum=0;
   for(i=0;i<args.length;i++)
   {
     a = Integer.parseInt(args[i]);
     sum = sum+a;
   }
   System.out.println(sum);
 }
}