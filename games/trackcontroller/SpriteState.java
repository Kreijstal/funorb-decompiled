/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpriteState extends DualLinkNode {
    int field_t;
    static int[] field_u;
    static int field_p;
    static AudioOutput field_x;
    int field_v;
    static int field_y;
    int field_q;
    int field_o;
    int field_r;
    static PendingRankingTableRequest field_w;
    int field_s;

    final static int getHoveredTooltipIndex(int param0) {
        if (param0 != 1) {
          SpriteState.lowerSoundEffectsVolume(-106);
        }
        if (!GameApplet.field_k && RotarySelectionButton.field_L >= BufferedSocket.field_o &&
          !(BufferedSocket.field_o + NineSliceFramePainter.field_a <= RotarySelectionButton.field_L)) {
          return field_y;
        }
        return -1;
    }

    final static void lowerSoundEffectsVolume(int param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (32 >= CanvasAndMusicOutput.field_d) {
          SocketArchiveRequestConnection.setSoundEffectsVolume(0, (byte) -74);
        } else {
          var1 = CanvasAndMusicOutput.field_d % 32;
          if (var1 == 0) {
            var1 = 32;
          }
          SocketArchiveRequestConnection.setSoundEffectsVolume(-var1 + CanvasAndMusicOutput.field_d, (byte) -74);
        }
        var1Lifetime1 = 67 / ((-19 - param0) / 48);
    }

    final static Sprite[] buildNineSlicePanelSprites(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var14 = 0;
        int var9;
        Sprite[] var10;
        Sprite[] var11_ref_qj__;
        int var11;
        int var12;
        Sprite var13;
        int var15;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        int var12Lifetime4;
        var15 = TrackController.field_F ? 1 : 0;
        var9 = param6 + param1 + param2;
        var10 = new Sprite[]{new Sprite(var9, var9), new Sprite(param7, var9), new Sprite(var9, var9), new Sprite(var9, param7), new Sprite(64, 64), new Sprite(var9, param7), new Sprite(var9, var9), new Sprite(param7, var9), new Sprite(var9, var9)};
        var11_ref_qj__ = var10;
        for (var12 = 0; var12 < var11_ref_qj__.length; var12++) {
          var13 = var11_ref_qj__[var12];
          for (var14 = 0; var13.pixels.length > var14; var14++) {
            var13.pixels[var14] = param0;
          }
        }
        if (param8 > -82) {
          field_y = 69;
        }
        for (var11 = 0; var11 < param6; var11++) {
          for (var12Lifetime1 = 0; var12Lifetime1 < var9; var12Lifetime1++) {
            var10[6].pixels[(-1 - var11 + var9) * var9 + var12Lifetime1] = param3;
            var10[8].pixels[(-1 + var9 - var11) * var9 + var12Lifetime1] = param3;
            var10[2].pixels[var12Lifetime1 * var9 - var11 - (1 - var9)] = param3;
            var10[8].pixels[var9 + (-1 - var11 + var9 * var12Lifetime1)] = param3;
          }
        }
        for (var11Lifetime1 = 0; var11Lifetime1 < param6; var11Lifetime1++) {
          for (var12Lifetime2 = 0; var9 > var12Lifetime2; var12Lifetime2++) {
            var10[0].pixels[var12Lifetime2 + var11Lifetime1 * var9] = param4;
            var10[0].pixels[var12Lifetime2 * var9 + var11Lifetime1] = param4;
            if (var12Lifetime2 < -var11Lifetime1 + var9) {
              var10[2].pixels[var12Lifetime2 + var11Lifetime1 * var9] = param4;
              var10[6].pixels[var9 * var12Lifetime2 + var11Lifetime1] = param4;
            }
          }
        }
        for (var11Lifetime2 = 0; var11Lifetime2 < param7; var11Lifetime2++) {
          for (var12Lifetime3 = 0; param6 > var12Lifetime3; var12Lifetime3++) {
            var10[7].pixels[var11Lifetime2 + (-1 - var12Lifetime3 + var9) * param7] = param3;
            var10[5].pixels[-1 + var9 - (var12Lifetime3 - var9 * var11Lifetime2)] = param3;
            var10[1].pixels[var12Lifetime3 * param7 + var11Lifetime2] = param4;
            var10[3].pixels[var9 * var11Lifetime2 + var12Lifetime3] = param4;
          }
        }
        for (var11Lifetime3 = 0; var11Lifetime3 < param7 >> 1; var11Lifetime3++) {
          for (var12Lifetime4 = 0; var12Lifetime4 < param2; var12Lifetime4++) {
            var10[1].pixels[(-var12Lifetime4 + var9 - 1) * param7 + var11Lifetime3] = param5;
            var10[3].pixels[var9 * var11Lifetime3 - (1 - var9) - var12Lifetime4] = param5;
            var10[7].pixels[var11Lifetime3 + param7 * var12Lifetime4] = param5;
            var10[5].pixels[var9 * var11Lifetime3 + var12Lifetime4] = param5;
          }
        }
        return var10;
    }

    public static void clearStaticReferences(byte param0) {
        field_w = null;
        field_u = null;
        field_x = null;
        if (param0 != 12) {
          field_w = (PendingRankingTableRequest) null;
        }
    }

    SpriteState() {
    }

    static {
        field_p = 0;
        field_y = -1;
        field_w = null;
    }
}
