package packages;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

//save / load
class SaveData implements Serializable
{
    public int pendingInitVertexIdx; // -1 if none

    public Player[] players;

    public Vertex[][] vertices;
    public Edge[][] horizontalEdges;
    public Edge[][] verticalEdges;
    public Sector[] sectors;

    public int currentPlayerIdx;

    public boolean isInitializationNobat;
    public int initTurnsCompleted;
    public int direction;
    public boolean atEnd;

    public int talentPrice;
    public int cloudPrice;
    public int patentPrice;
    public int dataPrice;

    public HashMap<Player, List<Vertex>> initSelectedVertices;
}