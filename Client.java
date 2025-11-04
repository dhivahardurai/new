import java.io.*; 
import java.net.*; 
public class Client
{
public static void main(String args[])
{
Socket c =null;  
String line;
Data Inputstreamis,is1;
PrintStream os;
try
{
c=newSocket("localhost",8080);
}
catch(IOException e)
{
System.out.println(e);
}
try
{
os=newPrintStream(c.getOutputStream());
is=new DataInputStream(System.in);
is1=newDataInputStream(c.getInputStream());
do
{
System.out.println("client"); 
line=is.readLine(); os.println(line); 
if(!line.equals("exit"))
System.out.println("server:"+is1.readLine());
}while(!line.equals("exit"));
}
catch(IOException e)
{
System.out.println("socketclosed");
}
}
}