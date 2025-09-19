import java.util.Scanner;
public class FootballPlayer {
    public static void main(String[] args) {
        // declaration of variables
        String name;
        int age;
        double height;
        double weight;
        int jersey_number;
        {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter values for player details");
            name = input.nextLine();
            System.out.print("Enter values for player age");
            age = input.nextInt();
            System.out.print("Enter values for player height");
            height = input.nextDouble();
            System.out.print("Enter values for player weight");
            weight = input.nextDouble();
            System.out.print("Enter values for player jersey number");
            jersey_number = input.nextInt();
            System.out.print("The name of the football player is " + name
                    + " and the age is " + age + " and the height is " + height
                    + " and the weight is " + weight + " and the jersey number is ");


        }

    }}
