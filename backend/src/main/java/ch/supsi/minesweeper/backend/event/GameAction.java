package ch.supsi.minesweeper.backend.event;

public class GameAction {
    public enum ActionType {
        NEW,    // game started
        MOVE,
        FLAG,
        UNFLAG,
        WIN
    }

    public GameAction() {
    }

    private ActionType type;
    private int row;
    private int col;

    public GameAction(ActionType type, int row, int col) {
        this.type = type;
        this.row = row;
        this.col = col;
    }

    public ActionType getType() {
        return type;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    @Override
    public String toString() {
        return "Action: " + type + " on cell (" + row + ", " + col + ")";
    }
}

