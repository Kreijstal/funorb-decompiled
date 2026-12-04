/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ClientErrorReporter {
    static String field_a;
    static LoginMethodToken field_c;
    static SpatialSoundEffect field_b;
    static int[] field_d;

    final static void reportClientError(Throwable param0, String param1, int param2) {
        try {
          PlatformTaskDispatcher stackIn_11_0;
          int stackIn_11_1;
          java.net.URL stackIn_11_2;
          java.net.URL stackIn_11_3;
          java.net.URL stackIn_11_4;
          StringBuilder stackIn_11_5;
          java.net.URL stackIn_12_2;
          java.net.URL stackIn_12_3;
          String stackIn_12_6;
          Throwable decompiledCaughtException = null;
          String var3 = null;
          Exception var3_ref = null;
          PlatformTask var4 = null;
          DataInputStream var5 = null;
          int var6 = 0;
          String var7 = null;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          var6 = CrazyCrystals.field_B;
          try {
            var3 = "";
            if (param0 != null) {
              var3 = MatchingFieldValidator.formatCompactExceptionTrace((byte) -117, param0);
            }
            if (param1 != null) {
              if (param0 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param1;
            }
            FallingTileEntity.printClientError(var3, param2 - 21861);
            var7 = AchievementSubmission.replaceLiteralText("%3a", param2 - 21862, var3, ":");
            var8 = AchievementSubmission.replaceLiteralText("%40", 0, var7, "@");
            var9 = AchievementSubmission.replaceLiteralText("%26", 0, var8, "&");
            var10 = AchievementSubmission.replaceLiteralText("%23", 0, var9, "#");
            if (WallTile.field_w == null) {
              return;
            }
            stackIn_11_0 = SpiderTallyStep.field_g;
            stackIn_11_1 = param2 ^ 21859;
            stackIn_11_2 = null;
            stackIn_11_3 = null;
            stackIn_11_4 = WallTile.field_w.getCodeBase();
            stackIn_11_5 = new StringBuilder().append("clienterror.ws?c=").append(AccountErrorAndReportState.field_e).append("&u=");
            if (SoundCache.field_f != null) {
              stackIn_12_2 = null;
              stackIn_12_3 = null;
              stackIn_12_6 = SoundCache.field_f;
            } else {
              stackIn_12_2 = null;
              stackIn_12_3 = null;
              stackIn_12_6 = "" + IndexedSpriteState.field_h;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_11_0).requestUrlStream(stackIn_11_1, new java.net.URL(stackIn_11_4, ((StringBuilder) (Object) stackIn_11_5).append(stackIn_12_6).append("&v1=").append(PlatformTaskDispatcher.field_e).append("&v2=").append(PlatformTaskDispatcher.field_m).append("&e=").append(var10).toString()));
            while (var4.status == 0) {
              SpiderClearingBonus.sleepMillis(true, 1L);
            }
            if (param2 != 21862) {
              return;
            }
            if (var4.status == 1) {
              var5 = (DataInputStream) (var4.result);
              var5.read();
              var5.close();
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void drawNoticeRows(byte param0) {
        int var3 = 0;
        int stackIn_18_0 = 0;
        int stackIn_21_0 = 0;
        String stackIn_26_0 = null;
        String stackIn_33_0 = null;
        int stackIn_38_0 = 0;
        boolean stackIn_39_1 = false;
        NineSliceFrame stackIn_44_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        long var3_long = 0L;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        NineSliceFrame var9 = null;
        int var10 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        var10 = CrazyCrystals.field_B;
        try {
          var1_int = SpiderWebTile.field_n;
          var2 = 0;
          if (2 == SpatialSoundEffect.field_g) {
            var3_long = -RasterClipSnapshot.field_d + ClientClockSupport.correctedCurrentTimeMillis((byte) 122);
            var2 = (int)((-var3_long + 10999L) / 1000L);
            if (0 > var2) {
              var2 = 0;
            }
          }
          if (param0 > -41) {
            return;
          }
          for (var3 = 0; SessionMenuAndScoreState.field_i.length > var3; var3++) {
            var4 = ClientContextException.field_b[var3];
            if (0 > var4) {
              var5 = KeyboardFrameStateSupport.field_e;
            } else {
              if (var4 == DefaultTextWidgetRenderer.field_l.field_c) {
                var5 = PasswordValidator.field_i;
              } else {
                var5 = SpriteGeometry.field_s;
              }
            }
            var6 = SessionMenuAndScoreState.field_i[var3];
            if (SpatialSoundEffect.field_g == 2 &&
              var2 == 1) {
              if (OffsetEntityTile.field_r.length <= ClientSessionPacketSupport.field_a.length) {
                stackIn_18_0 = ClientSessionPacketSupport.field_a.length;
              } else {
                stackIn_18_0 = OffsetEntityTile.field_r.length;
              }
              var7 = stackIn_18_0;
              if (ClientClockSupport.field_c.length >= NameCheckAndPixelEffects.field_a.length) {
                stackIn_21_0 = ClientClockSupport.field_c.length;
              } else {
                stackIn_21_0 = NameCheckAndPixelEffects.field_a.length;
              }
              var8 = stackIn_21_0;
              if (var3 >= 6 &&
                var3 < 6 + var7) {
                if (ClientSessionPacketSupport.field_a.length + (var3 - 6 - var7) >= 0) {
                  stackIn_26_0 = ClientSessionPacketSupport.field_a[var3 - 6 + ClientSessionPacketSupport.field_a.length - var7];
                } else {
                  stackIn_26_0 = "";
                }
                var6 = stackIn_26_0;
              }
              if (var3 >= 7 + var7 &&
                var8 + (var7 + 7) > var3) {
                if (ClientClockSupport.field_c.length <= -var7 + (-7 + var3)) {
                  stackIn_33_0 = "";
                } else {
                  stackIn_33_0 = ClientClockSupport.field_c[-var7 - 7 + var3];
                }
                var6 = stackIn_33_0;
              }
            }
            if (var4 == -2) {
              var6 = Integer.toString(var2);
            }
            stackIn_38_0 = 102;
            stackIn_39_1 = !(var4 < 0);
            var7Lifetime1 = ArchiveLoadingProgress.measureSelectedFontTextWidthWithIntGuard(stackIn_38_0, stackIn_39_1, var6);
            var8Lifetime1 = ViewportSizingController.field_b - (var7Lifetime1 >> 1);
            if (var4 >= 0) {
              if (DefaultTextWidgetRenderer.field_l.field_c == var4) {
                stackIn_44_0 = SpiderAttackPlayerAnimation.field_k;
              } else {
                stackIn_44_0 = ScoreModifierCountStep.field_h;
              }
              var9 = stackIn_44_0;
              var1_int = var1_int + MouseInputHandler.field_a;
              if (var9 != null) {
                var9.drawFrame(-LoadingScreenState.field_d + var8Lifetime1, 2, var1_int, (SoundCache.field_c << 1) + BouncyBall.field_w, var7Lifetime1 + (LoadingScreenState.field_d << 1));
              }
              var1_int = var1_int + SoundCache.field_c;
            }
            if (var4 < 0) {
              SurvivalBonus.field_m.drawString(var6, var8Lifetime1, CampaignKeyRequest.field_g + var1_int, var5, -1);
              var1_int = var1_int + ValidationStatusWidget.field_O;
            } else {
              BouncyBall.field_F.drawString(var6, var8Lifetime1, var1_int + CampaignLevel.field_h, var5, -1);
              var1_int = var1_int + (MouseInputHandler.field_a + SoundCache.field_c + BouncyBall.field_w);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "wp.A(" + param0 + ')');
        }
    }

    final static boolean containsTextOrReverse(String param0, int param1, String param2) {
        String var3 = null;
        boolean stackIn_12_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = InteractiveWidget.reverseString(param2, 0);
          if (param0.indexOf(param2) != param1) {
            return true;
          }
          if (param0.indexOf(var3) != -1) {
            return true;
          }
          stackIn_12_0 = (param0.startsWith(param2)) || (param0.startsWith(var3)) || (param0.endsWith(param2)) || (param0.endsWith(var3));
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("wp.D(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 < -78) {
          field_c = null;
          field_d = null;
          field_b = null;
          field_a = null;
          return;
        }
        field_d = (int[]) null;
        field_c = null;
        field_d = null;
        field_b = null;
        field_a = null;
    }

    static {
        field_a = "Please wait...";
        field_c = new LoginMethodToken("usename");
    }
}
