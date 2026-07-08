package packages;

public class Unicorn extends CompanyStructure
{
    private Player owner;
    
    public Unicorn(Player owner)
    {
        this.owner = owner;
    }
    @Override
    void produce()
    {
        if (owner != null) {
            owner.talentCount += 2;
            owner.capitalCount += 2;
            owner.cloudCount += 2;
            owner.patentCount += 2;
            owner.dataCount += 2;
        }
    }
    @Override
    int getVictoryPoints()
    { return 2; }
}