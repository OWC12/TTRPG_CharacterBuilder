public class Equipment
{
    private String name;
    private Roll damage;
    private String type;
    
    public Equipment(String n, Roll d, String t)
    {
        name = n;
        damage = d;
        type = t;
    }

    public Equipment(String n, Roll d)
    {
        name = n;
        damage = d;
        type = "Bludgeoning";
    }

    public Equipment(String n)
    {
        name = n;
        damage = null;
        type = null;
    }

    public String getName()
    {
        return name;
    }

    public Roll getDamage()
    {
        return damage;
    }

    public String getType()
    {
        return type;
    }
}