package packages;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import packages.CONSTS;
import packages.Player;
import packages.Main;

class HELPERS
{
    public static double getVertexDistance(int v1Idx, int v2Idx)
    {
        int cols = CONSTS.MAX_WIDTH + 1;
        int row1 = v1Idx /cols;
        int col1 = v1Idx % cols;
        int row2 = v2Idx / cols;
        int col2 = v2Idx % cols;

        double dx = row1-row2;
        double dy = col1-col2;
        return Math.sqrt(dx*dx + dy*dy);
    }

    public static boolean isAdjacent(int v1Idx, int v2Idx) { return getVertexDistance(v1Idx, v2Idx) <= 1; }
    public static int getCardCount(Player p)
    {
        int sum = 0;
        sum += p.talentCount;
        sum += p.capitalCount;
        sum += p.cloudCount;
        sum += p.patentCount;
        sum += p.dataCount;
        return sum;
    }
    public static int[] getVertexIdxFromSectorIdx(int sectorIdx)
    {
        int sectorsPerRow = CONSTS.MAX_WIDTH;
        int verticesPerRow = CONSTS.MAX_WIDTH + 1;

        int sectorRow = sectorIdx/sectorsPerRow;
        int sectorCol = sectorIdx % sectorsPerRow;

        int topLeftVertex = sectorRow * verticesPerRow + sectorCol;

        int fin[] = new int[4];
        fin[0] = topLeftVertex;
        fin[1] = topLeftVertex + 1;
        fin[2] = topLeftVertex + verticesPerRow;
        fin[3] = topLeftVertex + verticesPerRow + 1;
        return fin;
    }

    public static void drawSectors(Pane root, Sector SECTORS[])
    {
        for (int i = 0; i<SECTORS.length; i++)
        {
            Sector sector = SECTORS[i];
            int row = i/CONSTS.MAX_HEIGHT;
            int col = i%CONSTS.MAX_WIDTH;

            double x = CONSTS.OFFSET_X + col * CONSTS.CELL_SIZE + (CONSTS.CELL_SIZE - CONSTS.SECTOR_SIZE) / 2;
            double y = CONSTS.OFFSET_Y + row * CONSTS.CELL_SIZE + (CONSTS.CELL_SIZE - CONSTS.SECTOR_SIZE) / 2;

            StackPane sectorPane = new StackPane();
            sectorPane.setLayoutX(x);
            sectorPane.setLayoutY(y);
            sectorPane.setPrefSize(CONSTS.SECTOR_SIZE, CONSTS.SECTOR_SIZE);

            final Sector currentSector = sector;
            sectorPane.setOnMouseClicked(event -> {
                if (Main.isSelectingSector)
                    Main.selectSector(currentSector);
            });
            sectorPane.setCursor(javafx.scene.Cursor.HAND);

            Rectangle rect = new Rectangle(CONSTS.SECTOR_SIZE, CONSTS.SECTOR_SIZE);
            rect.setFill(Color.web(CONSTS.SECTOR_COLORS_HM.get(sector.type)));
            rect.setStroke(Color.BLACK);
            rect.setStrokeWidth(2);

            if (sector.hasTaxAgent)
                sectorPane.setOpacity(0.4);

            if (sector.hasTaxAgent)
            {
                Color originalColor = Color.web(CONSTS.SECTOR_COLORS_HM.get(sector.type));
                rect.setFill(originalColor.desaturate().deriveColor(0, 0, 0.5, 0.5));
            }
            else
            {
                rect.setFill(Color.web(CONSTS.SECTOR_COLORS_HM.get(sector.type)));
                rect.setStroke(Color.BLACK);
                rect.setStrokeWidth(2);
            }

            VBox vbox = new javafx.scene.layout.VBox(5);
            vbox.setAlignment(javafx.geometry.Pos.CENTER);

            if (sector.hasTaxAgent)
            {
                Text warningText = new Text("X");
                warningText.setFont(Font.font(20));
                warningText.setFill(Color.LIGHTGRAY);
                vbox.getChildren().add(warningText);
            }

            Text typeText = new Text(sector.type);
            typeText.setFill(Color.WHITE);
            typeText.setFont(CONSTS.CUSTOM_FONT);
            typeText.setStyle("-fx-font-weight: bold;");

            Text dieText = new Text(String.valueOf(sector.dieNum));
            dieText.setFill(Color.WHITE);
            dieText.setFont(CONSTS.CUSTOM_FONT);
            dieText.setStyle("-fx-font-weight: bold;");

            if (sector.hasTaxAgent)
            {
                typeText.setFill(Color.LIGHTGRAY);
                dieText.setFill(Color.LIGHTGRAY);
            }

            vbox.getChildren().addAll(typeText, dieText);
            sectorPane.getChildren().addAll(rect, vbox);
            root.getChildren().add(sectorPane);
        }
    }

