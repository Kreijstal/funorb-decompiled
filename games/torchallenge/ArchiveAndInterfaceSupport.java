/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveAndInterfaceSupport {
    static String field_e;
    static int field_b;
    static ArchiveNetworkClient field_d;
    static int[] field_c;
    static double field_a;
    static NineSliceFrame field_f;

    final static void configureAndOpenNoticeOverlay(int param0, int param1, BitmapFont param2, int param3, Sprite[] param4, Sprite[] param5, boolean param6, int param7, BitmapFont param8, int param9, int param10, int param11, int param12, int param13, int param14) {
        try {
          Sprite[] var16 = (Sprite[]) null;
          PasswordValidator.configureNoticeThemeFromSprites(param10, param14, HuffmanAndNoticeSupport.field_d, 0, param4, AccountInputValue.field_f, param9, param5, param7, param12, param3, param13, 0, param0, param8, param11, -96, 480, (Sprite[]) null, TextLayout.field_f, param2);
          int var15_int = -62 % ((param1 - 1) / 55);
          GameOverlayController.openInitialGameOverlay(param6, -27055);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "gb.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ',' + param13 + ',' + param14 + ')');
        }
    }

    final static CoverageBitmapFont createBitmapFontFromDecodedGlyphs(int param0, byte[] param1) {
        CoverageBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        CoverageBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            stackIn_2_0 = null;
            return (CoverageBitmapFont) (stackIn_2_0);
          }
          if (param0 != -28993) {
            ArchiveAndInterfaceSupport.clearStaticReferences(16);
          }
          var2 = new CoverageBitmapFont(param1, GameApplet.field_e, ImageProducerRasterBuffer.field_t, MusicPatchPcmStream.field_r, TextLayout.field_e, WhirlpoolHasher.field_m, NineSliceFrame.field_a);
          TowerProjectionAndSpriteState.clearDecodedSpriteData(0);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("gb.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static EmailValidationError rejectNumericEmailDomainLabel(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        EmailValidationError stackIn_3_0 = null;
        Object stackIn_10_0 = null;
        EmailValidationError stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = param1.length();
          if (param0 >= -86) {
            stackIn_3_0 = (EmailValidationError) null;
            return stackIn_3_0;
          }
          var3 = 0;
          while (true) {
            if (var3 >= var2_int) {
              stackIn_13_0 = CachedArchiveSource.field_g;
              return stackIn_13_0;
            }
            var4 = param1.charAt(var3);
            if (var4 < 48) {
              return null;
            }
            if (57 >= var4) {
              var3++;
              continue;
            }
            break;
          }
          stackIn_10_0 = null;
          return (EmailValidationError) (stackIn_10_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("gb.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static int getAudioBufferDurationMillis(int param0) {
        int var1 = 82 / ((-2 - param0) / 38);
        return TowerEntityAndLevelState.field_f;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 40) {
          field_f = (NineSliceFrame) null;
        }
        field_f = null;
        field_e = null;
        field_c = null;
        field_d = null;
    }

    static {
        field_b = 20;
        field_e = "Create a free account to start using this feature";
        field_c = new int[]{11, 22, 1};
        field_a = Math.atan2(1.0, 0.0);
    }
}
