public class Roll 
{
    private int numRolls;
    private int sides;

    public Roll(int n, int s)
    {
        numRolls = n;
        sides = s;
    }

    public Roll(int s)
    {
        numRolls = 1;
        sides = s;
    }

    public Roll()
    {
        numRolls = 1;
        sides = 6;
    }

    public int roll()
    {
        String s = "";
        if(sides != 1)
            {
                s = "(";
            }
        int sum = 0;
        for(int i = 0; i < numRolls; i++)
        {
            
            int r = (int)(sides * Math.random() + 1);
            if(sides != 1)
            {
                s += r;
                if(i != numRolls -1)
                s += ",";
            }

            sum += r;
        }
        if(sides != 1)
        {
            s += ")";
        }
        System.out.println("You rolled a " + sum + "! " + s);
        return sum;
    }
}
