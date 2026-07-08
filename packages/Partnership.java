package packages;

public class Partnership extends CompanyStructure
{
    private Edge edge;
    private Player owner;
    
    public Partnership(Edge edge, Player owner)
    {
        this.edge = edge;
        this.owner = owner;
    }
    
    @Override
    void produce()
    {
        if (owner != null && edge != null)
        {
            int row1 = edge.row1;
            int col1 = edge.col1;
            int row2 = edge.row2;
            int col2 = edge.col2;
            
            Sector sector1 = getAdjacentSector(row1, col1);
            Sector sector2 = getAdjacentSector(row2, col2);
            
            int talentGain = 0;
            int capitalGain = 0;
            int cloudGain = 0;
            int patentGain = 0;
            int dataGain = 0;
            
            if (sector1 != null)
            {
                String rewardType = CONSTS.SECTOR_REWARDS_HM.get(sector1.type);
                switch (rewardType) {
                    case CONSTS.REWARD_TYPE_AI:
                        talentGain += 1;
                        break;
                    case CONSTS.REWARD_TYPE_FINTECH:
                        capitalGain += 1;
                        break;
                    case CONSTS.REWARD_TYPE_CLOUD:
                        cloudGain += 1;
                        break;
                    case CONSTS.REWARD_TYPE_IP:
                        patentGain += 1;
                        break;
                    case CONSTS.REWARD_TYPE_DATA:
                        dataGain += 1;
                        break;
                }
            }
            
            if (sector2 != null)
            {
                String rewardType = CONSTS.SECTOR_REWARDS_HM.get(sector2.type);
                switch (rewardType) {
                    case CONSTS.REWARD_TYPE_AI:
                        talentGain += 1;
                        break;
                    case CONSTS.REWARD_TYPE_FINTECH:
                        capitalGain += 1;
                        break;
                    case CONSTS.REWARD_TYPE_CLOUD:
                        cloudGain += 1;
                        break;
                    case CONSTS.REWARD_TYPE_IP:
                        patentGain += 1;
                        break;
                    case CONSTS.REWARD_TYPE_DATA:
                        dataGain += 1;
                        break;
                }
            }
            
            owner.talentCount += talentGain;
            owner.capitalCount += capitalGain;
            owner.cloudCount += cloudGain;
            owner.patentCount += patentGain;
            owner.dataCount += dataGain;
        }
    }
    
    private Sector getAdjacentSector(int row, int col)
    {
        if (row > 0 && col > 0)
        {
            int sectorIdx = (row - 1) * CONSTS.MAX_WIDTH + (col - 1);
            if (sectorIdx < Main.SECTORS.length)
            {
                int[] vertexIndices = HELPERS.getVertexIdxFromSectorIdx(sectorIdx);
                int vertexIdx = row * (CONSTS.MAX_WIDTH + 1) + col;
                for (int vIdx : vertexIndices)
                    if (vIdx == vertexIdx)
                        return Main.SECTORS[sectorIdx];
            }
        }
        
        if (row > 0 && col < CONSTS.MAX_WIDTH)
        {
            int sectorIdx = (row - 1) * CONSTS.MAX_WIDTH + col;
            if (sectorIdx < Main.SECTORS.length) {
                int[] vertexIndices = HELPERS.getVertexIdxFromSectorIdx(sectorIdx);
                int vertexIdx = row * (CONSTS.MAX_WIDTH + 1) + col;
                for (int vIdx : vertexIndices)
                    if (vIdx == vertexIdx)
                        return Main.SECTORS[sectorIdx];
            }
        }
        
        if (row < CONSTS.MAX_HEIGHT && col > 0)
        {
            int sectorIdx = row * CONSTS.MAX_WIDTH + (col - 1);
            if (sectorIdx < Main.SECTORS.length)
            {
                int[] vertexIndices = HELPERS.getVertexIdxFromSectorIdx(sectorIdx);
                int vertexIdx = row * (CONSTS.MAX_WIDTH + 1) + col;
                for (int vIdx : vertexIndices)
                    if (vIdx == vertexIdx)
                        return Main.SECTORS[sectorIdx];
            }
        }
        
        if (row < CONSTS.MAX_HEIGHT && col < CONSTS.MAX_WIDTH)
        {
            int sectorIdx = row * CONSTS.MAX_WIDTH + col;
            if (sectorIdx < Main.SECTORS.length)
            {
                int[] vertexIndices = HELPERS.getVertexIdxFromSectorIdx(sectorIdx);
                int vertexIdx = row * (CONSTS.MAX_WIDTH + 1) + col;
                for (int vIdx : vertexIndices)
                    if (vIdx == vertexIdx)
                        return Main.SECTORS[sectorIdx];
            }
        }
        
        return null; // None
    }
    
    @Override
    int getVictoryPoints()
    { return 1; }
    
    public Edge getEdge()
    { return edge; }
    
    public Player getOwner()
    {return owner; }
}