import java.util.Scanner;

interface PlayerIdentity {
    void setName(String name);
}
interface pickMode {
    void selectMode(int mode);
}
interface Game {
    void startGame(String begin);
}

public class NewGame implements PlayerIdentity, pickMode, Game {
    String setName;
    int gameMode;
    int hp = 3;
    int ammo = 0;
    boolean hasRifle = false;
    Scanner sc = new Scanner(System.in);

    public void setName(String name) {
    setName = name;
    }
    public void selectMode(int mode) {
        gameMode = mode;
    }
    public void startGame(String begin) {
        if (begin.equalsIgnoreCase("P")) {
            if (gameMode == 1) {
            System.out.println("Initiating the story. . . We know you, " + setName + ".");
            System.out.println("You get up from your bed and look around. The house is unfamiliar, cold and dirty.");
            storyMode();
            } else if (gameMode == 2) {
                System.out.println("Starting Survival Mode. . . You asked for it, " + setName + ".");
            System.out.println("You wake up in a dark room. You have no memory of how you got there. You see a rifle, 3 bullet shells, a few food rations and a door in front of you. What do you do?");
            survivalMode();
      } else {
        System.out.println("This is not a valid game mode. Try again.");
      }
      } else {
        System.out.println("You have not pressed P to start the game. Try again.");
      }
    }

 public void storyMode() {
        System.out.println("\n1 - Look out the window");
        System.out.println("2 - Open the door");
        String choice = sc.next();

        if (choice.equals("1")) {
            System.out.println("\nA tall figure stands in the yard, staring right at you.");
            System.out.println("It raises a hand and slowly waves.");
            System.out.println("1 - Wave back");
            System.out.println("2 - Close the curtains and leave the room");
            choice = sc.next();
            if (choice.equals("1")) {
                System.out.println("The figure smiles. In a blink, it is standing behind you.");
                System.out.println("You died!");
                return;
            }
        }

        System.out.println("\nThe hallway is silent. Someone whispers your name, " + setName + ", from the basement.");
        System.out.println("1 - Go down to the basement");
        System.out.println("2 - Run to the front door");
        choice = sc.next();

        if (choice.equals("2")) {
            System.out.println("The front door is locked. The whispering is right behind you now.");
            System.out.println("You died!");
        } else {
            System.out.println("\nIn the basement you find a rusty key and a photo of you sleeping in that bed.");
            System.out.println("You take the key, run upstairs, and unlock the front door.");
            System.out.println("You escaped! But the whispering follows you outside, " + setName + ".");
        }
    }

    public void survivalMode() {
        boolean leftRoom = false;

        while (!leftRoom && hp > 0) {
            System.out.println("\nHP: " + hp + " | Ammo: " + ammo);
            System.out.println("1 - Pick up the rifle and shells");
            System.out.println("2 - Eat a food ration (+1 HP)");
            System.out.println("3 - Open the door");
            String choice = sc.next();

            if (choice.equals("1")) {
                if (hasRifle) {
                    System.out.println("You already took them.");
                } else {
                    hasRifle = true;
                    ammo = 3;
                    System.out.println("You take the rifle and load 3 shells.");
                }
            } else if (choice.equals("2")) {
                if (hp < 3) {
                    hp = hp + 1;
                    System.out.println("You eat a ration. HP: " + hp);
                } else {
                    System.out.println("You are not hungry right now.");
                }
            } else if (choice.equals("3")) {
                leftRoom = true;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        System.out.println("\nYou open the door. A creature crawls toward you in the dark hallway!");
        boolean creatureAlive = true;

        while (creatureAlive && hp > 0) {
            System.out.println("\nHP: " + hp + " | Ammo: " + ammo);
            System.out.println("1 - Shoot");
            System.out.println("2 - Run for the exit");
            String choice = sc.next();

            if (choice.equals("1")) {
                if (!hasRifle || ammo == 0) {
                    System.out.println("Click. You have nothing to shoot with!");
                    hp = 0;
                } else {
                    ammo = ammo - 1;
                   System.out.println("BANG! The creature collapses.");
                    creatureAlive = false;
                }
            } else if (choice.equals("2")) {
                hp = hp - 1;
                System.out.println("It claws your back as you run. HP: " + hp);
                if (hp > 0) {
                    creatureAlive = false;
                }
            } else {
                System.out.println("Invalid choice.");
            }
        }

        if (hp > 0) {
            System.out.println("\nYou stumble out of the house into the daylight. You survived!");
        } else {
            System.out.println("\nYou died!");
        }
    }

    
    public static void main(String[] args) {
        NewGame newGame = new NewGame();
        Scanner sc = newGame.sc;

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        newGame.setName(name);

        System.out.println("Press 1 or 2 to select your game mode.");
        System.out.println("1 - Story Mode");
        System.out.println("2 - Survival Mode");
        int mode = sc.nextInt();
        while (mode != 1 && mode != 2) {
            System.out.print("Invalid. Press 1 or 2: ");
            mode = sc.nextInt();
        }
        newGame.selectMode(mode);

        System.out.println("Press P to start playing, " + name + ".");
        String start = sc.next();
        while (!start.equalsIgnoreCase("P")) {
            System.out.print("Press P to start: ");
            start = sc.next();
        }
        newGame.startGame(start);

        sc.close();
    }
}