    public static void drawVertices(Pane root, Vertex VERTICES[][])
    {
        for (int i = 0; i<CONSTS.MAX_HEIGHT+1; i++)
        {
            for (int j = 0; j<CONSTS.MAX_WIDTH+1; j++)
            {
                Vertex vertex = VERTICES[i][j];
                double x = CONSTS.OFFSET_X + j * CONSTS.CELL_SIZE;
                double y = CONSTS.OFFSET_Y + i * CONSTS.CELL_SIZE;

                StackPane stackPane = new StackPane();
                stackPane.setLayoutX(x - CONSTS.VERTEX_RADIUS);
                stackPane.setLayoutY(y - CONSTS.VERTEX_RADIUS);
                stackPane.setPrefSize(CONSTS.VERTEX_RADIUS * 2, CONSTS.VERTEX_RADIUS * 2);

                stackPane.setOnMouseEntered(event -> {
                    if (Main.canInteractWithVertices && Main.isVertexInteractable(vertex))
                    {
                        Timeline timeline = HELPERS.createCustomScaleAnimation(stackPane, 1.4, 800);
                        timeline.play();
                    }
                });
                stackPane.setOnMouseExited(event -> {
                    Timeline timeline = HELPERS.createCustomScaleAnimation(stackPane, 1.0, 800);
                    timeline.play();
                });
                stackPane.setOnMouseClicked(event -> {
                    if (Main.canInteractWithVertices && !Main.isPayingTax && Main.isVertexInteractable(vertex))
                    {
                        Player currentPlayer = Main.getCurrentPlayer();

                        if (Main.isInitializationNobat)
                        {
                            List<Vertex> selected = Main.initSelectedVertices.get(currentPlayer);
                            if (vertex.owner == null && (selected == null || selected.size() < 2))
                            {
                                Main.pendingInitVertex = vertex;
                                Main.diceStatusText.setText("⚄: INITIALIZATION - PLAYER " + (currentPlayer.idx+1) + " NOW SELECT AN EDGE");
                            }
                        }
                        else if (vertex.owner == currentPlayer || vertex.owner == null)
                        {
                            if (vertex.type != CONSTS.VERTEX_TYPE_UNICORN)
                                showPurchaseMenu(root, vertex, currentPlayer);
                            else
                                showVertexInfo(root, vertex, currentPlayer);
                        }
                    }
                });
                stackPane.setCursor(javafx.scene.Cursor.HAND);

                Circle circle = new Circle(CONSTS.VERTEX_RADIUS, CONSTS.VERTEX_RADIUS, CONSTS.VERTEX_RADIUS);
                circle.setFill(getVertexColor(vertex));
                if (vertex.type.equals(CONSTS.VERTEX_TYPE_UNICORN))
                {
                    DropShadow ds = new DropShadow();
                    ds.setRadius(CONSTS.VERTEX_RADIUS);
                    ds.setSpread(0.4);
                    ds.setOffsetX(0);
                    ds.setOffsetY(0);
                    ds.setColor(Color.web(CONSTS.COLOR_GOLD));
                    circle.setEffect(ds);
                }

                Text idxText = new Text(String.valueOf(vertex.idx));
                idxText.setFont(CONSTS.CUSTOM_FONT);
                idxText.setStyle("-fx-font-weight: bold;");
                idxText.setFill(Color.BLACK);

                stackPane.getChildren().addAll(circle, idxText);
                root.getChildren().add(stackPane);
            }
        }
    }
    public static void drawEdges(Pane root, Edge horizontalEdges[][], Edge verticalEdges[][])
    {
        for (int i = 0; i<horizontalEdges.length; i++)
        {
            for (int j = 0; j<horizontalEdges[i].length; j++)
            {
                Edge edge = horizontalEdges[i][j];
                double x1 = CONSTS.OFFSET_X + j * CONSTS.CELL_SIZE;
                double y = CONSTS.OFFSET_Y + i * CONSTS.CELL_SIZE;
                double x2 = x1 + CONSTS.CELL_SIZE;

                Line line = new Line(x1, y, x2, y);
                line.setStroke(getEdgeColor(edge));
                line.setStrokeWidth(4);
                line.setUserData(edge);

                line.setOnMouseEntered(event -> {
                    if (Main.canInteractWithVertices && (edge.owner == null || edge.owner == Main.getCurrentPlayer()))
                        line.setStroke(Color.LIGHTGRAY);
                });

                line.setOnMouseExited(event -> {
                    if (Main.canInteractWithVertices && (edge.owner == null || edge.owner == Main.getCurrentPlayer()))
                    {
                        line.setStrokeWidth(4);
                        line.setStroke(getEdgeColor(edge));
                    }
                });

                line.setOnMouseClicked(event -> {
                    if (Main.canInteractWithVertices && edge.owner == null)
                    {
                        Player currentPlayer = Main.getCurrentPlayer();
                        if (Main.isInitializationNobat)
                        {
                            if (Main.pendingInitVertex != null && Main.canBuyEdge(edge, currentPlayer))
                            {
                                Main.handleInitializationNobat(Main.pendingInitVertex, edge, currentPlayer);
                                Main.pendingInitVertex = null;
                            }
                        }
                        else if (Main.canBuyEdge(edge, currentPlayer))
                            Main.showEdgePurchaseDialog(root, edge, currentPlayer);
                    }
                });
                line.setCursor(javafx.scene.Cursor.HAND);

                root.getChildren().add(line);
            }
        }

        for (int i = 0; i<verticalEdges.length; i++)
        {
            for (int j = 0; j<verticalEdges[i].length; j++)
            {
                Edge edge = verticalEdges[i][j];
                double x = CONSTS.OFFSET_X + j * CONSTS.CELL_SIZE;
                double y1 = CONSTS.OFFSET_Y + i * CONSTS.CELL_SIZE;
                double y2 = y1 + CONSTS.CELL_SIZE;

                javafx.scene.shape.Line line = new javafx.scene.shape.Line(x, y1, x, y2);
                line.setStroke(getEdgeColor(edge));
                line.setStrokeWidth(4);
                line.setUserData(edge);

                line.setOnMouseEntered(event -> {
                    if (Main.canInteractWithVertices && (edge.owner == null || edge.owner == Main.getCurrentPlayer()))
                        line.setStroke(Color.LIGHTGRAY);
                });

                line.setOnMouseExited(event -> {
                    if (Main.canInteractWithVertices && (edge.owner == null || edge.owner == Main.getCurrentPlayer()))
                    {
                        line.setStrokeWidth(4);
                        line.setStroke(getEdgeColor(edge));
                    }
                });

                line.setOnMouseClicked(event -> {
                    if (Main.canInteractWithVertices && edge.owner == null)
                    {
                        Player currentPlayer = Main.getCurrentPlayer();
                        if (Main.canBuyEdge(edge, currentPlayer))
                            Main.showEdgePurchaseDialog(root, edge, currentPlayer);
                    }
                });
                line.setCursor(javafx.scene.Cursor.HAND);

                root.getChildren().add(line);
            }
        }
    }

