




import java.util.Random;
import java.util.Scanner;
public class main{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        Random rand=new Random();
        System.out.println("PLEASE CEATE AN ACCOUNT");
        String name="";
        int age=0;
        int day=0;
        int month=0;
        int year=0;
        long mob_no=0;
        long aad_no=0;
        String address="";
        String Bank_name="";
        String Branch="";
        String IFSC_code="";
        long acc_no=0;
        int amount=0;
        int credit_amount=0;
        int debit_amount=0;
        int balance=0;
        int choice2=0;
        sc.nextLine();
        System.out.println("Enter name");
        name=sc.nextLine();
        System.out.println("Enter age");
        age=sc.nextInt();
        System.out.println("Enter your day from DOB:");
        day=sc.nextInt();
        System.out.println("Enter your month from DOB:");
        month=sc.nextInt();
        System.out.println("Enter your year from DOB:");
        year=sc.nextInt();
        System.out.println("Enter your mobile number:");
        mob_no=sc.nextLong();
        System.out.println("Enter your aadhar number:");
        aad_no=sc.nextLong();
        System.out.println("Enter your address:");
        address=sc.nextLine();
        sc.nextLine();
        System.out.println("Enter the amount you will put:");
        amount=sc.nextInt();
        sc.nextLine();
        System.out.println("In which Bank would you like to open the account?SBI/HDFC/UNION_BANK");
        Bank_name=sc.nextLine();
        System.out.println("In which Branch would you like to open the account?AMBATTUR/ANNA_NAGAR/PORUR/KOYAMBEDU");
        Branch=sc.nextLine();
        if(Branch.equals("AMBATTUR"))
        {
            if(Bank_name.equals("SBI"))
            {
                IFSC_code="SBIN007435";
            }
            else if(Bank_name.equals("HDFC"))
            {
                IFSC_code="HDFC007435";
            }
            else if(Bank_name.equals("UNION_BANK"))
            {
                IFSC_code="UNBN007435";
            }
        }
        else if(Branch.equals("ANNA_NAGAR"))
        {
            if(Bank_name.equals("SBI"))
            {
                IFSC_code="SBIN006335";
            }
            else if(Bank_name.equals("HDFC"))
            {
                IFSC_code="HDFC006335";
            }
            else if(Bank_name.equals("UNION_BANK"))
            {
                IFSC_code="UNBN006335";
            }
        }
        else if(Branch.equals("PORUR"))
        {
            if(Bank_name.equals("SBI"))
            {
                IFSC_code="SBIN009735";
            }
            else if(Bank_name.equals("HDFC"))
            {
                IFSC_code="HDFC009735";
            }
            else if(Bank_name.equals("UNION_BANK"))
            {
                IFSC_code="UNBN009735";
            }
        }
        else if(Branch.equals("KOYAMBEDU"))
        {
            if(Bank_name.equals("SBI"))
            {
                IFSC_code="SBIN005895";
            }
            else if(Bank_name.equals("HDFC"))
            {
                IFSC_code="HDFC005895";
            }
            else if(Bank_name.equals("UNION_BANK"))
            {
                IFSC_code="UNBN005895";
            }
        }
        System.out.println("Thank you , Your account has been successfully created.");
        System.out.println("1 for viewing Passbook/2 for Balance and Transaction history");
        int choice1=sc.nextInt();
        switch(choice1)
        {
        case 1:
            System.out.println("YOUR PASSBOOK");
            System.out.println("Bank:"+Bank_name);
            System.out.println("Name:"+name);
            System.out.println("Date of birth:"+day+"/"+month+"/"+year);
            System.out.println("Mobile number:"+mob_no);
            acc_no = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
            System.out.println("Account number:"+acc_no);
            System.out.println("Branch:"+Branch);
            System.out.println("IFSC code:"+IFSC_code);
            break;
            case 2:
              System.out.println("Your balance:"+amount);
              System.out.println("If you want to credit money give 1 or if you want to debit money give 2.");
              choice2=sc.nextInt();
              switch(choice2)
              {
                case 1:
                    System.out.println("Enter the Credit amount:");
                    credit_amount=sc.nextInt();
                    balance=amount+credit_amount;
                    System.out.println("Your initial balance:"+amount);
                    System.out.println("Your final balance:"+balance);
                    break;
                case 2:
                    System.out.println("Enter the Debit amount:");
                    debit_amount=sc.nextInt();
                    balance=amount-debit_amount;
                    System.out.println("Your initial balance:"+amount);
                    System.out.println("Your final balance:"+balance);
                    break;
              }
        
        default:
            System.out.println("Exit");
            break;
        }
    }
}

















