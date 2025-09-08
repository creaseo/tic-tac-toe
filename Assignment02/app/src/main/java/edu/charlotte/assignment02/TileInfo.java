package edu.charlotte.assignment02;

import android.service.quicksettings.Tile;

public class TileInfo {
    private int tileId;
    private int x;
    private int y;
    private String parity = "";

    private boolean marked = false;

    public TileInfo(int tileId, int x, int y){
        this.tileId = tileId;
        this.x = x;
        this.y = y;
    }

    public int getTileId() {
        return tileId;
    }

    public void setTileId(int tileId) {
        this.tileId = tileId;
    }

    public String getParity() {
        return parity;
    }

    public void setParity(String parity) {
        this.parity = parity;
    }

    public boolean isMarked() {
        return marked;
    }

    public void setMarked(boolean marked) {
        this.marked = marked;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