    public static void showPurchaseMenu(Pane root, Vertex vertex, Player player)
    {
        if (Main.isInitializationNobat)
        {
            Main.pendingInitVertex = vertex;
            Main.diceStatusText.setText("⚄: INITIALIZATION - PLAYER " + (Main.currentPlayerIdx + 1) + " NOW SELECT AN EDGE");
            return;
        }

        SnapshotParameters params = new SnapshotParameters();
        params.setFill(Color.TRANSPARENT);
        WritableImage snapshot = root.snapshot(params, null);

        ImageView backgroundImage = new ImageView(snapshot);

        GaussianBlur blur = new GaussianBlur(10);
        backgroundImage.setEffect(blur);

        Pane overlay = new Pane();
        overlay.setPrefSize(CONSTS.WINDOW_WIDTH, CONSTS.WINDOW_HEIGHT);
        overlay.getChildren().add(backgroundImage);

        VBox menu = new VBox(15);
        menu.setAlignment(javafx.geometry.Pos.CENTER);
        menu.setStyle("-fx-background-color: #111111; -fx-background-radius: 20; -fx-padding: 25; -fx-border-color: " + CONSTS.COLOR_GREEN + "; -fx-border-width: 2; -fx-border-radius: 20;");
        menu.setPrefWidth(300);
        menu.setPrefHeight(280);

        Text title = new Text("VERTEX " + vertex.idx);
        title.setFont(Font.font(CONSTS.CUSTOM_FONT.getFamily(), 18));
        title.setFill(Color.WHITE);
        title.setStyle("-fx-font-weight: bold;");

        Button mvpBtn = new Button("TURN TO MVP");
        mvpBtn.setStyle("-fx-background-color: "+CONSTS.COLOR_GREEN+"; -fx-text-fill: black; -fx-font-weight: bold; -fx-padding: 10; -fx-background-radius: 5;");
        mvpBtn.setCursor(javafx.scene.Cursor.HAND);
        mvpBtn.setOnMouseEntered(e -> {
            Timeline timeline = HELPERS.createCustomScaleAnimation(mvpBtn, 1.2, 800);
            timeline.play();
        });
        mvpBtn.setOnMouseExited(e -> {
            Timeline timeline = HELPERS.createCustomScaleAnimation(mvpBtn, 1.0, 800);
            timeline.play();
        });
        mvpBtn.setOnAction(e -> {
            root.getChildren().remove(overlay);
            showPurchaseDialog(root, vertex, "MVP", player);
        });

        Button unicornBtn = new Button("TURN TO UNICORN");
        unicornBtn.setStyle("-fx-background-color: "+CONSTS.COLOR_GREEN+"; -fx-text-fill: black; -fx-font-weight: bold; -fx-padding: 10; -fx-background-radius: 5;");
        unicornBtn.setCursor(javafx.scene.Cursor.HAND);
        unicornBtn.setOnMouseEntered(e -> {
            Timeline timeline = HELPERS.createCustomScaleAnimation(unicornBtn, 1.2, 800);
            timeline.play();
        });
        unicornBtn.setOnMouseExited(e -> {
            Timeline timeline = HELPERS.createCustomScaleAnimation(unicornBtn, 1.0, 800);
            timeline.play();
        });
        unicornBtn.setOnAction(e -> {
            root.getChildren().remove(overlay);
            showPurchaseDialog(root, vertex, "UNICORN", player);
        });

        Button cancelBtn = new Button("CANCEL");
        cancelBtn.setStyle("-fx-background-color: #666; -fx-text-fill: white; -fx-padding: 8; -fx-font-weight: bold; -fx-background-radius: 5;");
        cancelBtn.setCursor(javafx.scene.Cursor.HAND);
        cancelBtn.setOnMouseEntered(e -> {
            Timeline timeline = HELPERS.createCustomScaleAnimation(cancelBtn, 1.2, 800);
            timeline.play();
        });
        cancelBtn.setOnMouseExited(e -> {
            Timeline timeline = HELPERS.createCustomScaleAnimation(cancelBtn, 1.0, 800);
            timeline.play();
        });
        cancelBtn.setOnAction(e -> {
            root.getChildren().remove(overlay);
        });

        menu.getChildren().clear();
        menu.getChildren().add(title);
        if (vertex.type.equals(CONSTS.VERTEX_TYPE_NONE))
            menu.getChildren().add(mvpBtn);
        else if (vertex.type.equals(CONSTS.VERTEX_TYPE_MVP))
            menu.getChildren().add(unicornBtn);
        menu.getChildren().add(cancelBtn);
        menu.setLayoutX((CONSTS.WINDOW_WIDTH - menu.getPrefWidth()) / 2);
        menu.setLayoutY((CONSTS.WINDOW_HEIGHT - menu.getPrefHeight()) / 2);

        overlay.getChildren().add(menu);
        root.getChildren().add(overlay);
    }

