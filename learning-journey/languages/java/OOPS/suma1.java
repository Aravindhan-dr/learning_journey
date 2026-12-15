import java.util.*;
class bankaccount{
    int accountno;
    String name;
    int pin;
    int amount;
    private int balance=10000;
    public void withdrawl(int amount){
        if(amount>balance){
            System.out.println("Insufficient balance");
        }else{
            balance=balance-amount;
            System.out.println("Withdrawl successful. New balance: "+balance);
        }
    }
    int getbalance(){
        return balance;
    }
    void deposit(){
        System.out.println("Enter the amount to deposit: ");
        amount=new Scanner(System.in).nextInt();
        balance+=amount;
    }
    
}
public class suma1 {
    public static void main(String[] args){
        bankaccount b1=new bankaccount();
        b1.accountno=123456;
        System.out.println("Account number: "+b1.accountno);
        b1.name="Elon Musk";
        System.out.println("Account holder name: "+b1.name);
        Scanner in=new Scanner(System.in);
        do{
            System.out.println("Enter your pin: ");
            b1.pin=in.nextInt();
        }while(b1.pin!=2910);
        System.out.println("1. Deposit  2. Withdrawal");
        int get=in.nextInt();
        switch(get){case 1:
            System.out.println("Deposit");
            b1.deposit();
            b1.getbalance();
            
            System.out.println("Your balance is after deposit: "+b1.getbalance());
            break;
            case 2:
            System.out.println("Withdrawl");
            System.out.println("Enter the amount to withdraw: ");
            b1.amount=in.nextInt();
            b1.withdrawl(b1.amount);
            System.out.println("Your balance is: "+b1.getbalance());
            break;
            default:
            System.out.println("Invalid option");
        }
        // System.out.println("Enter the amount to withdraw: ");
        // b1.amount=in.nextInt();
        // b1.withdrawl(b1.amount);
        // System.out.println("Your balance is: "+b1.getbalance());
        // int get=in.nextInt();
    }
}
