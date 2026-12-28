import java.util.Scanner;


class ATMbank{
    private String accountHOlderName;//name of account holder
    private long  balance=5000;//balance


    //display the balance
    public long getBalance(){

        return balance;
    }

    //method used to deposit amount
    public void deposit(long amount ){

        if(amount > 0 ){
            balance += amount;
            System.out.println("amount added successfully.");
            System.out.println("total balance ="+balance);
        }
        else{
            System.out.println("deposit a valid amount.");
        }

    }

    //method to withdraw amount the user will give
    public void withdraw(long amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
            System.out.println("amount withdrawn successfully");
        }
        else if(amount <= 0){
            System.out.println("please enter valid amount.");
        }
        else{
            System.out.println("insufficient balance.");
        }
        System.out.println("total balance = "+balance);
    }


    //constructor
    ATMbank(String name){

        accountHOlderName = name;
    }

    //method to display the account holder name
    public void getName(){
        System.out.println(accountHOlderName);
    }

}




public class ProjectBank {
    public static void main(String []args){

        Scanner s = new Scanner(System.in);

        ATMbank p1 = new ATMbank("Suhani Patil");//obj1
        ATMbank p2 = new ATMbank("sakshi yedge");//obj2

        ATMbank selectedAccount;//variable to use to store obj reference

        //number of accounts
        System.out.println("select account");
        System.out.println("1.suhani patil");
        System.out.println("2.sakshi yedge");

        int accountHolder = s.nextInt();//takes input for account selection

        //if else to refer back the userinput to the object
        if(accountHolder == 1){
            selectedAccount = p1;
        }
        else if(accountHolder == 2){
            selectedAccount = p2;
        }
        else {
            System.out.println("enter options which are only  available above.");
            return;
        }

        //print the name of account selected
        System.out.println("account selected.");
        selectedAccount.getName();

        int choice = 1;
        //for continution of actions so the user can perform easily
        while(choice != 0){
            System.out.println();
            System.out.println("1.check balance.");
            System.out.println("2.deposit an amount.");
            System.out.println("3.withdraw an amount.");
            System.out.println("0.exit. ");
            choice = s.nextInt();
            switch(choice) {
                case 0:
                    break;

                case 1:

                    System.out.println("Total balance = " + selectedAccount.getBalance());

                    break;
                case 2:
                    System.out.print("Enter amount you want to deposit =");
                    long amount = s.nextLong();

                    selectedAccount.deposit(amount);

                    break;
                case 3:
                    System.out.print("enter amount you want to withdraw =");
                    long withdrawAmount = s.nextLong();
                    selectedAccount.withdraw(withdrawAmount);

                    break;

                default:
                    System.out.println("please select the valid option above.");
                    break;
            }
        }
        s.close();
    }

}
