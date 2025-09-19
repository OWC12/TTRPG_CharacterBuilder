import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args)
    {
        Roll d4 = new Roll(4); Roll d6 = new Roll(6); Roll d8 = new Roll(8);
        Roll d10 = new Roll(10); Roll d12 = new Roll(12); Roll d20 = new Roll(20); Roll d100 = new Roll(100);
        String name = "";
        String species = "";
        String background ="";
        String _class ="";
        int level = 1;
        int XP = 0;
        ArrayList<Equipment> Inventory = new ArrayList<Equipment>();
        int[] aScores = new int[6]; String[] aMods = new String[6]; String[] abilities = {"Strength", "Dexterity", "Constitution", "Intelligence", "Wisdom", "Charisma"};
        String[] _classes = {"Barbarian", "Bard", "Cleric", "Druid", "Fighter", "Monk", "Paladin", "Ranger", "Rogue", "Sorcerer", "Wizard", "Warlock"};
        String[] backgrounds = {"Acolyte", "Artisan", "Charlatan", "Criminal", "Entertainer", "Farmer", "Guard", "Guide", "Hermit", "Merchant", "Noble", "Sage", "Sailor", "Scribe", "Soldier", "Wayfarer"};
        String[] speciess = {"Aasimar", "Dragonborn", "Dwarf", "Elf", "Gnome", "Goliath", "Halfling", "Human", "Orc", "Tiefling"};
        Scanner input = new Scanner(System.in);
        System.out.print("\033[H\033[2J");

        //Get Player Info
        System.out.println(">Press Enter to Start");
        input.nextLine();
        System.out.print("\033[H\033[2J");
        //Name
        System.out.println(">Enter Your Character's Name");
        name = input.nextLine();
        System.out.print("\033[H\033[2J");
        //Class
        System.out.println(">Enter the Corresponding Number of Your Desired Class");
        _class = stringMenu(_classes, input);
        //Background
        System.out.println("> Enter the Coresponding Number of Your Desired Background");
        background = stringMenu(backgrounds, input);
        //Species
        System.out.println(">Enter the Corresponding Number of Your Desired Species");
        species = stringMenu(speciess, input);

        //Roll Ability Scores
        System.out.println(">Press Enter to Roll for Your 6 Ability Scores (4d6 - Lowest): ");
        input.nextLine();
        int[] temp = rollStats();
        System.out.println(">Press Enter to Continue");
        input.nextLine();
        //Place Ability Scores
        for(int i = 0; i < 5; i++)
        {
            System.out.println(">Enter the Corresponding Number for Your " + abilities[i] + " Score: ");
            for(int j = 0; j < temp.length; j++)
            {
                System.out.println(j+1 + ". " + temp[j]);
            }
            int c = input.nextInt() -1;
            aScores[i] = temp[c];
            int[] temp2 = temp;
            temp = new int[temp2.length-1];
            boolean check = false;
            for(int k = 0; k < temp.length; k++)
            {
                if(k == c)
                check = true;
                if(check)
                {
                    temp[k] = temp2[k+1];
                }
                else temp[k] = temp2[k];
            }
        }
        aScores[5] = temp[0];

        //Increase Scores and add equipment based on input


        //Calculate Ability Modifiers (aScore /2 - 5)
        for(int i = 0; i < 6; i++)
        {
            String aMod = Integer.toString(aScores[i] / 2 - 5);
            
            if(aScores[i] / 2 - 5 < 0)
            aMods[i] = Integer.toString(aScores[i] / 2 - 5);
            else
            aMods[i] = "+" + aMod;
        }
        System.out.print("\033[H\033[2J");
        
        //Print Character Sheet
        System.out.println("Name:\t" + name);
        System.out.println("Class:\t" + _class);
        System.out.println("Background:\t" + background);
        System.out.println("Species:\t" + species);
        System.out.println();
        for(int i = 0; i < 6; i++)
        {
            System.out.print(abilities[i].substring(0,3));
            if(i != 5)
            System.out.print("\t");
        }
        System.out.println();
        for(int i = 0; i < 6; i++)
        {
            System.out.print(aScores[i]);
            if(i!=5)
            System.out.print("\t");
        }
        System.out.println();
        for(int i = 0; i < 6; i++)
        {
            System.out.print(aMods[i]);
            if(i!=5)
            System.out.print("\t");
        }
    }

    public static String stringMenu(String[] a, Scanner s)
    {
        String r;
        for(int i = 0; i < a.length; i++)
        {
            System.out.println(i+1 + ". " + a[i]);
        }
        int p = s.nextInt() - 1;
        r = a[p];
        System.out.print("\033[H\033[2J");
        return r;
    }

    public static int[] rollStats()
    {
        int[] output = new int[6];
        for(int i = 0; i < 6; i++)
        {
            int sum = 0;
            int[] temp = new int[4];
            for(int j = 0; j < 4; j++)
            {
                int p = (int)(6*Math.random() + 1);
                sum +=p;
                temp[j] = p;
            }
            int min = 7;
            for(int j = 0; j < 4; j++)
            {
                if(temp[j] < min)
                {
                    min = temp[j];
                }
            }
            sum -= min;
            output[i] = sum;
            System.out.println("You rolled a " + sum + "! (" + temp[0] + ", " + temp[1] + ", " + temp[2] + ", " + temp[3] + ")");
        }
        return output;
    }
}
