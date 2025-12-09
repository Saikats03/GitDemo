import java.io.*;
class A
{
    int num,i;
    void prime() throws IOException
    {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter any number");
        num=Integer.parseInt(br.readLine());
        for(i=2;i<num;i++)
        {
            if(num%i==0)
            {
                System.out.println(num+" is not prime number");
                break;
            }
        }
        if(num==i)
        {
            System.out.println(num+" is a prime number");
        }
    }
}
class Prime
{
    public static void main(String a[]) throws IOException
    {
        A ob = new A();
        ob.prime();
    }
}