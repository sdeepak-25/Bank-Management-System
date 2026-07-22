/*import java.util.Scanner;
public class main{
    public static void main(String []args){
       Scanner sc=new Scanner(System.in);
       int length=sc.nextInt();
       int breadth=sc.nextInt();
       int area = length*breadth;
       int perimeter=2*(length+breadth);
       System.out.println("Area = "+ area);
       System.out.println("Perimeter = "+ perimeter);
       sc.close();
}
}*/



/*import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 1. Get input from the user
        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();
        
        // 2. Apply the conversion formula
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;
        
        // 3. Display the result
        System.out.println(celsius + "°C is equal to " + fahrenheit + "°F");
        
        sc.close();
    }
}*/




/*import java.util.Scanner;

public class SwapWithTemp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();
        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();
        
        System.out.println("Before swap: a = " + a + ", b = " + b);
        
        // Swapping logic using a temporary variable
        int temp = a;
        a = b;
        b = temp;
        
        System.out.println("After swap: a = " + a + ", b = " + b);
        
        sc.close();
    }
}*/



/*import java.util.Scanner;

public class SwapWithoutTemp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();
        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();
        
        System.out.println("Before swap: a = " + a + ", b = " + b);
        
        // Swapping logic using arithmetic operators
        a = a + b; 
        b = a - b; 
        a = a - b; 
        
        System.out.println("After swap: a = " + a + ", b = " + b);
        
        sc.close();
    }
}*/




/*import java.util.Scanner;

public class SimpleInterestCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 1. Input Principal, Rate, and Time from user
        System.out.print("Enter the Principal amount: ");
        double principal = sc.nextDouble();
        
        System.out.print("Enter the Rate of interest (in %): ");
        double rate = sc.nextDouble();
        
        System.out.print("Enter the Time period (in years): ");
        double time = sc.nextDouble();
        
        // 2. Calculate Simple Interest using the formula
        double simpleInterest = (principal * rate * time) / 100;
        
        // 3. Display the result
        System.out.println("\n--- Calculation Result ---");
        System.out.println("Principal Amount: " + principal);
        System.out.println("Rate of Interest: " + rate + "%");
        System.out.println("Time Period     : " + time + " years");
        System.out.println("Simple Interest : " + simpleInterest);
        
        // Optional: Display total accumulated amount (Principal + SI)
        double totalAmount = principal + simpleInterest;
        System.out.println("Total Amount    : " + totalAmount);
        
        sc.close();
    }
}*/




/*import java.util.Scanner;

public class StudentMarksCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 1. Input marks for 5 subjects
        System.out.println("Enter marks for 5 subjects (out of 100 each):");
        
        System.out.print("Subject 1: ");
        double sub1 = sc.nextDouble();
        
        System.out.print("Subject 2: ");
        double sub2 = sc.nextDouble();
        
        System.out.print("Subject 3: ");
        double sub3 = sc.nextDouble();
        
        System.out.print("Subject 4: ");
        double sub4 = sc.nextDouble();
        
        System.out.print("Subject 5: ");
        double sub5 = sc.nextDouble();
        
        // 2. Calculations
        double totalMarks = sub1 + sub2 + sub3 + sub4 + sub5;
        
        // Average is total divided by the number of subjects (5)
        double averageMarks = totalMarks / 5;
        
        // Percentage = (Total Marks Obtained / Maximum Total Marks) * 100
        // Maximum Total Marks = 5 * 100 = 500
        double percentage = (totalMarks / 500) * 100;
        
        // 3. Display Results
        System.out.println("\n--- Performance Report ---");
        System.out.println("Total Marks   : " + totalMarks + " / 500");
        System.out.println("Average Marks : " + averageMarks);
        System.out.println("Percentage    : " + percentage + "%");
        
        sc.close();
    }
}*/


//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~//


/*import java.util.Scanner;
public class main{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int number=sc.nextInt();
        if(number%2==0)
        {
            System.out.println("Even number");
        }
        else
        {
            System.out.println("Odd number");   
        }
        sc.close();
    }
}*/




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