    public static void showVertexInfo(Pane root, Vertex vertex, Player player)
    {
        System.out.println("UNICORN " + vertex.idx + " owned by Player " + (vertex.owner.idx + 1));
    }

    public static Color getVertexColor(Vertex vertex)
    {
        if (vertex.owner == null) return Color.LIGHTGRAY;

        int playerIdx = vertex.owner.idx;
        if (playerIdx == 0) return Color.web(CONSTS.PLAYER_1_COLOR);
        if (playerIdx == 1) return Color.web(CONSTS.PLAYER_2_COLOR);
        if (playerIdx == 2) return Color.web(CONSTS.PLAYER_3_COLOR);
        if (playerIdx == 3) return Color.web(CONSTS.PLAYER_4_COLOR);

        return Color.LIGHTGRAY;
    }
    public static Color getEdgeColor(Edge edge)
    {
        if (edge.owner == null) return Color.LIGHTGRAY;

        int playerIdx = edge.owner.idx;
        if (playerIdx == 0) return Color.web(CONSTS.PLAYER_1_COLOR);
        if (playerIdx == 1) return Color.web(CONSTS.PLAYER_2_COLOR);
        if (playerIdx == 2) return Color.web(CONSTS.PLAYER_3_COLOR);
        if (playerIdx == 3) return Color.web(CONSTS.PLAYER_4_COLOR);

        return Color.LIGHTGRAY;
    }

