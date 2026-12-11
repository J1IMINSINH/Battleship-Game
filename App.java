
/** This is a battleship game code written by Jaiminsinh Chauhan
 * It's the Version 1.2.0.
 * It has the size limit of 10 with options to how many ship needs to be added by the user.
 * The number of chances a user can get is the twice the amount of ships on the grip.
 * The new Features that are added are that the user gets the ability to create a custom map for themselves and then play the map they created 
 * in the game.
 * There are still a lot of features that are need to be added.
 * 
 * Features added :-
 * - The number system implemented as the real game like 1A, 2B and so on.
 * - make sure the code runs untill the user wants it to end.
 */
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) throws IOException {
        // Creating a scanner to scan the user input.
        try (Scanner scan = new Scanner(System.in)) {

            // Asking the name of the player so we can have a personal greeting message for
            // the user.
            System.out.print("Pls Enter your Name: ");
            String name = scan.nextLine();

            // Makeing the code repeat.
            boolean check = true;

            while (check) {

                // Greeting the user and asking them to make a desicion to continue the program.
                System.out.printf("Welcome! %s to the Battleship Game!\nPls make a selection to continue....\n", name);
                System.out.printf(
                        "1. Create a custom Map. \n2. Generate a Random Map.\n3. Choose a Custom Map.\n0. Exit\n\n\nWhat would you like to do ?");

                // getting the user Selection.
                int choice = scan.nextInt();

                // If it's a 1 then the user wants to create a custom map which can be played
                // later.
                if (choice == 1) {

                    // A message to let them know their choice.
                    System.out.println("Creating a custom Map......\n\n\n");

                    // Asking for the name of the Map.
                    System.out.println("Pls Enter the Name of the Custom Map: ");

                    // Clearing the buffer created by the scanner.
                    scan.nextLine();
                    String mapName = scan.nextLine();

                    // Setting the size of the Map with a cap of 10.
                    System.out.print("Enter the Grid Size(max - 10): ");
                    int size = scan.nextInt();

                    // cuz Arrays starts at 0.
                    size++;

                    // Creating the map with a 2D array.
                    String[][] map = new String[size][size];

                    // Initialising the array.
                    for (int i = 0; i < size; i++) {
                        for (int j = 0; j < size; j++) {
                            map[i][j] = ".";
                        }
                    }

                    // For board details
                    String[] alpha = { "0", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J" };

                    for (int i = 0; i < size; i++) {
                        map[0][i] = alpha[i];
                        String gridDet = String.valueOf(i);
                        map[i][0] = gridDet;
                    }

                    // Printing a demo Map.
                    for (int i = 0; i < size; i++) {
                        for (int j = 0; j < size; j++) {
                            if(i < 10){
                                System.out.print(" " + map[i][j]);
                            } else {
                                System.out.print(map[i][j] + " ");
                            }
                        }
                        System.out.println();
                    }

                    // asking the user how many ships they want to add.
                    System.out.println("How many ships do you want to add ? ");
                    int numOfShips = scan.nextInt();
                    scan.nextLine();

                    // A loop untill the desired number of ships are added on the Map.
                    for (int i = 0; i < numOfShips; i++) {

                        // Taking the locations of the ships.
                        System.out.print("Enter the location of the Ship (aA, bB, cC....): ");
                        String input = scan.nextLine();

                        // Breaking the input to get the row and column of the ship.
                        char firstCoOr = input.charAt(0);
                        String first = String.valueOf(firstCoOr);
                        Integer firstNum = Integer.valueOf(first);
                        char secondCoOr = input.charAt(1);
                        String second = String.valueOf(secondCoOr);
                        int coOr1 = 0;
                        int coOr2 = 0;

                        // Finding the correct row and column by checking the outer row and column.
                        for (int j = 0; j < size; j++) {
                            if (firstNum == j) {
                                coOr1 = j;
                                break;
                            }
                        }
                        for(int j = 0; j < size; j++) {
                            if (second.equals(alpha[j])) {
                                coOr2 = j;
                                break;
                            }
                        }

                        // Setting the ship at the entered row and column.
                        map[coOr1][coOr2] = "S";

                        // Printing the Map again to let them know the updated Map after the ship has
                        // been placed.
                        for (int j = 0; j < size; j++) {
                            for (int k = 0; k < size; k++) {
                                if (i < 10) {
                                    System.out.print(" " + map[j][k]);
                                } else {
                                    System.out.print(map[j][k] + " ");
                                }
                            }
                            System.out.println();
                        }
                    }

                    // Printing the final map to let 'em know how it will look in the end.
                    for (int i = 0; i < size; i++) {
                        for (int j = 0; j < size; j++) {
                            if(i < 10){
                                System.out.print(" " + map[i][j]);
                            } else {
                                System.out.print(map[i][j] + " ");
                            }
                        }
                        System.out.println();
                    }

                    // asking the user if they want to save the map or not.
                    System.out.print("Do you want to save ?(Y/N) ");
                    String conf = scan.next();

                    // If they say yes with Y or y we add them to the MapList and create a file with
                    // the name and store the map.
                    // If they say No with N or n we do nothing and print a message saying the Map
                    // was not saved.
                    if (conf.equals("y") || conf.equals("Y")) {
                        try (PrintWriter writeMapList = new PrintWriter(new FileWriter("Maps/MapList.txt", true))) {
                            writeMapList.println(mapName);
                            try (PrintWriter writeMapDetails = new PrintWriter(
                                    new FileWriter("Maps/" + mapName + ".txt"))) {
                                for (int j = 0; j < size; j++) {
                                    for (int k = 0; k < size; k++) {
                                        writeMapDetails.print(map[j][k]);
                                    }
                                    writeMapDetails.println();
                                }
                            }
                        }
                    } else if (conf.equals("n") || conf.equals("N")) {
                        System.out.println("Map was not saved!!!");
                    }

                    // If they choose 2 then they want's to play a random Map.
                } else if (choice == 2) {
                    System.out.print("Enter the Grid Size(max10): ");
                    int size = scan.nextInt();
                    size++; // cuz the array count starts at 0, not 1;

                    // This is for the relative size entered by the user.
                    int[][] grid = new int[size][size];
                    String[][] map = new String[size][size];

                    // For detailing purpose on the map.
                    String[] alpha = { "0", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J" };

                    // Ask user how many ships they want to add
                    System.out.print("How many Ships do you want to add ? ");
                    int num = scan.nextInt();
                    scan.nextLine(); // to clear the buffer in the scanner.
                    for (int i = 1; i <= num; i++) {

                        // Randomly generating the locations of the battleships and dettermine them with
                        // 1
                        int longitude = (int) (Math.random() * (size - 1)) + 1; // size is subtracted by 1 because we
                                                                                // increased it by 1 in line 13
                        int latitude = (int) (Math.random() * (size - 1)) + 1; // multiplied with size to have a
                                                                               // variable length related to the grid
                                                                               // size

                        /**
                         * If the location already has a ship it will subtract the count by 1 so we
                         * don't have 2 ships at 1 place.
                         */
                        if (grid[longitude][latitude] == 1) {
                            i--;
                        } else {
                            grid[longitude][latitude] = 1;
                        }
                    }
                    

                    // Initialising the array.
                    for (int i = 0; i < size; i++) {
                        for (int j = 0; j < size; j++) {
                            map[i][j] = ".";
                        }
                    }
                    
                    // To make the grid more detailed
                    for (int j = 0; j < size; j++) {
                        grid[0][j] = j;
                        grid[j][0] = j;
                        map[0][j] = alpha[j];
                        String gridDet = String.valueOf(j);
                        map[j][0] = gridDet;
                    }

                    // To print the Map on the console for better visualizations.
                    for (int i = 0; i < size; i++) {
                        for (int j = 0; j < size; j++) {
                            if(i < 10){
                                System.out.print(" " + map[i][j]);
                            } else {
                                System.out.print(map[i][j] + " ");
                            }
                        }
                        System.out.println();
                    }

                    // Lets give user some insights about how many ships are remaining and how many
                    // shoots they have.
                    int chances = num * 2;
                    int remainingChance = chances;
                    System.out.println("No. of chance: " + chances);
                    System.out.println("Ships on the Map: " + num);

                    /**
                     * Now we shoot the ships in the map and ask the user for the
                     * coordinates, where they want to shoot. The maximun chances
                     * they get are dependent on the number of ships. X2 chances.
                     */
                    for (int i = 0; i < chances; i++) {

                        // We take one single input and determine the location of the hit.
                        System.out.print("Enter the CoOrdinates to Hit(aA,bB..): ");
                        String input = scan.nextLine();

                        // Creating the variables to store the CoOrdinates
                        int firstStrike;
                        String secondStrike;

                        // If its a 2 digit or 3 digit input.
                        if(input.length() < 2){
                            char firstS = input.charAt(0);
                            String first = String.valueOf(firstS);
                            firstStrike = Integer.parseInt(first);
                            char secondS = input.charAt(1);
                            secondStrike = String.valueOf(secondS);
                        } else {
                            char firstS = input.charAt(0);
                            char firstS2 = input.charAt(1);
                            String first = String.valueOf(firstS) + String.valueOf(firstS2);
                            firstStrike = Integer.parseInt(first);
                            char secondS = input.charAt(2);
                            secondStrike = String.valueOf(secondS);
                        }
                        int atkCoOr1 = 0, atkCoOr2 = 0;

                        for (int run = 1; run < size; run++) {
                            if (firstStrike == run) {
                                atkCoOr1 = run;
                                break;
                            }
                        }
                        for (int run = 0; run < size; run++){
                            if (secondStrike.equals(alpha[run])) {
                                atkCoOr2 = run;
                                break;
                            }
                        }

                        // Adding details to the map according to the hit and miss
                        if (grid[atkCoOr1][atkCoOr2] == 1) {
                            map[atkCoOr1][atkCoOr2] = "X";
                            System.out.println("Hit!Hit!Hit!");
                            num--;
                        } else {
                            System.out.println("Miss!Miss!Miss!");
                            map[atkCoOr1][atkCoOr2] = "O";
                        }

                        // Updated map with the hit and miss details
                        for (int k = 0; k < size; k++) {
                            for (int j = 0; j < size; j++) {
                                if(k < 10){
                                System.out.print(" " + map[k][j]);
                            } else {
                                System.out.print(map[k][j] + " ");
                            }
                            }
                            System.out.println();
                        }
                        // Display the stats
                        System.out.println("No. of chance Remaining: " + (remainingChance -= 1));
                        System.out.println("Ships on the Map: " + num);

                        // Havng game end if all the ships are destroyed in the map
                        if (num == 0) {
                            System.out.println("hurray!! You have won the Game.");
                            break;
                        }
                    }

                    // Have a End Message
                    System.out.printf("\n\n\n\n-----Game Over-----\nSee you next time. :D");

                    // If they Choose 3 then they want's to play a custom Map that they have already
                    // created.
                } else if (choice == 3) {

                    // Printing the Message to let 'em know their choice.
                    System.out.println("Choosing a Custom Map from the List:.........\n\n ");

                    // Reading the Map names from the file.
                    try (Scanner mapLists = new Scanner(new File("Maps/MapList.txt"))) {

                        // A counter to know how many maps are there in the file.
                        int num = 1;

                        // Storing them in the ArrayList so that we can easily fetch the Map user
                        // choose.
                        List<String> mapNames = new ArrayList<>();

                        // A loop to print all the map names from the file.
                        while (mapLists.hasNextLine()) {
                            String mapName = mapLists.nextLine();
                            mapNames.add(mapName);
                            System.out.println(num + ". " + mapName);
                            num++;
                        }

                        // Asking the user to select the Map number that they want's to play.
                        System.out.print("Pls enter the number of the Map you would like to play : ");
                        int mapChoice = scan.nextInt();

                        // We subtract 1 cuz the List starts at 0 not 1.
                        mapChoice--;
                        String mapN = mapNames.get(mapChoice);
                        System.out.println(mapNames.get(mapChoice));

                        // Reading the Map file and getting the Map the user selected.
                        try (Scanner map = new Scanner(new File("Maps/" + mapN + ".txt"))) {

                            // Creating another ArrayList to store the whole Map for better reading.
                            List<Character> mapDetails = new ArrayList<>();

                            // As all the maps are not going to be of same size.
                            int height = 0;
                            int width = 0;

                            // A loop till there is Map to be read.
                            while (map.hasNextLine()) {

                                // Scanning 1 line at a time.
                                String line = map.nextLine();

                                // Getting rid of any unwanted spaces that are stored in the line.
                                line = line.trim();

                                // adding the whole line 1 character at a time to the ArrayList.
                                for (int i = 0; i < line.length(); i++) {
                                    char x = line.charAt(i);
                                    mapDetails.add(x);
                                }

                                // setting height and width to determine the Map.
                                width = line.length();
                                height++;
                            }

                            // Creating the Maps that the user is going to see and the one system will use
                            // to determine a hit and Miss.
                            char[][] gettingMap = new char[height][width];
                            int[][] numMap = new int[height][width];
                            char[][] userMap = new char[height][width];

                            // Getting the Map details from the List and storring it in the 2D array.
                            int k = 0;
                            for (int i = 0; i < height; i++) {
                                for (int j = 0; j < width; j++) {
                                    gettingMap[i][j] = mapDetails.get(k);
                                    k++;
                                }
                            }

                            // Setting the number of ships that are on the Map.
                            int numOfShips = 0;

                            for (int i = 0; i < height; i++) {
                                for (int j = 0; j < width; j++) {
                                    if (gettingMap[i][j] == 'S') {
                                        numMap[i][j] = 1;
                                        numOfShips++;
                                    }

                                    // Making sure the other details are not overwritten on the Map.
                                    if (gettingMap[i][j] == '.' || gettingMap[i][j] == 'S') {
                                        userMap[i][j] = '.';
                                    } else {
                                        userMap[i][j] = gettingMap[i][j];
                                    }
                                }
                            }

                            // A user map is ready and Printed on the console for user to start the Game.
                            for (int i = 0; i < height; i++) {
                                for (int j = 0; j < width; j++) {
                                    System.out.print(userMap[i][j] + " ");
                                }
                                System.out.println();
                            }

                            // For detailing purpose on the map.
                            char[] alpha = { '0', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J' };
                            char[] beta = { '0', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j' };

                            int chances = numOfShips * 2;
                            int remainingChance = chances;
                            System.out.println("No. of chance: " + chances);
                            System.out.println("Ships on the Map: " + num);
                            scan.nextLine();

                            for (int i = 0; i < chances; i++) {

                                // We take one single input and determine the location of the hit.
                                System.out.print("Enter the CoOrdinates to Hit(aA,bB..): ");
                                String input = scan.nextLine();
                                char firstStrike = input.charAt(0);
                                char secondStrike = input.charAt(1);
                                int atkCoOr1 = 0, atkCoOr2 = 0;
                                for (int run = 1; run < height; run++) {
                                    if (firstStrike == beta[run]) {
                                        atkCoOr1 = run;
                                    }
                                    if (secondStrike == alpha[run]) {
                                        atkCoOr2 = run;
                                    }
                                }

                                // Adding details to the map according to the hit and miss
                                if (numMap[atkCoOr1][atkCoOr2] == 1) {
                                    userMap[atkCoOr1][atkCoOr2] = 'X';
                                    System.out.println("Hit!Hit!Hit!");
                                    num--;
                                } else {
                                    System.out.println("Miss!Miss!Miss!");
                                    userMap[atkCoOr1][atkCoOr2] = 'O';
                                }

                                // Updated map with the hit and miss details
                                for (int a = 0; a < height; a++) {
                                    for (int b = 0; b < width; b++) {
                                        System.out.print(userMap[a][b] + " ");
                                    }
                                    System.out.println();
                                }

                                // Display the stats
                                System.out.println("No. of chance Remaining: " + (remainingChance -= 1));
                                System.out.println("Ships on the Map: " + num);

                                // Havng game end if all the ships are destroyed in the map
                                if (num == 0) {
                                    System.out.println("hurray!! You have won the Game.");
                                    break;
                                }
                            }

                            // Have a End Message
                            System.out.printf("\n\n\n\n-----Game Over-----\nSee you next time. :D\n\n");
                        }
                    }
                    // to break the loop.
                } else if (choice == 0) {
                    check = false;
                }
            }
        }
    }
}
