/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface DungeonViewport {
    public abstract void advanceTileAnimations(int param0);

    public abstract void startRoomTransition(byte param0);

    public abstract ScreenPoint getTileScreenPosition(int param0, int param1);

    public abstract int getTileIndexAtPosition(int param0, int param1, int param2);

    public abstract void drawDungeon(byte param0);

    public abstract void startTileHighlight(int param0, int param1, int param2);

    public abstract void drawTileHighlight(boolean param0);

    public abstract void rebuildDungeonRaster(int param0);

    public abstract void drawDungeonActionOverlay(boolean param0, int param1, int param2);

    public abstract void prepareTileEffectSprites(int param0, int param1);

    public abstract void clearTileHighlight(int param0);
}