/*import java.util.Random;
import java.util.Scanner;
public class main{
  public static void main(String []args){
    Scanner sc=new Scanner(System.in);
    Random rand =new Random();
    System.out.println("WELCOME TO ROCK PAPER AND SCISSORS GAME");
    System.out.println("1 for ROCK/2 FOR PAPER/3 FOR SCISSORS");
    System.out.println("Enter your input:");
    int user_inp_num=sc.nextInt();
    int comp_inp_num=(int)(Math.random() * 3) + 1;
    if(user_inp_num==1)
    {
        System.out.print("YOUR INPUT:ROCK\n");
    }
    else if(user_inp_num==2)
    {
        System.out.print("YOUR INPUT:PAPER\n");
    }
    else
    {
        System.out.print("YOUR INPUT:SCISSORS\n");
    }
    if(comp_inp_num==1)
    {
        System.out.print("COMPUTER INPUT:ROCK\n");
    }
    else if(comp_inp_num==2)
    {
        System.out.print("COMPUTER INPUT:PAPER\n");
    }
    else
    {
        System.out.print("COMPUTER INPUT:SCISSORS\n");
    }
    if(user_inp_num==1)
    {
        if(comp_inp_num==1)
        {
               System.out.print("DRAW");
        }
        else if(comp_inp_num==2)
        {
               System.out.print("COMPUTER WON");
        }
        else
        {
               System.out.print("YOU WON");
        }
    }
    else if(user_inp_num==2)
        {
            if(comp_inp_num==1)
            {
               System.out.print("YOU WON");
            }
            else if(comp_inp_num==2)
            {
               System.out.print("DRAW");
            }
            else
            {
               System.out.print("COMPUTER WON");
            }
        }
    else if(user_inp_num==3)
    {
        if(comp_inp_num==1)
        {
               System.out.print("COMPUTER WON");
        }
        else if(comp_inp_num==2)
        {
               System.out.print("YOU WON");
        }
        else
        {
               System.out.print("DRAW");
        }
    }sc.close();
  }
}*/






