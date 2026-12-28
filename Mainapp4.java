import java.util.Scanner;
interface Pay{
    void pay();

}

class UPIpayment implements Pay{
    public void pay(){
        System.out.println("pay using UPI");
    }
}

class NetbankingPayment implements Pay{
    public void pay(){
        System.out.println("pay using upi");
    }

}

class checkout{
    void processPayment(Pay payment){
        payment.pay();
    }
}
public class Mainapp4 {
    public static void main(String [] args){

        Scanner s = new Scanner(System.in);
        Pay UPI = new UPIpayment();
        Pay Net = new NetbankingPayment();



        checkout c = new checkout();

        System.out.println("1.Payment through UPI");
        System.out.println("2.Payment through NETbanking");
        System.out.println("enter your choice: ");
        int user_Input = s.nextInt();

        switch (user_Input){
            case 1:
                c.processPayment(UPI);
                break;
            case 2:
                c.processPayment(Net);
                break;
            default:
                System.out.println("enter valid option");




        }







    }
}
