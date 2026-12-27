import java.util.Scanner;
class ATMproject
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int balance=5000;
        
        while(true)
        {
          System.out.println("=========ATM MENU===========");
System.out.println("1.CHECK BALANCE ");
System.out.println("2.DEPOSIT MONEY ");
System.out.println("3.WITHDRAW MONEY ");
System.out.println("4.EXIT ");
System.out.println("Enter your choice ");
int choice=sc.nextInt();
switch(choice)
{
    case 1:
        System.out.println("AVAILABLE BALANCE " +balance);
        break;
    case 2:
        System.out.println("ENTER DEPOSIT AMOUNT ");
    int deposit=sc.nextInt();
    if(deposit>0)
    {
        balance=balance+deposit;
        System.out.println("DEPOSIT SUCESSFULL....");
System.out.println(" BALANCE " +balance);
}
else{
    System.out.println("INVALID AMOUNT... ");
    break;
    }
    case 3:
        System.out.println("ENTER WITHDRAWAL AMOUNT");
        int withdraw=sc.nextInt();
        if(withdraw<=0)
        {
            System.out.println("INVALID AMOUNT");

        }
        else if(withdraw<=balance){
            balance=balance-withdraw;
            System.out.println("BALANCE " +balance);
        }
        else{
            System.out.println("INSUFFICIENT BALANCE!!!");

        }
        break;
        case 4:
        System.out.println("THANK YOU FOR USING ATM....");
        break;
default:
    System.out.println("INVALID CHOICE....");



}




            
        }
    }
}