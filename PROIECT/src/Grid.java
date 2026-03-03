import java.util.ArrayList;
import java.util.Random;

public class Grid extends ArrayList<ArrayList<Cell>> {
    public int lines;
    public int columns;
    public GCharacter player;
    public Cell playerCell;
    public CellEntityType currentCell;

    public Grid(int lines, int columns) {
        this.lines = lines;
        this.columns = columns;
    }

    public static Grid generateMap(int lines, int columns) {
        if (lines > 10 || columns > 10) {
            throw new IllegalArgumentException("EROARE: Dim mapa > 10x10");
        }

        Grid grid = new Grid(lines, columns);
        Random random = new Random();
        for (int i = 0; i < lines; i++) {
            ArrayList<Cell> row = new ArrayList<>();
            for (int j = 0; j < columns; j++) {
                row.add(new Cell(i, j, CellEntityType.VOID));
            }
            grid.add(row);
        }
        int total = lines * columns;
        int minreq = 8;
        int Sanctuaries = (2 + random.nextInt(total - minreq + 1))/2;
        int Enemies = (4 + random.nextInt(total - minreq - Sanctuaries + 1))/2;

        for (int i = 0; i < Sanctuaries; i++) {
            placeInGrid(grid, CellEntityType.SANCTUARY);
        }

        for (int i = 0; i < Enemies; i++) {
            placeInGrid(grid, CellEntityType.ENEMY);
        }

        placeInGrid(grid, CellEntityType.PORTAL);

        placeInGrid(grid, CellEntityType.PLAYER);
        return grid;
    }
    public static void placeInGrid(Grid grid, CellEntityType type){
        Random random = new Random();
        int length = grid.size();
        int width = grid.get(0).size();
        Cell cell = null;

        while (cell == null || cell.getType() != CellEntityType.VOID) {
            int x = random.nextInt(length);
            int y = random.nextInt(width);
            cell = grid.get(x).get(y);
        }

        cell.setType(type);

        if (type == CellEntityType.PLAYER) {
            grid.playerCell = cell;
        }
    }


    public void goNorth(){
        int newX = playerCell.getX() - 1;
        if (newX < 0) {
            throw new IllegalArgumentException("Nu te poți deplasa spre nord: ai atins marginea hărții.");
        }
        movePlayerTo(newX, playerCell.getY());
    }

    public void goSouth() {
        int newX = playerCell.getX() + 1;
        if (newX >= lines) {
            throw new IllegalArgumentException("Nu te poți deplasa spre sud: ai atins marginea hărții.");
        }
        movePlayerTo(newX, playerCell.getY());
    }

    public void goWest(){
        int newY = playerCell.getY() - 1;
        if (newY < 0) {
            throw new IllegalArgumentException("Nu te poți deplasa spre vest: ai atins marginea hărții.");
        }
        movePlayerTo(playerCell.getX(), newY);
    }

    public void goEast(){
        int newY = playerCell.getY() + 1;
        if (newY >= columns) {
            throw new IllegalArgumentException("Nu te poți deplasa spre est: ai atins marginea hărții.");
        }
        movePlayerTo(playerCell.getX(), newY);
    }

    private void movePlayerTo(int x, int y) {
        currentCell = get(x).get(y).getType();
        if (!playerCell.isVisited()) {
            playerCell.visit();
        }
        playerCell.setType(CellEntityType.VOID);

        playerCell = get(x).get(y);
        playerCell.setType(CellEntityType.PLAYER);

    }
    public String getFinalStats(Grid grid) {
        StringBuilder stats = new StringBuilder();

        stats.append("===== Statistici Joc =====<br>");
        stats.append("Nume Jucător: ").append(grid.player.getName()).append("<br>");
        stats.append("Nivel: ").append(grid.player.getCurrentLevel()).append("<br>");
        stats.append("Experiență: ").append(grid.player.getExperience()).append("<br>");
        stats.append("Viață: ").append(grid.player.getCurrentLife())
                .append(" / ").append(grid.player.getMaxLife()).append("<br>");
        stats.append("Mana: ").append(grid.player.getCurrentMana())
                .append(" / ").append(grid.player.getMaxMana()).append("<br>");
        stats.append("Inamici Înfrânți: ").append(grid.player.getEnemiesdefeated()).append("<br>");
        stats.append("==========================");

        return stats.toString();
    }
}