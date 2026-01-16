import java.util.Scanner;
public class Input {
    public static void main (String[] args) {

        Scanner inputScanner= new Scanner(System.in);

        System.out.println();
        System.out.println("Searching For Session...");
        System.out.println("Connecting...");
        System.out.println("Loading Input Test...");

        int Errors=0;

        for (int X=0; X<=0;){
            System.out.println();
            System.out.println("Plese enter any Integer.");
            try {
                int Y = Integer.parseInt(inputScanner.nextLine());
                System.out.println("You entered: " + Y);
                X++;//Successful loop moving on.
            }
            catch (Exception e) {
                System.out.println("Invalid input.");
                Errors++;
                X=0;//Failed loop. Repeat.
            }
        }

        for (int X=0; X<=0;){//Same as above but for a Float instead of a Int.
            System.out.println();
            System.out.println("Plese enter any Float.");
            try {
                float Y = Float.parseFloat(inputScanner.nextLine());
                System.out.println("You entered: " + Y);
                X++;//Successful loop moving on.
            }
            catch (Exception e) {
                System.out.println("Invalid input.");
                Errors++;
                X=0;//Failed loop. Repeat.
            }
        }

        System.out.println();
        System.out.println("Plese enter any String.");//This one can't throw an error so no loop needed.
        String Y = inputScanner.nextLine();
        System.out.println("You entered: " + Y);

        String fullName="";
        for (int X=0; X<=0;){
            System.out.println();
            System.out.println("Please enter your first and last name.");//Part two.
            fullName = inputScanner.nextLine();
            try {
                String[] name = fullName.split(" ");//The internet is a wonderful thing.
                if (name.length==2){
                    System.out.println("Hello Mr/Ms " + name[1] + " or may I call you " + name[0] + "?");
                    X++;
                }
                else {//This will through if the name is more than two words.
                    System.out.println("Invalid input.");
                    Errors++;
                    X=0;
                }
            }
            catch (Exception e) {//This will through if the name is one word.
                System.out.println("Invalid input.");
                Errors++;
                X=0;
            }
        }

        System.out.println();
        System.out.println("Testing Complete.");
        System.out.println("User Performance: " + Errors + " Failed Inputs.");
        if (Errors==0){//I decided it would be fun if the User is punished for trying to break the code.
            System.out.println("Above Average Performance Detected...");
            System.out.println("Thank you for your cooperation. Have a nice day.");
        }
        else {
            if (Errors==1) {
                System.out.println("Average Performance Detected...");
                System.out.println("Thank you for your cooperation.");
            }
            else {
                if (Errors==2) {
                    System.out.println("Below Average Performance Detected...");
                    System.out.println("Please read the instructions more carefully next time.");
                }
                else {
                    System.out.println("Failed Performance Detected...");
                    System.out.println("Reporting Incident...");
                    System.out.println("Updating User Database...");
                    System.out.println("User Blacklisted.");
                    System.out.println();
                    System.out.println("Good bye " + fullName + ".");
                }
            }
        }

        inputScanner.close();
        System.out.println();
        System.out.println("Terminating Session...");
        System.out.println("Error: No Session Detected.");
        System.out.println();
    }
}