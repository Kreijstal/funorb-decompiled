/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingAchievementNotice extends IntrusiveNode {
    static DefaultTextWidgetRenderer field_i;
    static String field_m;
    static IntrusiveDeque field_j;
    static boolean field_n;
    int field_h;
    static FullscreenAndScoreMenuState field_l;
    static int field_k;

    final static String joinTextRange(int param0, int param1, int param2, CharSequence[] param3) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        String stackIn_4_0 = null;
        String stackIn_9_0 = null;
        String stackIn_11_0 = null;
        String stackIn_27_0 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        CharSequence var4 = null;
        int var4_int = 0;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var6_int = 0;
        StringBuilder var6 = null;
        int var7 = 0;
        CharSequence var8 = null;
        int var9 = 0;
        int var10 = 0;
        CharSequence var11 = null;
        CharSequence var12 = null;
        CharSequence var13 = null;
        CharSequence var8Lifetime1;
        int var7Lifetime1;
        var9 = SolKnight.field_L ? 1 : 0;
        try {
          if (param2 == 0) {
            stackIn_4_0 = "";
            return stackIn_4_0;
          }
          if (param2 == 1) {
            var11 = param3[param1];
            var4 = var11;
            if (var4 != null) {
              stackIn_11_0 = var11.toString();
              return stackIn_11_0;
            }
            stackIn_9_0 = "null";
            return stackIn_9_0;
          }
          var4_int = param2 + param1;
          var5 = 0;
          var6_int = -127 % ((-30 - param0) / 60);
          for (var7 = param1; var4_int > var7; var7++) {
            var12 = param3[var7];
            var8 = var12;
            if (var8 == null) {
              var5 += 4;
            } else {
              var5 = var5 + var12.length();
            }
          }
          var6 = new StringBuilder(var5);
          var10 = param1;
          var7Lifetime1 = var10;
          while (var4_int > var10) {
            var13 = param3[var10];
            var8Lifetime1 = var13;
            if (var8Lifetime1 == null) {
              discarded$0 = var6.append("null");
            } else {
              discarded$1 = var6.append(var13);
            }
            var10++;
          }
          stackIn_27_0 = var6.toString();
          return stackIn_27_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_30_0 = var4_ref;
          stackIn_30_1 = new StringBuilder().append("la.F(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    final static void updateBrowserNavigationLinks(java.applet.Applet param0, boolean param1) {
        try {
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          RuntimeException var2_ref = null;
          String var3 = null;
          java.net.URL var4 = null;
          try {
            try {
              var4 = param0.getCodeBase();
              var3 = AppletSessionAndPoolState.applySessionOverridesToUrl(127, var4, param0).getFile();
              JavaScriptBridge.callWithArguments(-4476, param0, "updatelinks", new Object[]{"home", var3 + "home.ws"});
              JavaScriptBridge.callWithArguments(-4476, param0, "updatelinks", new Object[]{"gamelist", var3 + "togamelist.ws"});
              JavaScriptBridge.callWithArguments(-4476, param0, "updatelinks", new Object[]{"serverlist", var3 + "toserverlist.ws"});
              JavaScriptBridge.callWithArguments(-4476, param0, "updatelinks", new Object[]{"options", var3 + "options.ws"});
              JavaScriptBridge.callWithArguments(-4476, param0, "updatelinks", new Object[]{"terms", var3 + "terms.ws"});
              if (!param1) {
                return;
              }
              JavaScriptBridge.callWithArguments(-4476, param0, "updatelinks", new Object[]{"privacy", var3 + "privacy.ws"});
              return;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = decompiledCaughtException;
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref;
            stackIn_8_1 = new StringBuilder().append("la.G(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void drawOverlayFrameAndLabels(int param0) {
        int var1 = SpriteBackedWidgetStyle.getOverlayContentWidth((byte) -37);
        int var2 = AlternateUsernameLoginCredentials.getPopupMenuHeight((byte) -76);
        LevelResultsAndNameSuggestionResources.field_c.drawSpriteFrame(false, var1 + (FrameHistoryAndPlayfieldResources.field_b << 1), -GameAssetsAndFrameTimerState.field_b + DropTargetWidgetContainer.field_J, (GameAssetsAndFrameTimerState.field_b << 1) + var2, ValidationStatusWidget.field_ab - FrameHistoryAndPlayfieldResources.field_b);
        MidiNoteMask.drawOverlayOptionsAndCountdown(-4537);
        if (param0 >= 14) {
          return;
        }
        java.applet.Applet var3 = (java.applet.Applet) null;
        PendingAchievementNotice.updateBrowserNavigationLinks((java.applet.Applet) null, false);
    }

    final static void drawStartupProgressBar(int param0, java.awt.Color param1, int param2, boolean param3, String param4) {
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var5 = null;
        RuntimeException var5_ref = null;
        Exception var6 = null;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        java.awt.Graphics var10 = null;
        java.awt.Graphics var11 = null;
        try {
          try {
            var10 = EmailFormatValidator.field_q.getGraphics();
            if (AccountValidationResult.field_f == null) {
              AccountValidationResult.field_f = new java.awt.Font("Helvetica", 1, 13);
            }
            if (param3) {
              var10.setColor(java.awt.Color.black);
              var10.fillRect(0, 0, DualLinkNode.field_h, BitCountAndViewportState.field_d);
            }
            if (param1 == null) {
              param1 = new java.awt.Color(140, 17, 17);
            }
            try {
              if (UiWidget.field_r == null) {
                UiWidget.field_r = EmailFormatValidator.field_q.createImage(304, 34);
              }
              var11 = UiWidget.field_r.getGraphics();
              var11.setColor(param1);
              var11.drawRect(0, 0, 303, 33);
              var11.fillRect(2, 2, param0 * 3, 30);
              var11.setColor(java.awt.Color.black);
              var11.drawRect(1, 1, 301, 31);
              if (param2 <= 12) {
                var9 = (String) null;
                PendingAchievementNotice.drawStartupProgressBar(-68, (java.awt.Color) null, 81, true, (String) null);
              }
              var11.fillRect(2 + 3 * param0, 2, 300 - param0 * 3, 30);
              var11.setFont(AccountValidationResult.field_f);
              var11.setColor(java.awt.Color.white);
              var11.drawString(param4, (304 - param4.length() * 6) / 2, 22);
              var10.drawImage(UiWidget.field_r, DualLinkNode.field_h / 2 - 152, -18 + BitCountAndViewportState.field_d / 2, (java.awt.image.ImageObserver) null);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = (Exception) (Object) decompiledCaughtException;
              var7 = DualLinkNode.field_h / 2 - 152;
              var8 = -18 + BitCountAndViewportState.field_d / 2;
              var10.setColor(param1);
              var10.drawRect(var7, var8, 303, 33);
              var10.fillRect(var7 + 2, var8 + 2, 3 * param0, 30);
              var10.setColor(java.awt.Color.black);
              var10.drawRect(var7 + 1, var8 + 1, 301, 31);
              var10.fillRect(var7 + 2 + param0 * 3, var8 + 2, -(3 * param0) + 300, 30);
              var10.setFont(AccountValidationResult.field_f);
              var10.setColor(java.awt.Color.white);
              var10.drawString(param4, var7 + (304 - 6 * param4.length()) / 2, 22 + var8);
            }
            if (null == QuickChatPhraseDefinition.field_o) {
              return;
            }
            var10.setFont(AccountValidationResult.field_f);
            var10.setColor(java.awt.Color.white);
            var10.drawString(QuickChatPhraseDefinition.field_o, DualLinkNode.field_h / 2 - QuickChatPhraseDefinition.field_o.length() * 6 / 2, -26 + BitCountAndViewportState.field_d / 2);
            return;
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5 = (Exception) (Object) decompiledCaughtException;
            EmailFormatValidator.field_q.repaint();
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_22_0 = var5_ref;
          stackIn_22_1 = new StringBuilder().append("la.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    final static void writeAchievementSubmission(int param0, int param1, PendingAchievementSubmission param2) {
        BitPacketBuffer var5 = OutgoingPacketAndAccountPromptState.field_c;
        var5.writeCipheredByte(param1, -2147483648);
        var5.position = var5.position + 1;
        int var4 = var5.position;
        var5.writeByte(20, 1);
        var5.writeByte(31, param2.field_n);
        var5.writeByte(param0 ^ -104, param2.field_j);
        var5.writeInt(param2.field_q, false);
        var5.writeInt(param2.field_h, false);
        if (param0 != 0) {
          return;
        }
        try {
          var5.writeInt(param2.field_o, false);
          var5.writeInt(param2.field_l, false);
          var5.appendCrc32(true, var4);
          var5.backpatchByteLength(1, -var4 + var5.position);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "la.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        field_j = null;
        field_i = null;
        if (param0 == 74) {
          field_m = null;
          field_l = null;
          return;
        }
        field_k = 85;
        field_m = null;
        field_l = null;
    }

    PendingAchievementNotice(int param0) {
        this.field_h = param0;
    }

    final static void configureMenuTheme(int param0, int param1, int param2, int param3, BitmapFont param4, ThreePieceFrameSprites param5, int param6, int param7, int param8, int param9, int param10, int param11, BitmapFont param12, int param13, int param14, int param15, ThreePieceFrameSprites param16, int param17, ThreePieceFrameSprites param18, int param19, int param20) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        try {
          DialogMessagePane.configureMenuFontMetrics(param14, (byte) 127, param12, param4);
          FrameTimer.configureOverlayFontMetrics(param17, param10, (byte) 106, param19, param0);
          ProxySocketConnector.setOverlayCenter(param1, param3, -102);
          SocketConnector.configureOverlayFrames(param18, param8, param20, param6, (byte) 117, param5);
          if (param11 > -89) {
            return;
          }
          ClientRequestAndFrameState.configureMenuFrameLayout(5292, param13, param7, param16);
          DisplayNameSelectionPanel.setOverlayControlColors(param15, param9, false, param2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_6_0 = var21;
          stackIn_6_1 = new StringBuilder().append("la.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param5 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',');
          if (param16 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param17).append(',');
          if (param18 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param19).append(',').append(param20).append(')').toString());
        }
    }

    static {
        field_j = null;
        field_m = "This password contains your Player Name, and would be easy to guess";
        field_k = 256;
        field_l = new FullscreenAndScoreMenuState(15, 0, 1, 0);
    }
}
