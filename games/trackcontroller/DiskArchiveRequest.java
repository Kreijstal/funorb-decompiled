/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskArchiveRequest extends AsyncRequest {
    int field_y;
    DiskArchiveStore field_A;
    byte[] field_z;
    static OverlayAndLoadingStatus field_x;
    static long[][] field_B;
    static long[] field_D;
    static Archive field_C;

    final byte[] getData(int param0) {
        if (this.field_w) {
          throw new RuntimeException();
        }
        if (param0 != 512) {
          return (byte[]) null;
        }
        return this.field_z;
    }

    public static void clearStaticReferences(byte param0) {
        field_C = null;
        field_D = null;
        field_x = null;
        if (param0 != -44) {
          return;
        }
        field_B = (long[][]) null;
    }

    final int getProgressPercent(byte param0) {
        if (this.field_w) {
          return 0;
        }
        if (param0 != 43) {
          this.getData(126);
        }
        return 100;
    }

    final static void drawAllDialogLayers(boolean param0, int param1) {
        int var2 = 89 / ((param1 - 11) / 33);
        AlphaWidgetContainer.field_E.drawAllLayers(0, 0, 0);
    }

    DiskArchiveRequest() {
    }

    static {
        int var1 = 0;
        long var2 = 0L;
        long var4 = 0L;
        long var6 = 0L;
        long var8 = 0L;
        long var10 = 0L;
        long var12 = 0L;
        int var14 = 0;
        field_x = new OverlayAndLoadingStatus();
        field_B = new long[8][256];
        field_D = new long[11];
        int var0 = 0;
        while (var0 < 256) {
            var1 = "ᠣ웨螸ŏ㚦틵祯酒悼鮎ꌌ笵ᷠퟂ⹋﹗ᕷ㟥鿰䫚壉⤊놠殅뵝ჴ쬾է䆋Ᵹ闘ﯮ籦\udd17䞞쨭뼇굚茳挂ꩱ젙䧙守騦㊰햀뻍㑈ｺ遟⁨᪮둔錢擱猒䀈쏬\udba1贽需켫皂혛떯橐䗳ワ㽕ꋪ斺⿀\ude1c﵍鉵ڊ닦ฟ拔ꢖ暈╙葲㥌幸㢌톥댡鰞䏇ﰄ写洍﫟縤㮫츑轎럫㲁铷뤓ⳓ쐃噄義⪻셓\udc0b鵬ㅴ겉ᓡᘺ椉炶탭챂颤⡜".charAt(var0 / 2);
            var2 = (var0 & 1) != 0 ? (long)(255 & var1) : (long)(var1 >>> 8);
            var4 = var2 << 1;
            if (var4 >= 256L) {
                var4 = var4 ^ 285L;
            }
            var6 = var4 << 1;
            if (var6 >= 256L) {
                var6 = var6 ^ 285L;
            }
            var8 = var2 ^ var6;
            var10 = var6 << 1;
            if (!(256L > var10)) {
                var10 = var10 ^ 285L;
            }
            var12 = var2 ^ var10;
            field_B[0][var0] = GameScreenState.bitwiseOr(var12, GameScreenState.bitwiseOr(GameScreenState.bitwiseOr(var8 << 16, GameScreenState.bitwiseOr(var10 << 24, GameScreenState.bitwiseOr(var2 << 32, GameScreenState.bitwiseOr(var6 << 40, GameScreenState.bitwiseOr(var2 << 48, var2 << 56))))), var4 << 8));
            for (var14 = 1; 8 > var14; var14++) {
                field_B[var14][var0] = GameScreenState.bitwiseOr(field_B[var14 - 1][var0] << 56, field_B[var14 - 1][var0] >>> 8);
            }
            var0++;
        }
        field_D[0] = 0L;
        for (var0 = 1; var0 <= 10; var0++) {
            var1 = -8 + var0 * 8;
            field_D[var0] = GameScreenState.bitwiseXor(UiWidget.bitwiseAnd(255L, field_B[7][var1 + 7]), GameScreenState.bitwiseXor(UiWidget.bitwiseAnd(field_B[6][6 + var1], 65280L), GameScreenState.bitwiseXor(GameScreenState.bitwiseXor(GameScreenState.bitwiseXor(UiWidget.bitwiseAnd(field_B[3][var1 + 3], 1095216660480L), GameScreenState.bitwiseXor(UiWidget.bitwiseAnd(field_B[2][2 + var1], 280375465082880L), GameScreenState.bitwiseXor(UiWidget.bitwiseAnd(field_B[0][var1], -72057594037927936L), UiWidget.bitwiseAnd(71776119061217280L, field_B[1][var1 + 1])))), UiWidget.bitwiseAnd(field_B[4][4 + var1], 4278190080L)), UiWidget.bitwiseAnd(field_B[5][var1 + 5], 16711680L))));
        }
    }
}
