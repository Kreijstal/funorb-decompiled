/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientClockAndInterfaceSupport {
    static boolean field_e;
    static GameKeyHandler field_d;
    static FrameTimer field_b;
    static boolean[][] field_c;
    static String field_a;

    final static void tintGrayscalePaletteEntries(IndexedSprite param0, boolean param1, int param2) {
        int var11 = 0;
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var12 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var12 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1) {
            return;
          }
          var3_int = param0.field_l.length;
          for (var11 = 0; var11 < var3_int; var11++) {
            var4 = param0.field_l[var11];
            var6 = (65280 & var4) >> 8;
            var5 = 255 & var4 >> 16;
            var7 = var4 & 255;
            var8 = (param2 & 16711680) >> 16;
            var10 = 255 & param2;
            var9 = (param2 & 65280) >> 8;
            if (var6 - var5 == 0 &&
              0 == var7 - var5) {
              param0.field_l[var11] = (var7 * var10 >> 8) + ((var8 * var5 >> 8 << 16) + (var9 * var6 >> 8 << 8));
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("hl.D(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void initializeFixedPointReciprocals(byte param0) {
        int var7 = 0;
        double var1_double = 0.0;
        double var3 = 0.0;
        double var5 = 0.0;
        int var8 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          var1_double = 65536.0;
          ResourceArchive.field_j = new int[1025];
          if (param0 != 50) {
            field_c = (boolean[][]) null;
          }
          for (var7 = 1; var7 <= 1024; var7++) {
            var3 = (double)var7;
            var5 = var1_double / var3;
            ResourceArchive.field_j[var7] = (int)var5;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "hl.B(" + param0 + ')');
        }
    }

    final static void writeAppletSettingsCookie(int param0, java.applet.Applet param1, String param2) {
        try {
          String var6 = null;
          String var5 = null;
          String var4 = null;
          String var7 = null;
          String var5Lifetime1;
          String var5Lifetime2;
          String var5Lifetime3;
          String var5Lifetime4;
          String var5Lifetime5;
          String var5Lifetime6;
          try {
            TowerProjectionSetup.field_g = param2;
            try {
              var6 = param1.getParameter("cookieprefix");
              var5 = var6;
              var5Lifetime1 = var6;
              var4 = param1.getParameter("cookiehost");
              var5Lifetime2 = var4;
              var5Lifetime3 = var4;
              if (param0 < 104) {
                ClientClockAndInterfaceSupport.sortAndLimitRankingRows((byte) -50, -58);
              }
              var7 = var6 + "settings=" + param2 + "; version=1; path=/; domain=" + var4;
              var5Lifetime4 = var7;
              var5Lifetime5 = var7;
              if (param2.length() != 0) {
                var5Lifetime6 = var7 + "; Expires=" + WhirlpoolHasher.formatCookieExpiryDate(ClientTimingAndPlayback.correctedCurrentTimeMillis(256) + 94608000000L, (byte) -8) + "; Max-Age=" + 94608000L;
              } else {
                var5Lifetime6 = var7 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              }
              JavaScriptBridge.evaluate(param1, "document.cookie=\"" + var5Lifetime6 + "\"", (byte) 1);
            } catch (Throwable throwable) {
            }
            OverlayLayoutState.updatePageLinks(param1, -1);
          } catch (RuntimeException runtimeException) {
            throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "hl.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_c = (boolean[][]) null;
        field_b = null;
        field_a = null;
        if (param0 != -106) {
          field_a = (String) null;
        }
    }

    final static void sortAndLimitRankingRows(byte param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          RankingAndTowerRenderState.sortRankingRowIndices(true, true, TextHotspotBounds.field_q, 0, ClientTimingAndPlayback.field_d, param1, PcmOutputWorker.field_c);
          var2_int = 0;
          if (param0 != -44) {
            ClientClockAndInterfaceSupport.initializeFixedPointReciprocals((byte) 99);
          }
          while (var2_int < PcmOutputWorker.field_c) {
            AlphaWidgetContainer.field_G[param1 + var2_int] = var2_int;
            var2_int++;
          }
          RankingAndTowerRenderState.sortRankingRowIndices(false, true, ResizableModalDialog.field_Z, param1, GameProgressAndPlayerNameSupport.field_e, param1 + param1, param1 + PcmOutputWorker.field_c);
          if (PcmOutputWorker.field_c > param1) {
            PcmOutputWorker.field_c = param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "hl.C(" + param0 + ',' + param1 + ')');
        }
    }

    final static void completeAccountCreationRequest(int param0, int param1, String[] param2, String param3) {
        int var5 = 0;
        IndexedSprite var6 = null;
        int stackIn_10_0 = 0;
        boolean stackIn_11_1 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          WidgetStyleLayer.field_a = AchievementAndSavedProgressSupport.field_b;
          if (param0 != 0) {
            var6 = (IndexedSprite) null;
            ClientClockAndInterfaceSupport.tintGrayscalePaletteEntries((IndexedSprite) null, true, -103);
          }
          if (255 == param1) {
            stackIn_10_0 = -114;
            stackIn_11_1 = !(13 <= GameConnectionState.field_f);
            GameScreen.field_h = MenuAndAccountSupport.createAccountSuccessResult(stackIn_10_0, stackIn_11_1);
          } else {
            if (param1 >= 100 &&
              param1 <= 105) {
              GameScreen.field_h = DropTargetWidgetContainer.createAccountSuggestionsResult(param2, param0 - 1);
              return;
            }
            GameScreen.field_h = AchievementAndSoundSupport.createAccountErrorResult((byte) 81, param3, param1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("hl.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final static void writeUpdateServerHandshake(PacketBuffer param0, int param1, int param2, int param3, int param4) {
        try {
          param0.writeByte(param1, (byte) 122);
          param0.writeShort(17, (byte) 106);
          param0.writeShort(param3, (byte) 106);
          param0.writeShort(param4, (byte) 106);
          param0.writeByte(param2, (byte) 122);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "hl.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void configureOverlayFonts(BitmapFont param0, BitmapFont param1, int param2, int param3) {
        try {
          int var4_int = -83 % ((param2 + 5) / 60);
          TourAndOverlayState.field_c = param1;
          BenefitsAndVictoryAssets.field_c = param0;
          AccountAndRankingSupport.field_b = param3;
          OverlayLayoutState.setOverlayCenter(SoftwareRasterizer.width / 2, SoftwareRasterizer.height / 2, (byte) -128);
          InterfaceAndGamePacketState.configureOverlayFontMetrics((byte) -48, param0.field_t + param0.field_K, param0.field_t, param1.field_K + param1.field_t, param1.field_t);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "hl.F(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_e = false;
        field_c = new boolean[][]{new boolean[]{true, true, true}, new boolean[]{true, false, true}, new boolean[]{false, true, false}, new boolean[]{true, true, true}};
        field_d = new GameKeyHandler();
        field_a = "Next";
    }
}