    public static Timeline createCustomScaleAnimation(Node node, double targetScale, double durationMs)
    {
        Timeline timeline = new Timeline();
        double durationPerStep = durationMs / 1000.0 / (CONSTS.PRANS.length - 1);

        double startScale = node.getScaleX();

        for (int i = 0; i<CONSTS.PRANS.length; i++)
        {
            double scale = startScale + (targetScale - startScale) * CONSTS.PRANS[i];
            timeline.getKeyFrames().add(
                    new KeyFrame(Duration.seconds(i * durationPerStep),
                            new KeyValue(node.scaleXProperty(), scale),
                            new KeyValue(node.scaleYProperty(), scale)
                    )
            );
        }
        return timeline;
    }

    public static void showPurchaseDialog(Pane root, Vertex vertex, String type, Player player)
    {
        SnapshotParameters params = new SnapshotParameters();
        params.setFill(Color.TRANSPARENT);
        WritableImage snapshot = root.snapshot(params, null);

        ImageView backgroundImage = new ImageView(snapshot);

        GaussianBlur blur = new GaussianBlur(10);
        backgroundImage.setEffect(blur);

        Pane overlay = new Pane();
        overlay.setPrefSize(CONSTS.WINDOW_WIDTH, CONSTS.WINDOW_HEIGHT);
        overlay.getChildren().add(backgroundImage);

        VBox dialog = new VBox(15);
        dialog.setAlignment(javafx.geometry.Pos.CENTER);
        dialog.setStyle("-fx-background-color: #111111; -fx-background-radius: 20; -fx-padding: 25; -fx-border-color: " + CONSTS.COLOR_GREEN + "; -fx-border-width: 2; -fx-border-radius: 20;");
        dialog.setPrefWidth(300);
        dialog.setPrefHeight(250);

        Text titleText = new Text("GET " + type);
        titleText.setFont(Font.font(CONSTS.CUSTOM_FONT.getFamily()));
        titleText.setFill(Color.WHITE);
        titleText.setStyle("-fx-font-weight: bold;");

        VBox costBox = new VBox(5);
        costBox.setAlignment(javafx.geometry.Pos.CENTER);
        Text costTitle = new Text("COSTS:");
        costTitle.setFill(Color.WHITE);
        costTitle.setFont(Font.font(14));

        Map<String, Integer> costs = null;
        if (type.equals("MVP"))
            costs = CONSTS.MVP_COST.get(0);
        else if (type.equals("UNICORN"))
            costs = CONSTS.UNICORN_COST.get(0);

        if (type.equals("UNICORN") && player.role == CONSTS.PLAYER_ROLE_NERD_AHH)
            costs.put(CONSTS.REWARD_TYPE_CLOUD, 1);

        VBox resourceList = new VBox(3);
        resourceList.setAlignment(javafx.geometry.Pos.CENTER);

        if (costs != null) {
            for (Map.Entry<String, Integer> entry : costs.entrySet())
            {
                String resourceName = entry.getKey();
                int required = entry.getValue();
                int has = 0;

                switch (resourceName)
                {
                    case CONSTS.REWARD_TYPE_AI: has = player.talentCount; break;
                    case CONSTS.REWARD_TYPE_FINTECH: has = player.capitalCount; break;
                    case CONSTS.REWARD_TYPE_CLOUD: has = player.cloudCount; break;
                    case CONSTS.REWARD_TYPE_IP: has = player.patentCount; break;
                    case CONSTS.REWARD_TYPE_DATA: has = player.dataCount; break;
                }

                Text resourceText = new Text(resourceName + ": " + has + "/" + required);
                resourceText.setFill(has >= required ? Color.web(CONSTS.COLOR_GREEN) : Color.web(CONSTS.COLOR_RED));
                resourceText.setFont(Font.font(12));
                resourceList.getChildren().add(resourceText);
            }
        }

        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(javafx.geometry.Pos.CENTER);

        Button purchaseBtn = new Button("PAY");
        purchaseBtn.setStyle("-fx-background-color: "+CONSTS.COLOR_GREEN+"; -fx-text-fill: black; -fx-font-weight: bold; -fx-padding: 8 20; -fx-background-radius: 5;");
        purchaseBtn.setCursor(javafx.scene.Cursor.HAND);
        purchaseBtn.setOnMouseEntered(e -> {
            Timeline timeline = HELPERS.createCustomScaleAnimation(purchaseBtn, 1.2, 800);
            timeline.play();
        });
        purchaseBtn.setOnMouseExited(e -> {
            Timeline timeline = HELPERS.createCustomScaleAnimation(purchaseBtn, 1.0, 800);
            timeline.play();
        });
        purchaseBtn.setOnAction(e -> {
            boolean success = processPurchase(vertex, type, player);
            if (success)
            {
                root.getChildren().remove(overlay);
                refreshVertexColor(root, vertex);
            }
            else
            {
                Text errorMsg = new Text("GET YO BROKE AHH OUTTA HERE");
                errorMsg.setFill(Color.web(CONSTS.COLOR_RED));
                dialog.getChildren().add(errorMsg);
                javafx.animation.PauseTransition pause = new javafx.animation.PauseTransition(javafx.util.Duration.seconds(2));
                pause.setOnFinished(ev -> dialog.getChildren().remove(errorMsg));
                pause.play();
            }
        });

        Button cancelBtn = new Button("CANCEL");
        cancelBtn.setStyle("-fx-background-color: "+CONSTS.COLOR_RED+"; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 20; -fx-background-radius: 5;");
        cancelBtn.setCursor(javafx.scene.Cursor.HAND);
        cancelBtn.setOnMouseEntered(e -> {
            Timeline timeline = HELPERS.createCustomScaleAnimation(cancelBtn, 1.2, 800);
            timeline.play();
        });
        cancelBtn.setOnMouseExited(e -> {
            Timeline timeline = HELPERS.createCustomScaleAnimation(cancelBtn, 1.0, 800);
            timeline.play();
        });
        cancelBtn.setOnAction(e -> {
            root.getChildren().remove(overlay);
        });

        buttonBox.getChildren().addAll(purchaseBtn, cancelBtn);
        costBox.getChildren().addAll(costTitle, resourceList);
        dialog.getChildren().addAll(titleText, costBox, buttonBox);

        dialog.setLayoutX((CONSTS.WINDOW_WIDTH - dialog.getPrefWidth()) / 2);
        dialog.setLayoutY((CONSTS.WINDOW_HEIGHT - dialog.getPrefHeight()) / 2);

        overlay.getChildren().add(dialog);
        root.getChildren().add(overlay);
    }

