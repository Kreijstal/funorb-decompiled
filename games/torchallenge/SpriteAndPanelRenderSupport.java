/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteAndPanelRenderSupport {
    static Sprite[] field_d;
    static String[] field_c;
    static IntrusiveDeque field_a;
    static Sprite[] field_b;
    static boolean[][][] field_e;
    static int[][] field_j;
    static int[] field_g;
    static int[][] field_f;
    static int[] field_h;
    static TowerSceneRenderer field_i;

    final static void drawSlidingMenuTitlePanel(int param0, int param1, int param2, int param3, int param4) {
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        Sprite[] var11;
        Sprite var12;
        int var13;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var6Lifetime2Lifetime1;
        int var7Lifetime2Lifetime1;
        var13 = TorChallenge.field_F ? 1 : 0;
        if (TextLayout.field_d[param0][18] < 0) {
          return;
        }
        var5 = SingleChildWidgetContainer.field_B[param0][0];
        if (0 > var5) {
          return;
        }
        var6 = SingleChildWidgetContainer.field_B[param0][2];
        var7 = SingleChildWidgetContainer.field_B[param0][3];
        var8 = SingleChildWidgetContainer.field_B[param0][4];
        var9 = SingleChildWidgetContainer.field_B[param0][5];
        var10 = -1 - var9;
        if (param2 < 0 &&
          param1 <= 0) {
          return;
        }
        if (0 < param2 &&
          param1 >= param4) {
          return;
        }
        if (param3 > -108) {
          field_h = (int[]) null;
        }
        if ((param2 < 0 ||
          param2 > 0) &&
          (param1 > 0 &&
          param4 > param1)) {
          if (param2 < 0) {
            var7 = (var7 - var10) * param1 / param4 + var10;
          } else {
            var7 = var7 + param1 * (var10 - var7) / param4;
          }
        }
        var11 = DebouncedFieldValidator.field_i;
        GzipDecoder.drawNineSlice(var11, var9, var8, (byte) 102, var7, var6);
        var12 = MarkedSliderRenderer.field_o[var5];
        var7Lifetime1 = SingleChildWidgetContainer.field_B[param0][7];
        var6Lifetime1 = SingleChildWidgetContainer.field_B[param0][6];
        var10 = -SingleChildWidgetContainer.field_B[param0][3] + var10 + var7Lifetime1;
        if ((param2 < 0 ||
          param2 > 0) && (param1 > 0 &&
          param4 > param1)) {
          if (param2 >= 0) {
            var7Lifetime1 = var7Lifetime1 + (-var7Lifetime1 + var10) * param1 / param4;
          } else {
            var7Lifetime1 = var10 + param1 * (-var10 + var7Lifetime1) / param4;
          }
        }
        var12.drawTransparent(var6Lifetime1, var7Lifetime1);
        if (0 == param0) {
          var6Lifetime2 = SingleChildWidgetContainer.field_B[0][8];
          var7Lifetime2 = SingleChildWidgetContainer.field_B[0][9];
          AlternateNumericLoginCredentials.field_j.drawTransparent(var6Lifetime2, var7Lifetime2);
          var7Lifetime2Lifetime1 = SingleChildWidgetContainer.field_B[0][11];
          var6Lifetime2Lifetime1 = SingleChildWidgetContainer.field_B[0][10];
          AlternateNumericLoginCredentials.field_j.drawTransparent(var6Lifetime2Lifetime1, var7Lifetime2Lifetime1);
        }
        return;
    }

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        field_e = (boolean[][][]) null;
        field_d = null;
        field_i = null;
        field_j = (int[][]) null;
        if (param0 != -5) {
          field_g = (int[]) null;
        }
        field_b = null;
        field_h = null;
        field_c = null;
        field_f = (int[][]) null;
        field_a = null;
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    final static void clearLoginResponseFlagFromPacket(byte param0) {
        if (param0 != -44) {
          field_h = (int[]) null;
        }
        NumericLoginCredentials.field_e = false;
        ClientTimingAndPacketState.field_b.readUnsignedByte(-117);
    }

    final static void decodeIndexedSpriteSheet(byte[] param0, int param1) {
        byte dupTemp$0 = 0;
        byte dupTemp$1 = 0;
        int stackIn_22_0 = 0;
        int stackIn_22_1 = 0;
        int stackIn_36_0 = 0;
        int stackIn_37_1 = 0;
        int stackIn_47_0 = 0;
        int stackIn_48_1 = 0;
        RuntimeException stackIn_53_0 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        byte[] var8 = null;
        byte[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        PacketBuffer var16 = null;
        PacketBuffer var17 = null;
        byte[] var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        var15 = TorChallenge.field_F ? 1 : 0;
        try {
          var16 = new PacketBuffer(param0);
          var17 = var16;
          var17.position = param0.length - 2;
          OfflineSessionAndSaveSupport.field_b = var17.readUnsignedShort(false);
          GameApplet.field_e = new int[OfflineSessionAndSaveSupport.field_b];
          PreviewAndSpriteDecodeState.field_c = new boolean[OfflineSessionAndSaveSupport.field_b];
          MatchingFieldValidator.field_t = new byte[OfflineSessionAndSaveSupport.field_b][];
          NineSliceFrame.field_a = new byte[OfflineSessionAndSaveSupport.field_b][];
          TextLayout.field_e = new int[OfflineSessionAndSaveSupport.field_b];
          MusicPatchPcmStream.field_r = new int[OfflineSessionAndSaveSupport.field_b];
          ImageProducerRasterBuffer.field_t = new int[OfflineSessionAndSaveSupport.field_b];
          var17.position = param0.length - 7 - 8 * OfflineSessionAndSaveSupport.field_b;
          PasswordFieldRenderer.field_B = var17.readUnsignedShort(false);
          BenefitsAndLoginState.field_g = var17.readUnsignedShort(false);
          var3 = 1 + (255 & var17.readUnsignedByte(-94));
          for (var4 = 0; OfflineSessionAndSaveSupport.field_b > var4; var4++) {
            GameApplet.field_e[var4] = var16.readUnsignedShort(false);
          }
          for (var4Lifetime1 = param1; var4Lifetime1 < OfflineSessionAndSaveSupport.field_b; var4Lifetime1++) {
            ImageProducerRasterBuffer.field_t[var4Lifetime1] = var17.readUnsignedShort(false);
          }
          for (var4Lifetime2 = 0; var4Lifetime2 < OfflineSessionAndSaveSupport.field_b; var4Lifetime2++) {
            MusicPatchPcmStream.field_r[var4Lifetime2] = var17.readUnsignedShort(false);
          }
          for (var4Lifetime3 = 0; var4Lifetime3 < OfflineSessionAndSaveSupport.field_b; var4Lifetime3++) {
            TextLayout.field_e[var4Lifetime3] = var17.readUnsignedShort(false);
          }
          var17.position = -(var3 * 3) + 3 + (-(8 * OfflineSessionAndSaveSupport.field_b) + param0.length - 7);
          WhirlpoolHasher.field_m = new int[var3];
          for (var4Lifetime4 = 1; var4Lifetime4 < var3; var4Lifetime4++) {
            WhirlpoolHasher.field_m[var4Lifetime4] = var17.readUnsignedMedium(0);
            if (0 == WhirlpoolHasher.field_m[var4Lifetime4]) {
              WhirlpoolHasher.field_m[var4Lifetime4] = 1;
            }
          }
          var17.position = 0;
          for (var4Lifetime5 = 0; var4Lifetime5 < OfflineSessionAndSaveSupport.field_b; var4Lifetime5++) {
            var5 = MusicPatchPcmStream.field_r[var4Lifetime5];
            var6 = TextLayout.field_e[var4Lifetime5];
            var7 = var6 * var5;
            var20 = new byte[var7];
            var18 = var20;
            var8 = var18;
            NineSliceFrame.field_a[var4Lifetime5] = var20;
            var21 = new byte[var7];
            var19 = var21;
            var9 = var19;
            MatchingFieldValidator.field_t[var4Lifetime5] = var21;
            var10 = 0;
            var11 = var17.readUnsignedByte(-91);
            stackIn_22_0 = 0;
            stackIn_22_1 = var11 & 1;
            if (stackIn_22_0 == stackIn_22_1) {
              for (var12 = 0; var7 > var12; var12++) {
                var8[var12] = var17.readByte((byte) 90);
              }
              if ((var11 & 2) != 0) {
                for (var12 = 0; var12 < var7; var12++) {
                  dupTemp$0 = var17.readByte((byte) 102);
                  var9[var12] = dupTemp$0;
                  var13 = dupTemp$0;
                  stackIn_47_0 = var10;
                  if (var13 == -1) {
                    stackIn_48_1 = 0;
                  } else {
                    stackIn_48_1 = 1;
                  }
                  var10 = stackIn_47_0 | stackIn_48_1;
                }
              }
            } else {
              for (var12 = 0; var12 < var5; var12++) {
                for (var13 = 0; var6 > var13; var13++) {
                  var8[var12 + var13 * var5] = var17.readByte((byte) 114);
                }
              }
              if ((var11 & 2) != 0) {
                for (var12 = 0; var12 < var5; var12++) {
                  for (var13 = 0; var6 > var13; var13++) {
                    dupTemp$1 = var17.readByte((byte) 98);
                    var9[var12 + var13 * var5] = dupTemp$1;
                    var14 = dupTemp$1;
                    stackIn_36_0 = var10;
                    if (var14 == -1) {
                      stackIn_37_1 = 0;
                    } else {
                      stackIn_37_1 = 1;
                    }
                    var10 = stackIn_36_0 | stackIn_37_1;
                  }
                }
              }
            }
            PreviewAndSpriteDecodeState.field_c[var4Lifetime5] = var10 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_53_0 = var2;
          stackIn_53_1 = new StringBuilder().append("ba.E(");
          if (param0 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_53_0), ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void showProgressDialog(byte param0) {
        LoginCredentials.field_b.closeAllDialogs(param0 + 8389890);
        if (ArchiveSourceManager.field_k == null) {
          ArchiveSourceManager.field_k = new ProgressDialog(LoginCredentials.field_b, SavedProgressAndConnectionStatus.field_a);
        }
        LoginCredentials.field_b.showDialog((byte) 53, (UiComponent) (ArchiveSourceManager.field_k));
        if (param0 != 15) {
          SpriteAndPanelRenderSupport.drawSlidingMenuTitlePanel(-4, 102, 101, -116, -9);
        }
    }

    static {
        field_c = new String[]{null, "To store your progress, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and score, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue."};
        field_e = new boolean[][][]{new boolean[][]{new boolean[]{false, true, false}, new boolean[]{true, false}, new boolean[]{true, false}, new boolean[]{true, true, true, true, true, true}, new boolean[]{true, false}, new boolean[]{false}, new boolean[]{true, true, true, true, true, true}}, new boolean[][]{new boolean[]{true, false}, new boolean[]{true, false, true, false}, new boolean[]{false, true, true, true, false, false}, new boolean[]{false, true, true, false, true, false}, new boolean[]{false, true, true, false, false}, new boolean[]{true, true, false, true, false}, new boolean[]{false}}, new boolean[][]{new boolean[]{false, true, false}, new boolean[]{false, true}, new boolean[]{false, true, true, false}, new boolean[]{false, true, true, true, true, true}, new boolean[]{false, true, true}, new boolean[]{false}, new boolean[]{true, true, true, true, true, true}}};
        field_g = new int[]{1, 2, 3, 4, 5, 6, 7, 22, 23, 24};
        field_h = new int[8192];
        field_f = new int[2][2];
    }
}
