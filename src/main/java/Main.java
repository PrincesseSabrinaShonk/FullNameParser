import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter your name: ");
        String fullname = scanner.nextLine();
        //String fullname = "Princesse Sabrina S";

        System.out.println(fullname);

        int indexOfFirstSpace = fullname.indexOf(" ");

        String firstName = fullname.substring(0, indexOfFirstSpace);

        String temp = fullname.substring(indexOfFirstSpace + 1);
        int indexOfFirstSpaceInTemp = temp.indexOf(" ");

        String middleName;
        String lastName;

        if(indexOfFirstSpaceInTemp < 0){
            middleName = "";
            lastName = temp;
        }
        else{
            middleName = temp.substring(0, indexOfFirstSpaceInTemp);
            lastName = temp.substring(indexOfFirstSpaceInTemp + 1);
        }

        System.out.println("First Name: " + firstName);
        System.out.println("Middle Name: " + middleName);
        System.out.println("Last Name: " + lastName);

    }
}