/*import java.util.Scanner;
public class main{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        double pizza_amount;
        double cheese_amount=23.7;
        int lava_amount=40;
        double juice_amount=60.5;
        String yes_no;
        System.out.println("WELCOME TO PIZZA SHOP");
        System.out.println("MENU");
        System.out.println("1.Double cheese magarita");
        System.out.println("2.Indian tandoori");
        System.out.println("3.pepperoni");
        System.out.println("4.Farmhouse");
        System.out.println("5.Magic mushroom");
        System.out.println("6.Full loaded veg blast");
        System.out.println("7.Magic prawn cracker");
        System.out.println("Enter your choice:");
        int choice=sc.nextInt();
        switch(choice)
        {
          case 1:
              System.out.println("You ordered Double Cheese Magarita pizza\n");
              pizza_amount=190.2;
              sc.nextLine();
              System.out.print("Do you want Extra cheese\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                  System.out.println("Cheese = 23.7$\n");
                  pizza_amount+=cheese_amount;
              }
              System.out.println("Do you want choco lava cake?");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Lava = 40$\n");
                 pizza_amount+=lava_amount;
              }
              System.out.println("Do you want juice?\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Juice = 60.5$\n");
                 pizza_amount+=juice_amount;
              }
              System.out.println("So the total amount will be "+pizza_amount);
              break;
              case 2:
                 System.out.println("You ordered Indian tandoori pizza\n");
              pizza_amount=200.9;
              sc.nextLine();
              System.out.print("Do you want Extra cheese\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                  System.out.println("Cheese = 23.7$\n");
                  pizza_amount+=cheese_amount;
              }
              System.out.println("Do you want choco lava cake?");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Lava = 40$\n");
                 pizza_amount+=lava_amount;
              }
              System.out.println("Do you want juice?\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Juice = 60.5$\n");
                 pizza_amount+=juice_amount;
              }
              System.out.println("So the total amount will be "+pizza_amount);
              break;
            case 3:
                System.out.println("You ordered Pepperoni pizza\n");
              pizza_amount=180.5;
              sc.nextLine();
              System.out.print("Do you want Extra cheese\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                  System.out.println("Cheese = 23.7$\n");
                  pizza_amount+=cheese_amount;
              }
              System.out.println("Do you want choco lava cake?");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Lava = 40$\n");
                 pizza_amount+=lava_amount;
              }
              System.out.println("Do you want juice?\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Juice = 60.5$\n");
                 pizza_amount+=juice_amount;
              }
              System.out.println("So the total amount will be "+pizza_amount);
              break;
            case 4:
                System.out.println("You ordered Farmhouse pizza\n");
              pizza_amount=290.2;
              sc.nextLine();
              System.out.print("Do you want Extra cheese\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                  System.out.println("Cheese = 23.7$\n");
                  pizza_amount+=cheese_amount;
              }
              System.out.println("Do you want choco lava cake?");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Lava = 40$\n");
                 pizza_amount+=lava_amount;
              }
              System.out.println("Do you want juice?\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Juice = 60.5$\n");
                 pizza_amount+=juice_amount;
              }
              System.out.println("So the total amount will be "+pizza_amount);
              break;
              case 5:
                System.out.println("You ordered Magic mushroom pizza\n");
              pizza_amount=150.7;
              sc.nextLine();
              System.out.print("Do you want Extra cheese\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                  System.out.println("Cheese = 23.7$\n");
                  pizza_amount+=cheese_amount;
              }
              System.out.println("Do you want choco lava cake?");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Lava = 40$\n");
                 pizza_amount+=lava_amount;
              }
              System.out.println("Do you want juice?\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Juice = 60.5$\n");
                 pizza_amount+=juice_amount;
              }
              System.out.println("So the total amount will be "+pizza_amount);
              break;
              case 6:
              System.out.println("You ordered Full loaded veg blast pizza\n");
              pizza_amount=170.0;
              sc.nextLine();
              System.out.print("Do you want Extra cheese\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                  System.out.println("Cheese = 23.7$\n");
                  pizza_amount+=cheese_amount;
              }
              System.out.println("Do you want choco lava cake?");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Lava = 40$\n");
                 pizza_amount+=lava_amount;
              }
              System.out.println("Do you want juice?\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Juice = 60.5$\n");
                 pizza_amount+=juice_amount;
              }
              System.out.println("So the total amount will be "+pizza_amount);
              break;
              case 7:
              System.out.println("You ordered Magic prawn cracker pizza\n");
              pizza_amount=237.2;
              sc.nextLine();
              System.out.print("Do you want Extra cheese\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                  System.out.println("Cheese = 23.7$\n");
                  pizza_amount+=cheese_amount;
              }
              System.out.println("Do you want choco lava cake?");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Lava = 40$\n");
                 pizza_amount+=lava_amount;
              }
              System.out.println("Do you want juice?\n");
              yes_no=sc.nextLine();
              if(yes_no.equals("yes")||yes_no.equals("YES"))
              {
                 System.out.println("Juice = 60.5$\n");
                 pizza_amount+=juice_amount;
              }
              System.out.println("So the total amount will be "+pizza_amount);
              break;
              default:
                System.out.println("Invalid choice");
        }  
        System.out.println("Thank you for purchasing!"); 
    }
}*/









/*import java.util.Scanner;
public class main{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        if(a>b)
         {System.out.println(a+" is greater than "+b);}
        else
         {System.out.println(b+" is greater than "+a);}
         sc.close();
    }
}*/







/*import java.util.Scanner;
public class main{
    public static void main(String []args){
          Scanner sc=new Scanner(System.in);
          System.out.println("Enter 2 numbers:");
          int a=sc.nextInt();
          int b=sc.nextInt();
          System.out.println("The addition is "+(a+b));
          System.out.println("The subraction is "+(a-b));
          System.out.println("The multiplication is "+(a*b));
          System.out.println("The division is "+(a/b));
          System.out.println("The remainder is "+(a%b));
          sc.close();
    }
}*/