    public static boolean processPurchase(Vertex vertex, String type, Player player)
    {
        Map<String, Integer> costs = null;

        if (type.equals("MVP"))
            costs = CONSTS.MVP_COST.get(0);
        else if (type.equals("UNICORN"))
            costs = CONSTS.UNICORN_COST.get(0);

        boolean hasEnough = true;
        for (Map.Entry<String, Integer> entry : costs.entrySet())
        {
            String resource = entry.getKey();
            int required = entry.getValue();
            int has = 0;

            switch (resource)
            {
                case CONSTS.REWARD_TYPE_AI: has = player.talentCount; break;
                case CONSTS.REWARD_TYPE_FINTECH: has = player.capitalCount; break;
                case CONSTS.REWARD_TYPE_CLOUD: has = player.cloudCount; break;
                case CONSTS.REWARD_TYPE_IP: has = player.patentCount; break;
                case CONSTS.REWARD_TYPE_DATA: has = player.dataCount; break;
            }

            if (has < required)
            {
                hasEnough = false;
                break;
            }
        }

        if (!hasEnough) return false;

        for (Map.Entry<String, Integer> entry : costs.entrySet())
        {
            String resource = entry.getKey();
            int required = entry.getValue();

            switch (resource)
            {
                case CONSTS.REWARD_TYPE_AI: player.talentCount -= required; break;
                case CONSTS.REWARD_TYPE_FINTECH: player.capitalCount -= required; break;
                case CONSTS.REWARD_TYPE_CLOUD: player.cloudCount -= required; break;
                case CONSTS.REWARD_TYPE_IP: player.patentCount -= required; break;
                case CONSTS.REWARD_TYPE_DATA: player.dataCount -= required; break;
            }
        }

        vertex.type = type;
        vertex.owner = player;
        //longest partnership related
        HELPERS.updateLongestPartnership();

        if (type.equals("MVP"))
            player.score += 1;
        else if (type.equals("UNICORN"))
            player.score += 1;

        Main.updatePlayerInfo();
        // save / load
        new Thread(() -> SaveLoad.saveGame(CONSTS.SAVE_NAME)).start();
        return true;
    }

