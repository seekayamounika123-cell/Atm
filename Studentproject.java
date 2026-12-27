import java.util.Scanner;
class Studentproject
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        
        int total=0;
        int pass=0;
        int fail=0;
        int highest=0;
        System.out.println("Enter number of students :");
        int n=sc.nextInt();
for(int i=1;i<=n;i++)
{
    System.out.println("Enter marks of the students " +i +": ");
    int marks=sc.nextInt();
    total=total + marks;
    if(marks>=35)
    {
        pass++;
    }
    else{
        fail++;
    }
    if(marks>highest)
    {
        highest=marks;
    }
}
double average=total/n;
System.out.println("==================STUDENT REPORT=================");
System.out.println("Total marks : " +total);
System.out.println("Average marks : " +average);
System.out.println("Passed students : " +pass);
System.out.println("Failed students : " +fail);
System.out.println("Highest marks : " +highest);
        
    }
}