package packages;

import java.io.Serializable;

class Player implements Serializable
{
    public int idx;

    public int score;
    public int cardLimit;

    public int talentCount;
    public int capitalCount;
    public int cloudCount;
    public int patentCount;
    public int dataCount;

    public String role;

    public Player(int i)
    {
        idx = i;

        score = 0;

        cardLimit = 7;

        talentCount = capitalCount = cloudCount = patentCount = dataCount = 10;

        role = CONSTS.PLAYER_ROLE_NONE;
    }
}