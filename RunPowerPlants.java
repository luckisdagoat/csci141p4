import java.util.Scanner;

public class RunPowerPlants {
    private static Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {

        PowerPlantUnits myPowerPlantUnits = new PowerPlantUnits();
        char menuOption;
        char plantType;
        double power;
        int index;

        do {
            System.out.println("------------------------------------");
            myPowerPlantUnits.display();
            System.out.println("------------------------------------");
            System.out.print("(A)dd power plant, (R)emove power plant, e(X)it : ");

            menuOption = Character.toUpperCase(keyboard.next().charAt(0));

            switch (menuOption) {
                case 'A':
                    System.out.print("(C)oal or (G)as or (P)etroleum or (S)olar : ");
                    plantType = Character.toUpperCase(keyboard.next().charAt(0));

                    System.out.print("How many kW : ");
                    power = keyboard.nextDouble();

                    if (plantType == 'C') {
                        myPowerPlantUnits.addPowerPlant(new Coal((int) power));
                    } else if (plantType == 'G') {
                        myPowerPlantUnits.addPowerPlant(new Gas((int) power));
                    } else if (plantType == 'P') {
                        myPowerPlantUnits.addPowerPlant(new Petroleum((int) power));
                    } else if (plantType == 'S') {
                        myPowerPlantUnits.addPowerPlant(new Solar((int) power));
                    } else {
                        System.out.println("Invalid power plant type.");
                    }
                    break;

                case 'R':
                    System.out.print("Index of power plant to remove: ");
                    index = keyboard.nextInt();
                    myPowerPlantUnits.removePowerPlant(index);
                    break;

                case 'X':
                    // exit
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (menuOption != 'X');
    }
}