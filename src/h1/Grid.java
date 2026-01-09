package h1;

public class Grid {

    private Cell[][] gridArray;

    // Getter / Setter
    public Cell[][] getGridArray() {
        return gridArray;
    }

    public void setGridArray(Cell[][] gridArray) {
        this.gridArray = gridArray;
    }

    // Konstruktor
    public Grid(Cell[] cells, int gridRows, int gridCols) {

        gridArray = new Cell[gridRows][gridCols];

        // Zellen erzeugen
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridCols; c++) {
                gridArray[r][c] = new Cell(r, c);
            }
        }

        // Zellen aus cells als lebendig markieren
        for (Cell cell : cells) {
            int r = cell.getIndexRow();
            int c = cell.getIndexCol();

            if (r >= 0 && r < gridRows && c >= 0 && c < gridCols) {
                gridArray[r][c].setAlive(true);
            }
        }

        // Nachbarn zählen + NextGen bestimmen
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridCols; c++) {
                gridArray[r][c].countLivingNeighbors(gridArray);
            }
        }
    }

    // computeNextGen
    public void computeNextGen() {

        // Alive-Status aktualisieren
        for (int r = 0; r < gridArray.length; r++) {
            for (int c = 0; c < gridArray[0].length; c++) {
                gridArray[r][c].setAlive(
                        gridArray[r][c].isAliveNextGen()
                );
            }
        }

        // Nachbarn neu berechnen
        for (int r = 0; r < gridArray.length; r++) {
            for (int c = 0; c < gridArray[0].length; c++) {
                gridArray[r][c].countLivingNeighbors(gridArray);
            }
        }
    }

    // computeGeneration
    public void computeGeneration(int n) {
        for (int i = 0; i < n; i++) {
            computeNextGen();
        }
    }
}

