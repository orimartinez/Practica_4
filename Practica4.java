
import java.util.Scanner;

public class Practica4 {

    // Variables globals
    static Scanner sc = new Scanner(System.in);
    boolean open;
    static int curtainOption;
    static int room;

    // estat de les curtain de les estances casa
    static boolean cHab1, cHab2, cHab3, cLivingroom, cBathroom, cKitchen;

    static void WichroomMenu() // Menú per escollir habitacions (totes o una en concret)
    {
        System.out.println("Wich room?.");
        sc.nextLine();
        System.out.println("7. Control all Rooms: ");
        System.out.println("8. Select room: ");
        room = sc.nextInt();

    }

    static void allCurtainsMenu()// Menú per obrir o tancar totes les cortines de la casa
    {
        System.out.println("You selected all Room's curtains.");
        System.out.println("Select open (true) or close (false).");
        boolean open = sc.nextBoolean();

        if (open) {
            System.out.println("All curtains opened.");

        } else {
            System.out.println("All curtains closed.");
        }

        cHab1 = open;
        cHab2 = open;
        cHab3 = open;
        cBathroom = open;
        cLivingroom = open;
        cKitchen = open;
    }

    static void selectRoomMenu() // Menú per seleccionar l'habitació que vols controlar

    {
        System.out.println("===Select room=== ");
        System.out.println("8. Living room");
        System.out.println("9. Bathroom");
        System.out.println("10. Kitchen");
        System.out.println("11. H1");
        System.out.println("12. H2");
        System.out.println("13. H3");
        room = sc.nextInt();
    }

    static void livingRoom() // Menú per interactuar amb el living room
    {
        System.out.println("Living room selected.");
        System.out.println("Select open (true) or close (false).");
        boolean livingoption = sc.nextBoolean();
        if (livingoption) {
            System.out.println("Living room opened.");
        } else {
            System.out.println("Living room closed.");
        }
        cLivingroom = livingoption;
    }

    static void bathRoom() // Menú per interactuar amb el bathroom
    {
        System.out.println("Bathroom selected.");
        System.out.println("Select open (true) or close (false).");
        boolean bathroomoption = sc.nextBoolean();
        if (bathroomoption) {
            System.out.println("Bathroom opened.");
        } else {
            System.out.println("Bathroom closed.");
        }
        cBathroom = bathroomoption;
    }

    static void kitchen() // Menú per interactuar amb kitchen
    {
        System.out.println("Kitchen selected.");
        System.out.println("Select open (true) or close (false).");
        boolean kitchenoption = sc.nextBoolean();
        if (kitchenoption) {
            System.out.println("Kitchen opened.");
        } else {
            System.out.println("Kitchen closed.");
        }
        cKitchen = kitchenoption;
    }

    static void H1Room()// Menú per interactuar amb H1
    {
        System.out.println("H1 selected.");
        System.out.println("Select open (true) or close (false).");
        boolean h1option = sc.nextBoolean();
        if (h1option) {
            System.out.println("H1 opened.");
        } else {
            System.out.println("H1 closed.");
        }
        cHab1 = h1option;
    }

    static void H2Room()// Menú per interactuar amb H2
    {
        System.out.println("H2 selected.");
        System.out.println("Select open (true) or close (false).");
        boolean h2option = sc.nextBoolean();
        if (h2option) {
            System.out.println("H2 opened.");
        } else {
            System.out.println("H2 closed.");
        }
        cHab2 = h2option;
    }

    static void H3Room()// Menú per interactuar amb H3
    {
        System.out.println("H3 selected.");
        System.out.println("Select open (true) or close (false).");
        boolean h3option = sc.nextBoolean();
        if (h3option) {
            System.out.println("H3 opened.");
        } else {
            System.out.println("H3 closed.");
        }
        cHab3 = h3option;
    }

    static void allBlindsMenu()// Menú per interactuar amb tots els Blinds
    {
        System.out.println("You selected all Room's blinds.");
        System.out.println("Select open (true) or close (false).");
        boolean open = sc.nextBoolean();

        if (open) {
            System.out.println("All blinds opened.");

        } else {
            System.out.println("All blinds closed.");
        }

        cHab1 = open;
        cHab2 = open;
        cHab3 = open;
        cBathroom = open;
        cLivingroom = open;
        cKitchen = open;
    }

    static void allSpeakersMenu()// Menú per interactuar amb els speakers
    {
        System.out.println("You selected all Room's speakers.");
        System.out.println("Select open (true) or close (false).");
        boolean open = sc.nextBoolean();

        if (open) {
            System.out.println("All Speakers opened.");

        } else {
            System.out.println("All Speakers closed.");
        }

        cHab1 = open;
        cHab2 = open;
        cHab3 = open;
        cBathroom = open;
        cLivingroom = open;
        cKitchen = open;
    }