    public static void refreshVertexColor(Pane root, Vertex targetVertex)
    {
        int vertexIdx = targetVertex.idx;
        int row = vertexIdx / (CONSTS.MAX_WIDTH + 1);
        int col = vertexIdx % (CONSTS.MAX_WIDTH + 1);

        for (Node node : root.getChildren())
        {
            if (node instanceof StackPane)
            {
                StackPane sp = (StackPane) node;
                double x = sp.getLayoutX() + CONSTS.VERTEX_RADIUS;
                double y = sp.getLayoutY() + CONSTS.VERTEX_RADIUS;

                int expectedX = CONSTS.OFFSET_X + col * CONSTS.CELL_SIZE;
                int expectedY = CONSTS.OFFSET_Y + row * CONSTS.CELL_SIZE;

                if (Math.abs(x-expectedX) < 1 && Math.abs(y-expectedY) < 1) // 1 = epsilon here
                {
                    for (Node child : sp.getChildren())
                    {
                        if (child instanceof Circle)
                        {
                            Circle circle = (Circle) child;
                            circle.setFill(getVertexColor(targetVertex));
                            if (targetVertex.type.equals(CONSTS.VERTEX_TYPE_UNICORN))
                            {
                                DropShadow ds = new DropShadow();
                                ds.setRadius(CONSTS.VERTEX_RADIUS);
                                ds.setSpread(0.4);
                                ds.setOffsetX(0);
                                ds.setOffsetY(0);
                                ds.setColor(Color.web(CONSTS.COLOR_GOLD));
                                circle.setEffect(ds);
                            }
                            else
                                circle.setEffect(null);
                            break;
                        }
                    }
                    break;
                }
            }
        }
    }

    //longest partnership related
    public static int vertexIndex(int row, int col)
    {
        return row * (CONSTS.MAX_WIDTH + 1) + col;
    }

    public static ArrayList<Edge> getAdjacentEdges(int row, int col)
    {
        ArrayList<Edge> edges = new ArrayList<>();

        if(col > 0)
            edges.add(Main.horizontalEdges[row][col - 1]);

        if(col < CONSTS.MAX_WIDTH)
            edges.add(Main.horizontalEdges[row][col]);

        if(row > 0)
            edges.add(Main.verticalEdges[row - 1][col]);

        if(row < CONSTS.MAX_HEIGHT)
            edges.add(Main.verticalEdges[row][col]);

        return edges;
    }

