package packages;

public class MVP extends CompanyStructure
{
    private Player owner;
    
    public MVP(Player owner)
    {
        this.owner = owner;
    }
    @Override
    void produce()
    {
        if (owner != null) {
            owner.talentCount += 1;
            owner.capitalCount += 1;
            owner.cloudCount += 1;
            owner.patentCount += 1;
            owner.dataCount += 1;
        }
    }
    @Override
    int getVictoryPoints()
    { return 1; }
}