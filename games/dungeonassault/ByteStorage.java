/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ByteStorage {
    static DungeonTooltip field_e;
    static String field_d;
    static byte[] field_c;
    static String[] field_b;
    static String[] field_a;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        field_e = null;
        field_d = null;
        int var1 = 113 % ((85 - param0) / 33);
    }

    final static void drawAccountOverlayWidgets(boolean param0, byte param1) {
        IndexedParticleEmitter.field_w.drawAllLayers(0, 0, 452);
        if (param1 != -106) {
          ByteStorage.drawHorizontalFrameStrip(-99, (byte) -119, 66, 70, false);
        }
    }

    final static void drawHorizontalFrameStrip(int param0, byte param1, int param2, int param3, boolean param4) {
        int var5 = 91 / ((-26 - param1) / 59);
        if (param4) {
          RaidTargetSelectionState.drawTiledHorizontalFrame(param2, 1, -14561, 1, param0, param3);
          return;
        }
        RaidTargetSelectionState.drawTiledHorizontalFrame(param2, 0, -14561, 0, param0, param3);
    }

    abstract void setBytes(byte[] param0, int param1);

    abstract byte[] getBytes(byte param0);

    static {
        field_d = "Enter the name you'd prefer. This is the name displayed to other players.";
        field_c = new byte[520];
        field_b = new String[]{null, "To start a raid, select a player from the table and <col=FF0000>left-click the 'Raid' button near the bottom of the screen</col>."};
        field_a = new String[6];
        field_e = null;
    }
}
