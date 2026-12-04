/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaidPresentationResources extends WidgetTreeNode {
    static int field_Hb;
    static RgbSprite field_Ib;
    static VolumeAdjustedMusicTrack field_Lb;
    static RgbSprite[] field_Gb;
    static String field_Jb;
    static String field_Kb;

    final static RgbSprite projectIsometricSprite(RgbSprite param0, byte param1) {
        int var3 = 0;
        int var4 = 0;
        RgbSprite stackIn_39_0 = null;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        RgbSprite var22 = null;
        int var15Lifetime1;
        var21 = DungeonAssault.field_K;
        try {
          if (param0 == null) {
            return null;
          }
          if (param0.field_y == 0) {
            return null;
          }
          if (param0.field_v == 0) {
            return null;
          }
          var22 = new RgbSprite(64, 48);
          for (var3 = 0; 48 > var3; var3++) {
            for (var4 = 0; var4 < 64; var4++) {
              boolean decompiledFrameRemainder0 = true;
              var5 = (var4 * 3 - var3 * 4 << 4) / 6 + 256;
              var6 = (4 * var3 + 3 * var4 << 4) / 6 - 256;
              var7 = var5 >> 4;
              var8 = var5 & 15;
              var9 = var6 >> 4;
              var10 = var6 & 15;
              if (0 <= var7 &&
                var9 >= 0 &&
                var7 < 32 &&
                var9 < 32) {
                var11 = 32 * var9 + var7;
                var12 = param0.field_B[var11];
                var13 = 16711935 & var12;
                var14 = var12 & 65280;
                if (0 < var8 &&
                  var7 < 31) {
                  var15 = param0.field_B[var11 + 1];
                  var16 = 16711935 & var15;
                  var13 = (-var8 + 16) * var13 + var16 * var8;
                  var17 = 65280 & var15;
                  var14 = (-var8 + 16) * var14 + var17 * var8;
                  var13 = var13 >> 4 & 16711935;
                  var14 = (1044489 & var14) >> 4;
                  if (0 < var10) {
                    if (var9 >= 31) {
                      var15 = var3 * 64 + var4;
                      var22.field_B[var15] = ClientSoundAndTextSupport.bitwiseOr(var14, var13);
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      var15 = param0.field_B[32 + var11];
                      var17 = 65280 & var15;
                      var16 = 16711935 & var15;
                      var18 = param0.field_B[33 + var11];
                      var19 = 16711935 & var18;
                      var20 = var18 & 65280;
                      var16 = (-var8 + 16) * var16 + var19 * var8;
                      var17 = var17 * (-var8 + 16) + var8 * var20;
                      var16 = (267390963 & var16) >> 4;
                      var13 = var10 * var16 + var13 * (16 - var10);
                      var17 = 65280 & var17 >> 4;
                      var13 = 16711935 & var13 >> 4;
                      var14 = var14 * (16 - var10) + var17 * var10;
                      var14 = (1044481 & var14) >> 4;
                    }
                  }
                } else {
                  if (var10 > 0 &&
                    var9 < 31) {
                    var15 = param0.field_B[var11 + 32];
                    var16 = 16711935 & var15;
                    var13 = (16 - var10) * var13 + var16 * var10;
                    var17 = var15 & 65280;
                    var14 = (-var10 + 16) * var14 + var17 * var10;
                    var13 = (267390970 & var13) >> 4;
                    var14 = 65280 & var14 >> 4;
                  }
                }
                if (decompiledFrameRemainder0) {
                  var15Lifetime1 = var3 * 64 + var4;
                  var22.field_B[var15Lifetime1] = ClientSoundAndTextSupport.bitwiseOr(var14, var13);
                }
              }
            }
          }
          if (param1 != -105) {
            field_Hb = -114;
          }
          var22.field_A = 17;
          stackIn_39_0 = var22;
          return stackIn_39_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_42_0 = var2;
          stackIn_42_1 = new StringBuilder().append("g.D(");
          if (param0 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearRaiderArtworkStatics(int param0) {
        field_Jb = null;
        field_Kb = null;
        field_Gb = null;
        field_Lb = null;
        if (param0 > -4) {
          java.awt.Canvas var2 = (java.awt.Canvas) null;
          RaidPresentationResources.drawStartupLoadingScreen((java.awt.Canvas) null, -103);
        }
        field_Ib = null;
    }

    final static void drawStartupLoadingScreen(java.awt.Canvas param0, int param1) {
        try {
          if (11 == AccountNameAvailabilityValidator.field_n) {
            ClientOverlayActionSupport.checkLegacyClientGuard(113);
          }
          if (param1 != 18131) {
            field_Hb = -115;
          }
          ProgressLookupRequest.drawLoadingProgressDialog(IsometricDungeonViewport.field_e, RaiderTypeImageButton.field_O, -2958, SoundCache.field_e);
          LayeredWidgetTreeNode.drawRasterToCanvas(0, -102, param0, 0);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "g.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private RaidPresentationResources() throws Throwable {
        super(0L, (WidgetTreeNode) null);
        throw new Error();
    }

    final static String getSaveResultsPrompt(boolean param0, boolean param1, byte param2, boolean param3) {
        int var4 = 0;
        if (param3) {
          var4 += 4;
        }
        if (param1) {
          var4 += 2;
        }
        if (param2 > -104) {
          return (String) null;
        }
        if (param0) {
          var4++;
        }
        return TextLinkRenderer.field_c[var4];
    }

    final static void writeAchievementSubmissionPacket(int param0, AchievementSubmission param1, byte param2) {
        CipherPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = DungeonRoomType.field_B;
          var5.writeCipheredByte((byte) -118, param0);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(6, 1);
          var5.writeByte(6, param1.field_q);
          var5.writeByte(6, param1.field_t);
          var5.writeInt((byte) 63, param1.field_r);
          var5.writeInt((byte) 63, param1.field_l);
          if (param2 != 50) {
            field_Ib = (RgbSprite) null;
          }
          var5.writeInt((byte) 63, param1.field_s);
          var5.writeInt((byte) 63, param1.field_i);
          var5.appendCrc32((byte) -106, var4);
          var5.backpatchByteLength(var5.position - var4, -1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "g.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_Jb = "(Ready)";
        field_Kb = "Rabid Wolf";
    }
}
