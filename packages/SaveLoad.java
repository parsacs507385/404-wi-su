package packages;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.List;

class SaveLoad
{
    public static void saveGame(String fileName)
    {
        try
        {
            SaveData data = new SaveData();

            data.pendingInitVertexIdx = (Main.pendingInitVertex == null) ? -1 : Main.pendingInitVertex.idx;

            data.players = Main.PLAYERS;

            data.vertices = Main.VERTICES;
            data.horizontalEdges = Main.horizontalEdges;
            data.verticalEdges = Main.verticalEdges;
            data.sectors = Main.SECTORS;

            data.currentPlayerIdx = Main.currentPlayerIdx;

            data.isInitializationNobat = Main.isInitializationNobat;
            data.initTurnsCompleted = Main.initTurnsCompleted;
            data.direction = Main.direction;
            data.atEnd = Main.atEnd;

            data.talentPrice = Main.talentPrice;
            data.cloudPrice = Main.cloudPrice;
            data.patentPrice = Main.patentPrice;
            data.dataPrice = Main.dataPrice;

            data.initSelectedVertices = (HashMap<Player, List<Vertex>>) Main.initSelectedVertices;

            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(fileName));

            out.writeObject(data);

            out.close();

            System.out.println("Game Saved.");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public static void loadGame(String fileName)
    {
        try
        {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName));

            SaveData data = (SaveData) in.readObject();

            in.close();

            Main.PLAYERS = data.players;

            Main.VERTICES = data.vertices;
            Main.horizontalEdges = data.horizontalEdges;
            Main.verticalEdges = data.verticalEdges;
            Main.SECTORS = data.sectors;

            Main.currentPlayerIdx = data.currentPlayerIdx;

            Main.isInitializationNobat = data.isInitializationNobat;
            Main.initTurnsCompleted = data.initTurnsCompleted;
            Main.direction = data.direction;
            Main.atEnd = data.atEnd;

            Main.talentPrice = data.talentPrice;
            Main.cloudPrice = data.cloudPrice;
            Main.patentPrice = data.patentPrice;
            Main.dataPrice = data.dataPrice;

            Main.initSelectedVertices = data.initSelectedVertices;

            
            Main.pendingInitVertex = null;
            if (data.pendingInitVertexIdx != -1)
            {
                for (Vertex row[] : Main.VERTICES)
                {
                    for (Vertex v : row)
                    {
                        if (v.idx == data.pendingInitVertexIdx)
                        {
                            Main.pendingInitVertex = v;
                            break;
                        }
                    }
                }
            }

            System.out.println("Game Loaded.");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}