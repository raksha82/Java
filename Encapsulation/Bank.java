class BankDetails
{
   private double balance;
   
   public void Deposit(int money)
   {
     if(money>0)
     {
        balance += money;
        System.out.println("Your Amount Deposited Successfully !!");
     }
     
     else
     {
       System.out.println("Operation Failed !!! Invalid Amount");
     }
   }
   
   public void Withdraw(int value)
   {
      if(value<0 )
      {
      
      System.out.println("Amount Should not be Negative");
      }
      
      else 
      {
          if(value<=balance)
          {
          System.out.println("Withdraw Successfull!!");
          balance -= value;
          }
          
          else
         {
         System.out.println("Insufficient Balance");
         }
      }
      
      
      
   }
   
   public double getBalance()
   {
      return balance;
   }

}


public class Bank
{
   public static void main (String[] args)
   {
   BankDetails b1=new BankDetails();
   System.out.println(b1.getBalance());
   b1.Deposit(-9000);
   b1.Deposit(9000);
   System.out.println(b1.getBalance());
   b1.Withdraw(-6000);
   b1.Withdraw(4500);
   System.out.println(b1.getBalance());
   
   
   System.out.println();
   BankDetails b2=new BankDetails();
   System.out.println(b2.getBalance());
   }

}
