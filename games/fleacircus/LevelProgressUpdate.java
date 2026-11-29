/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LevelProgressUpdate extends IntrusiveNode {
    int field_r;
    static AccountRequestState field_l;
    int field_n;
    int field_p;
    int field_m;
    int field_q;
    int field_i;
    static java.util.zip.CRC32 field_j;
    static int field_o;
    static BitmapFont field_k;

    public static void clearStaticReferences(byte param0) {
        field_l = null;
        field_j = null;
        if (param0 != -92) {
          return;
        }
        field_k = null;
    }

    final static void drawShadedTerrainTilePreview(int param0, int param1, int param2, int param3) {
        SoftwareRasterizer.saveClip(TriangleMesh.field_R);
        int var4 = param3;
        int var5 = param2;
        int var6 = 26 % ((-63 - param1) / 50);
        SoftwareRasterizer.setClip(var4, var5, 16 + var4, 16 + var5);
        TerrainBackdropSprites.field_a[param0].drawWithIntensity(-4, -4, 128);
        SoftwareRasterizer.restoreClip(TriangleMesh.field_R);
    }

    final static QuickChatParameterType lookupQuickChatParameterType(int param0, int param1) {
        int var3 = 0;
        QuickChatParameterType[] var2;
        int var4;
        QuickChatParameterType[] var5;
        var4 = fleas.field_A ? 1 : 0;
        if (param0 != -22471) {
          field_l = (AccountRequestState) null;
        }
        var5 = PendingControlRequestState.getQuickChatParameterTypes(true);
        var2 = var5;
        for (var3 = 0; var3 < var5.length; var3++) {
          if (var5[var3].field_d == param1) {
            return var5[var3];
          }
        }
        return null;
    }

    LevelProgressUpdate(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_r = param2;
        this.field_n = param3;
        this.field_i = param0;
        this.field_q = param5;
        this.field_p = param4;
        this.field_m = param1;
    }

    static {
        field_l = new AccountRequestState();
        field_j = new java.util.zip.CRC32();
    }
}