    static void allAirconditionerMenu()// Menú per interactuar amb els Air conditioners
    {
        System.out.println("You selected all Room's Air conditioners.");
        System.out.println("Select open (true) or close (false).");
        boolean open = sc.nextBoolean();

        if (open) {
            System.out.println("All air conditioners opened.");

        } else {
            System.out.println("All air conditioners closed.");
        }

        cHab1 = open;
        cHab2 = open;
        cHab3 = open;
        cBathroom = open;
        cLivingroom = open;
        cKitchen = open;
    }

    static void allLightsMenu() {
        System.out.println("You selected all Room's lights.");
        System.out.println("Select open (true) or close (false).");
        boolean open = sc.nextBoolean();

        if (open) {
            System.out.println("All lights opened.");

        } else {
            System.out.println("All lights closed.");
        }

        cHab1 = open;
        cHab2 = open;
        cHab3 = open;
        cBathroom = open;
        cLivingroom = open;
        cKitchen = open;
    }

    public static void main(String[] args) {

        while (true){
        // Menú principal d'habitacions
        System.out.println("====Select an option:====");
        System.out.println("1. Curtains");
        System.out.println("2. Blinds");
        System.out.println("3. Speakers");
        System.out.println("4. Air conditioner");
        System.out.println("5. Lights");
        System.out.println("6. Exit");
        int option;
        option = sc.nextInt();

        switch (option) {
            case 1:
                WichroomMenu();
                switch (room) {
                    case 7:
                        allCurtainsMenu();
                        break;
                    case 8:
                        selectRoomMenu();
                        switch (room) {
                            case 8:
                                livingRoom();
                                break;

                            case 9:
                                bathRoom();
                                break;
                            case 10:
                                kitchen();
                                break;
                            case 11:
                                H1Room();
                                break;
                            case 12:
                                H2Room();
                                break;
                            case 13:
                                H3Room();
                                break;
                        }
                        break;
                }
                break;

            case 2:
                System.out.println("Blinds selected");
                WichroomMenu();
                switch (room) {
                    case 7:
                        allBlindsMenu();
                        break;
                    case 8:
                        selectRoomMenu();
                        switch (room) {
                            case 8:
                                livingRoom();
                                break;
                            case 9:
                                bathRoom();
                                break;
                            case 10:
                                kitchen();
                                break;
                            case 11:
                                H1Room();
                                break;
                            case 12:
                                H2Room();
                                break;
                            case 13:
                                H3Room();
                                break;
                        }
                        break;
                }
                break;
            case 3:
                System.out.println("Speakers selected.");
                WichroomMenu();
                switch (room) {
                    case 7:
                        allSpeakersMenu();
                        break;
                    case 8:
                        selectRoomMenu();
                        switch (room) {
                            case 8:
                                livingRoom();
                                break;
                            case 9:
                                bathRoom();
                                break;
                            case 10:
                                kitchen();
                                break;
                            case 11:
                                H1Room();
                                break;
                            case 12:
                                H2Room();
                                break;
                            case 13:
                                H3Room();
                                break;
                        }
                        break;
                }
                break;
            case 4:
                System.out.println("Air conditioner selected.");
                WichroomMenu();
                switch (room) {
                    case 7:
                        allAirconditionerMenu();
                        break;
                    case 8:
                        selectRoomMenu();
                        switch (room) {
                            case 8:
                                livingRoom();
                                break;
                            case 9:
                                bathRoom();
                                break;
                            case 10:
                                kitchen();
                                break;
                            case 11:
                                H1Room();
                                break;
                            case 12:
                                H2Room();
                                break;
                            case 13:
                                H3Room();
                                break;
                        }
                        break;
                }
                break;
            case 5:
                System.out.println("Lights selected");
                WichroomMenu();
                switch (room) {
                    case 7:
                        allLightsMenu();
                        break;
                    case 8:
                        selectRoomMenu();
                        switch (room) {
                            case 8:
                                livingRoom();
                                break;
                            case 9:
                                bathRoom();
                                break;
                            case 10:
                                kitchen();
                                break;
                            case 11:
                                H1Room();
                                break;
                            case 12:
                                H2Room();
                                break;
                            case 13:
                                H3Room();
                                break;
                        }
                        break;
                }
                break;

            case 6:
                System.out.println("Leaving program.");
                sc.close();
                break;

        }
    }
}
}
