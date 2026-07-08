package packages;

import java.io.Serializable;

class Vertex implements Serializable
{
    public int idx;
    public Player owner;
    public String type;

    public Vertex(int i)
    {
        idx = i;

        type = CONSTS.VERTEX_TYPE_NONE;
    }
}