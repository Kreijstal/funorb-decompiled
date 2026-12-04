/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class RasterBuffer {
    int[] field_e;
    static GameConnectionPhase field_g;
    int field_b;
    int field_f;
    java.awt.Image field_c;
    static TwoAxisScrollPane field_d;
    static BitmapFont field_a;

    final static BinaryBitmapFont buildCoverageFontFromIndexedGlyphs(IndexedSprite[] param0, byte[] param1, int param2) {
        int var8 = 0;
        BinaryBitmapFont stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var3 = null;
        RuntimeException var3_ref = null;
        int[] var4 = null;
        int[] var5 = null;
        int[] var6 = null;
        byte[][] var7 = null;
        int var9 = 0;
        int[] var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        int[] var13 = null;
        int[] var14 = null;
        byte[][] var15 = null;
        int[] var16 = null;
        int[] var17 = null;
        int[] var18 = null;
        int[] var19 = null;
        byte[][] var20 = null;
        var9 = BachelorFridge.field_y;
        try {
          if (param0.length != 256) {
            throw new IllegalArgumentException();
          }
          var16 = new int[256];
          var11 = var16;
          var10 = var11;
          var3 = var10;
          var17 = new int[256];
          var12 = var17;
          var4 = var12;
          var18 = new int[256];
          var13 = var18;
          var5 = var13;
          var19 = new int[256];
          var14 = var19;
          var6 = var14;
          var20 = new byte[256][];
          var15 = var20;
          var7 = var15;
          for (var8 = param2; var8 < 256; var8++) {
            var10[var8] = param0[var8].field_f;
            var4[var8] = param0[var8].field_c;
            var5[var8] = param0[var8].field_d;
            var6[var8] = param0[var8].field_e;
            var7[var8] = param0[var8].field_g;
          }
          stackIn_8_0 = new BinaryBitmapFont(param1, var16, var17, var18, var19, var20);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("qm.N(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(')').toString());
        }
    }

    final static String replaceAllLiteral(String param0, String param1, String param2, int param3) {
        StringBuilder discarded$2 = null;
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        String stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        StringBuilder var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        var12 = BachelorFridge.field_y;
        try {
          var4_int = param2.length();
          var5 = param1.length();
          var6 = param0.length();
          if (var5 == 0) {
            throw new IllegalArgumentException("Key cannot have zero length");
          }
          var7 = var4_int;
          var8 = var6 - var5;
          if (~var8 != param3) {
            var9_int = 0;
            while (true) {
              var9_int = param2.indexOf(param1, var9_int);
              if (var9_int < 0) {
                break;
              }
              var9_int = var9_int + var5;
              var7 = var7 + var8;
            }
          }
          var9 = new StringBuilder(var7);
          var10 = 0;
          while (true) {
            var11 = param2.indexOf(param1, var10);
            if (var11 < 0) {
              discarded$2 = var9.append(param2.substring(var10));
              stackIn_14_0 = var9.toString();
              return stackIn_14_0;
            }
            discarded$0 = var9.append(param2.substring(var10, var11));
            discarded$1 = var9.append(param0);
            var10 = var11 + var5;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("qm.J(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param2 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param3).append(')').toString());
        }
    }

    abstract void initialize(int param0, java.awt.Component param1, int param2, int param3);

    final static void drawLobbyComposerWithCurrentTheme(boolean param0, boolean param1, int param2, int param3) {
        FullscreenFocusCanvas.drawLobbyChatComposer(param3, MultiplayerAccessMessages.field_l, AxisScrollbar.field_Bb, param1, -3, param2, LeaderboardRequestAndNoticeState.field_h);
        if (param0) {
          field_d = (TwoAxisScrollPane) null;
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 0) {
          return;
        }
        field_a = null;
        field_d = null;
        field_g = null;
    }

    final static void playBattleSound(int param0, int param1) {
        EmailDomainAndSampleSupport.playSoundEffect(PlayerRoster.field_d[param0], true);
        if (param1 != 7758) {
          field_a = (BitmapFont) null;
        }
    }

    final void setAsRasterTarget(byte param0) {
        int var2 = -17 % ((76 - param0) / 37);
        SoftwareRasterizer.setTarget(this.field_e, this.field_b, this.field_f);
    }

    abstract void drawImage(byte param0, int param1, java.awt.Graphics param2, int param3);

    static {
        field_g = new GameConnectionPhase();
    }
}