    public static int dfsLongestRoad(Player player,
                                     int row,
                                     int col,
                                     HashSet<Edge> visited)
    {
        int best = 0;

        ArrayList<Edge> edges = getAdjacentEdges(row, col);

        for(Edge edge : edges)
        {
            if(edge.owner != player)
                continue;

            if(visited.contains(edge))
                continue;

            visited.add(edge);

            int nextRow;
            int nextCol;

            if(edge.row1 == row && edge.col1 == col)
            {
                nextRow = edge.row2;
                nextCol = edge.col2;
            }
            else
            {
                nextRow = edge.row1;
                nextCol = edge.col1;
            }

            Vertex nextVertex = Main.VERTICES[nextRow][nextCol];

            int length = 1;

            /*
             * Opponent's MVP/UNICORN blocks the road.
             */
            if(nextVertex.owner == null || nextVertex.owner == player)
            {
                length += dfsLongestRoad(player,
                        nextRow,
                        nextCol,
                        visited);
            }

            best = Math.max(best, length);

            visited.remove(edge);
        }

        return best;
    }

    public static int getLongestPartnership(Player player)
    {
        int best = 0;

        for(int r = 0; r <= CONSTS.MAX_HEIGHT; r++)
        {
            for(int c = 0; c <= CONSTS.MAX_WIDTH; c++)
            {
                Vertex v = Main.VERTICES[r][c];

                /*
                 * Can't continue through enemy buildings.
                 */
                if(v.owner != null && v.owner != player)
                    continue;

                HashSet<Edge> visited = new HashSet<>();

                best = Math.max(best,
                        dfsLongestRoad(player,
                                r,
                                c,
                                visited));
            }
        }

        return best;
    }

    public static void updateLongestPartnership()
    {
        new Thread(() -> {
            Player currentWinner = Main.longestPartnershipOwner;
            int currentBest = Main.longestPartnershipLength;

            for (Player p : Main.PLAYERS) {
                if (p == null) continue;
                int length = getLongestPartnership(p);
                if (length > currentBest && length >= 5) {
                    currentWinner = p;
                    currentBest = length;
                }
            }

            final Player finalWinner = currentWinner;
            final int finalBest = currentBest;

            Platform.runLater(() -> {
                if (finalWinner != Main.longestPartnershipOwner) {
                    if (Main.longestPartnershipOwner != null)
                        Main.longestPartnershipOwner.score -= CONSTS.LONGEST_PARTNERSHIP_REWARD;

                    Main.longestPartnershipOwner = finalWinner;
                    Main.longestPartnershipLength = finalBest;

                    if (finalWinner != null)
                        finalWinner.score += CONSTS.LONGEST_PARTNERSHIP_REWARD;

                    Main.updatePlayerInfo();
                }
            });
        }).start();
    }

    // winner window
    public static void showWinnerScreen(Stage stage, Player winner)
    {
        Pane root = new Pane();
        root.setStyle("-fx-background-color: black;");

        VBox box = new VBox(30);
        box.setAlignment(Pos.CENTER);
        box.setPrefWidth(CONSTS.WINDOW_WIDTH);
        box.setPrefHeight(CONSTS.WINDOW_HEIGHT);

        Text title = new Text("THE END");
        title.setFont(Font.font(CONSTS.CUSTOM_FONT.getFamily(), 42));
        title.setFill(Color.web(CONSTS.COLOR_GOLD));

        Text winnerText = new Text("PLAYER " + (winner.idx + 1) + " WINS!");
        winnerText.setFont(Font.font(CONSTS.CUSTOM_FONT.getFamily(), 28));
        winnerText.setFill(Color.WHITE);

        Button exitButton = new Button("EXIT");

        exitButton.setStyle(
                "-fx-font-size:18;" +
                        "-fx-background-color:#ff4444;" +
                        "-fx-text-fill:white;" +
                        "-fx-padding:10 25;" +
                        "-fx-background-radius:8;"
        );

        exitButton.setOnAction(e -> Platform.exit());

        box.getChildren().addAll(title, winnerText, exitButton);

        root.getChildren().add(box);

        Scene scene = new Scene(root,
                CONSTS.WINDOW_WIDTH,
                CONSTS.WINDOW_HEIGHT);

        stage.setScene(scene);
    }

    public static boolean checkWinner()
    {
        for (Player p : Main.PLAYERS)
            if (p != null && p.score >= CONSTS.WINNING_SCORE)
                return true;
        return false;
    }

}