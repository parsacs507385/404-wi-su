package packages;

import java.io.Serializable;

class Edge implements Serializable
{
    public int row1;
    public int col1;
    public int row2;
    public int col2;
    public Player owner;

    public Edge(int r1, int c1, int r2, int c2)
    {
        row1 = r1;
        col1 = c1;
        row2 = r2;
        col2 = c2;

        owner = null;
    }
}