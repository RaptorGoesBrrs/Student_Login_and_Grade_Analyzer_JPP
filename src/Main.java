import Exceptions.*;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
/// initialization
    Scanner scanInput = new Scanner(System.in);

    String studentUsername = new String();
    double[] studentGrades = new double[5];

    boolean userNameIsValid = false;
/// Loop until name has been entered; exception for name should not have number.
    while (!userNameIsValid){
        try {
            System.out.printf("Input your username");
            System.out.printf("%n> ");
            studentUsername = scanInput.nextLine();
            isUsernameValid(studentUsername);
            userNameIsValid = true;
        }catch (NotVaildNameException e){
            System.out.printf("Error: %s%n",e.getMessage());
        }finally {
            System.out.printf("-----------------%n");
        }
    }
    System.out.printf("Username length: %d%n",studentUsername.length());
    System.out.printf("First character: %s%n",studentUsername.charAt(0));
    System.out.printf("-----------------%n");

/// Loop until grades is full; exception for entering anything other than number, number isn't from 0 to 100.
    for (int i=0; i < studentGrades.length; i++){

            try {
                System.out.printf("Input your grade for class %d",(i+1));
                System.out.printf("%n> ");
                double userGrade = scanInput.nextDouble();
                isGradeValid(userGrade);
                studentGrades[i] = userGrade;
            }catch (NotVaildGradeException e){
                System.out.printf("Error: %s%n",e.getMessage());
                i--;
            }catch (InputMismatchException ie){
                System.out.printf("Error: this not a number, please input a real number%n");
                scanInput.next();
                i--;
            }finally {
                System.out.printf("-----------------------%n");
            }
        }

        for (double g : studentGrades){
            System.out.printf("G: %f%n",g);
        }

        outPuttingResults(studentGrades);
        scanInput.close();
        System.out.printf("Program Ends Here!");
    }


    /**
     *
     * @param studentUsername
     * @throws NotVaildNameException
     */
    public static void isUsernameValid(String studentUsername)throws NotVaildNameException{

        if (!studentUsername.matches("[a-zA-Z]+")){
            throw new NotVaildNameException("'"+studentUsername+"' is not a valid name, please input ur real name");
        }
    }

    /**
     *
     * @param studentGrade
     * @throws NotVaildGradeException
     */
    public static void isGradeValid(double studentGrade)throws NotVaildGradeException{

        if (studentGrade < 0 || studentGrade > 100){
            throw new NotVaildGradeException("you input "+studentGrade+" which is outside the range from 0 to 100");
        }
    }

    /**
     *
     * @param studentGrades
     */
    public static void outPuttingResults(double[] studentGrades){

        double totalGrades = 0;
        double avgGrades;
        double highestGrade = 0;
        double lowestGrade = 100;
        for (double g : studentGrades){
            totalGrades += g;

            if (g >= highestGrade){
                highestGrade = g;
            }else if (g <= lowestGrade){
                lowestGrade = g;
            }
        }
        avgGrades = totalGrades / studentGrades.length;
        System.out.printf("Average grades: %.1f %n",avgGrades);
        System.out.printf("Highest Grade: %.1f %n",highestGrade);
        System.out.printf("Lowest Grade: %.1f %n",lowestGrade);

    }
}