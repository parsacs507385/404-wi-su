package packages;

import java.io.Serializable;

class Sector implements Serializable
{
    public int idx;
    public String type;
    public int dieNum;

    public boolean hasTaxAgent;

    public Sector(int i)
    {
        idx = i;

        String types[] = {CONSTS.SECTOR_TYPE_AI, CONSTS.SECTOR_TYPE_FINTECH, CONSTS.SECTOR_TYPE_CLOUD, CONSTS.SECTOR_TYPE_IP, CONSTS.SECTOR_TYPE_DATA, CONSTS.SECTOR_TYPE_REGU};
        type = types[(int)(Math.random() * types.length)];

        dieNum = (int)(11 * Math.random() + 2);

        hasTaxAgent = false;
    }
}