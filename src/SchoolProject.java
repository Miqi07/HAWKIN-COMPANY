import java.util.Date;
import java.util.Random;
import java.util.Scanner;


 enum Streams {East,West,South,Central,North}
public class SchoolProject {
    public static void main(String[] args) {

        Random random = new Random();
        Date date = new Date();
        Scanner scanner = new Scanner(System.in);

//the date and heading of the document
        System.out.println("SCHOOL DETAILS");
        System.out.println("The date is : " + date);

        //Let us get the users role at school
        System.out.println("Are you a student / Parent / Administrator?");
        String role = scanner.next();

        while(role.isEmpty()){
            System.out.println("You didn't enter your role  ");
            role = scanner.next();
        }

        //the variables in the if statement
        String Parent ="You are a Parent";
        String Administrator ="You are a Administrator";
        String Student ="You are a Student";
       
       
        if(role.equalsIgnoreCase("parent")){

            String Parentname =scanner.next();
            System.out.println(Parent);

            System.out.println("Enter your adress");
            String Adress =scanner.next();

            System.out.println(" Thank you for using our program , "
                    + "Mr/Ms " + Parentname + " from " + Adress);
        //We are getting the parent name and printing that

        } else if (role.equalsIgnoreCase("Student")) {
            System.out.println(Student);
            //Getting the fees the child has to pay
            System.out.println("How much is the total fees");
            int total_fees = scanner.nextInt();//entered by user
            //How much the student has to pay
            System.out.println("How much have you paid on your fees so far");
            int fees_paid = scanner.nextInt();

            while(total_fees<=0){
                System.out.println("How much is the total fees");
                 total_fees = scanner.nextInt();//entered by user
                //How much the student has to pay
                System.out.println("How much have you paid on your fees so far");
                 fees_paid = scanner.nextInt();



                System.out.println("Please enter the  correct total fees");
                System.out.println("How much is the total fees");
                total_fees = scanner.nextInt();//entered by user
                //How much the student has to pay
                System.out.println("How much have you paid on your fees so far");
                 fees_paid = scanner.nextInt();


            }
            //Let us get the student balance
            int balance = total_fees - fees_paid;
            System.out.println("Your balance is " + balance);


            System.out.println("Enter your class," +
                    " Form: ");

            //if they are children let us get their class and stream
            int Class =  Integer.parseInt(scanner.next());
            System.out.println("You are in Foam "+ Class);

           int random_stream = random.nextInt(Streams.values().length);
            System.out.printf("You are in Foam "+ Class +"%1d " , random_stream+"E");


        }else{
            System.out.println(Administrator);
            System.out.println("Thank you for using our program");
        }
        

        //the users  first name
        System.out.println("Enter your Surname");
        String name1 = scanner.next();

        //the users second name
        System.out.println("Enter your other name");
        String name2 = scanner.next();

        //Let us get the initials of the users name
        char initials = name1.charAt(0);
        char initials2 = name2.charAt(0);

        //let us get the users age
        System.out.println("Enter your age");
        int age = scanner.nextInt();
        
        //Let us make sure the user writes numbers
        while (age<0) {
            System.out.println("Invalid age");
            age = scanner.nextInt();
            
        }
        
        //Let us get the users gender
        System.out.println("Enter your gender");
        String gender = scanner.next();
        boolean genderf = gender.equalsIgnoreCase("female");
        boolean genderm = gender.equalsIgnoreCase("male");

        //Let us make sure they give the right input
        while(!genderf && !genderm){
            System.out.println("You didn't enter your gender");
            gender = scanner.next();
            genderf = gender.equalsIgnoreCase("female");
            genderm = gender.equalsIgnoreCase("male");
        }
        if(genderm){
            System.out.println("You are Male");
        }else{
            System.out.println("You are Female");
        }





    }
}