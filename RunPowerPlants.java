import java.util.Scanner;
public class RunPowerPlants {
    private static Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {

    	PowerPlantUnits myPowerPlantUnits = new PowerPlantUnits();
        char option;
        double power;
        int index;

        do {
            System.out.println("------------------------------------");
            myPowerPlantUnits.display();
            System.out.println("------------------------------------");
            System.out.print("(A)dd power plant, (R)emove power plant, e(X)it : ");
            option = Character.toUpperCase(keyboard.next().charAt(0));
            switch (option) {
                case 'A':
                    System.out.print("(C)oal or (G)as or (P)etroleum or (S)olar : ");
                    option = Character.toUpperCase(keyboard.next().charAt(0));
                    System.out.print("How many kW                 : ");
                    power = keyboard.nextInt();
                    if (option == 'C') {
                    		myPowerPlantUnits.addPowerPlant(new Coal(power));
                    } else if (option == 'G') {
                    		myPowerPlantUnits.addPowerPlant(new Gas(power));
                    } else if (option == 'P') {
                    		myPowerPlantUnits.addPowerPlant(new Petroleum(power));
		    } else {
                    		myPowerPlantUnits.addPowerPlant(new Solar(power));
		    }
                    break;
                case 'R':
                    System.out.print("Index of power plant to remove        : ");
                    index = keyboard.nextInt();
                    myPowerPlantUnits.removePowerPlant(index);
                    break;
            }
        } while (option != 'X');

    }
}
