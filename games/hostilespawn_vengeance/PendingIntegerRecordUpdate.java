/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingIntegerRecordUpdate extends IntrusiveNode {
    static NineSliceFrame field_j;
    int field_l;
    static int field_o;
    int field_h;
    static IntrusiveDeque field_q;
    static RgbSprite field_n;
    int field_m;
    int field_k;
    int field_i;
    static String field_p;
    int field_r;

    final static RgbSprite[] loadRgbSpriteSheet(int param0, ResourceArchive param1, int param2, int param3) {
        RuntimeException var4 = null;
        RgbSprite[] stackIn_5_0 = null;
        RgbSprite[] stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!MissionSelectionAndResourceAccess.decodeSpriteSheetFromArchive(param0 + 2840, param1, param3, param2)) {
            return null;
          }
          if (param0 == 44) {
            stackIn_7_0 = TileLightingAndSpriteDecoding.buildDecodedColorSprites(param0 ^ 26671);
            return stackIn_7_0;
          }
          stackIn_5_0 = (RgbSprite[]) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("ne.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void drawAchievementIconStrip(int param0, int param1, int param2) {
        int var9 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var10 = 0;
        var10 = HostileSpawn.field_I ? 1 : 0;
        try {
          var3_int = param2;
          var4 = HudTextAndScoreLookupSupport.countSetBits(FieldValidationStatus.field_b, (byte) 19);
          var5 = -1;
          var6 = 0;
          var7 = 0;
          if (param0 != 24) {
            PendingIntegerRecordUpdate.clearDeclaredStaticReferences((byte) 63);
          }
          if (0 < var4) {
            var8 = 32;
            if (8 < var4) {
              var8 = 270 / var4;
            }
            param2 = param2 - (-4 + var8 * var4 / 2);
            for (var9 = 0; 42 > var9; var9++) {
              if (StrongReferenceCacheEntry.isPackedBitSet(var9, FieldValidationStatus.field_b, false)) {
                if (EmailFormatValidator.isPointerInsideRectangle(param1, 0, var8, var8, param2)) {
                  var6 = param2;
                  var7 = param1;
                  var5 = var9;
                } else {
                  if (32 <= var8) {
                    VerticalScrollbar.field_Kb[var9].drawQuarterSizeAveraged(param2, param1);
                  } else {
                    VerticalScrollbar.field_Kb[var9].drawScaled(-6 + param2, -6 + param1, var8, var8);
                  }
                }
                param2 = param2 + var8;
              }
            }
            if (var5 < 0) {
              return;
            }
            if (var8 >= 32) {
              VerticalScrollbar.field_Kb[var5].drawScaled(var6 - 6, var7 - 6, 44, 44);
            } else {
              VerticalScrollbar.field_Kb[var5].drawScaled(var6 - 6, var7 - 6, var8, var8);
            }
            ValidationStatusWidget.field_Z.drawCentred(AchievementNamesAndMissionText.field_b[var5].toUpperCase(), var3_int, param1 - 8, 16776960, -1);
            ValidationStatusWidget.field_Z.drawParagraph(DualLinkNodeDeque.field_g[var5].toUpperCase(), var3_int - 130, param1 + 24, 260, 100, 16777215, -1, 1, 0, 12);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var3), "ne.D(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static RgbSprite copySpriteMirroredHorizontally(RgbSprite param0, byte param1) {
        ArgbSprite var2 = null;
        RuntimeException var2_ref = null;
        ArgbSprite var3 = null;
        RgbSprite stackIn_5_0 = null;
        ArgbSprite stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -4) {
            field_j = (NineSliceFrame) null;
          }
          if (!(param0 instanceof ArgbSprite)) {
            stackIn_5_0 = param0.copyMirroredHorizontally();
            return stackIn_5_0;
          }
          var2 = (ArgbSprite) (param0);
          var3 = var2.copyArgb();
          var3.flipHorizontal();
          stackIn_7_0 = var3;
          return (RgbSprite) ((Object) stackIn_7_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_10_0 = var2_ref;
          stackIn_10_1 = new StringBuilder().append("ne.E(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_n = null;
        int var1 = -38 % ((-58 - param0) / 47);
        field_p = null;
        field_q = null;
        field_j = null;
    }

    final static MusicPatch loadMusicPatch(ResourceArchive param0, int param1, int param2) {
        byte[] var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        byte[] var5 = null;
        MusicPatch stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = param0.getFlatFile(param2, -2);
          var3 = var5;
          if (var5 == null) {
            return null;
          }
          var4 = -14 / ((81 - param1) / 38);
          stackIn_4_0 = new MusicPatch(var5);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_7_0 = var3_ref;
          stackIn_7_1 = new StringBuilder().append("ne.C(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    PendingIntegerRecordUpdate(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_m = param1;
        this.field_i = param0;
        this.field_l = param3;
        this.field_k = param4;
        this.field_r = param2;
        this.field_h = param5;
    }

    static {
        field_o = -1;
        field_p = "Fullscreen play is an option available to subscribing members only. For more details see the website.";
        field_q = new IntrusiveDeque();
    }
}
