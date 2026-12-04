/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelLostEntrancePhase extends ResultScenePhase {
    static int field_h;
    private LevelLostScene field_f;
    static String field_e;
    static int field_g;

    final ResultScenePhase fastForwardPhase(byte param0) {
        if (param0 != -90) {
          return (ResultScenePhase) null;
        }
        return (ResultScenePhase) ((Object) new LevelLostExitPhase(this.field_f));
    }

    final static boolean hasStatsButtonMarker(java.applet.Applet param0, int param1) {
        try {
          int var5 = 0;
          String var2 = null;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          int var7 = 0;
          boolean stackIn_19_0 = false;
          RuntimeException stackIn_22_0 = null;
          StringBuilder stackIn_22_1 = null;
          String stackIn_23_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2_ref = null;
          RuntimeException var2_ref2 = null;
          var7 = CrazyCrystals.field_B;
          try {
            if (MidiPcmStream.field_P) {
              return true;
            }
            try {
              var2 = "tuhstatbut";
              var3 = (String) (JavaScriptBridge.callWithoutArguments(param0, "getcookies", 16));
              var4 = MenuControl.splitOnCharacter(var3, (byte) -76, ';');
              if (param1 > -39) {
                LevelLostEntrancePhase.decodeGameChatMessage(-13, true);
              }
              for (var5 = 0; var5 < var4.length; var5++) {
                var6 = var4[var5].indexOf('=');
                if (var6 >= 0 &&
                  var4[var5].substring(0, var6).trim().equals(var2)) {
                  return true;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
            }
            stackIn_19_0 = (null != param0.getParameter("tuhstatbut"));
            return stackIn_19_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_22_0 = var2_ref2;
            stackIn_22_1 = new StringBuilder().append("hl.D(");
            if (param0 == null) {
              stackIn_23_2 = "null";
            } else {
              stackIn_23_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final ResultScenePhase updatePhase(int param0) {
        GameLoginHandshake.field_b = GameLoginHandshake.field_b + 16;
        if (!(GameLoginHandshake.field_b >= 0)) {
          return (ResultScenePhase) (this);
        }
        if (param0 != -2) {
          this.field_f = (LevelLostScene) null;
        }
        GameLoginHandshake.field_b = 0;
        return (ResultScenePhase) ((Object) new DelayedGamePhase(30, new LevelLostExitPhase(this.field_f)));
    }

    final static GameChatMessage decodeGameChatMessage(int param0, boolean param1) {
        boolean stackIn_3_0 = false;
        int stackIn_9_0 = 0;
        int[] stackIn_24_0 = null;
        Throwable decompiledCaughtException = null;
        CipherPacketBuffer var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        java.applet.Applet var8 = null;
        CipherPacketBuffer var9 = null;
        QuickChatPhrase var10 = null;
        var7 = CrazyCrystals.field_B;
        var9 = ConfirmedEmailAvailabilityValidator.field_n;
        var2 = var9;
        var3 = var9.readUnsignedByte(255);
        FontAndLevelProgressSupport.field_b = var3 & 127;
        stackIn_3_0 = ((128 & var3) != 0);
        SingleChildWidgetContainer.field_u = stackIn_3_0;
        FullscreenFocusCanvas.field_b = var9.readUnsignedByte(255);
        KeyboardInputHandler.field_d = var9.readLong(true);
        if (FontAndLevelProgressSupport.field_b == 2) {
          ProgressMessageDialog.field_kb = var9.readUnsignedShort((byte) -7);
          AchievementSubmission.field_m = var9.readUnsignedMedium(false);
        } else {
          ProgressMessageDialog.field_kb = 0;
          AchievementSubmission.field_m = 0;
        }
        stackIn_9_0 = (var9.readUnsignedByte(255) != 1) ? 0 : 1;
        var4 = stackIn_9_0;
        InteractiveWidget.field_w = var9.readString(110);
        if (var4 == 0) {
          CipherPacketBuffer.field_s = InteractiveWidget.field_w;
        } else {
          CipherPacketBuffer.field_s = var9.readString(121);
        }
        if (param0 != 16) {
          var8 = (java.applet.Applet) null;
          LevelLostEntrancePhase.hasStatsButtonMarker((java.applet.Applet) null, 102);
        }
        if (FontAndLevelProgressSupport.field_b == 1) {
          var9.readUnsignedShort((byte) -7);
          var9.readString(111);
        } else {
          if (FontAndLevelProgressSupport.field_b == 4) {
            var9.readUnsignedShort((byte) -7);
            var9.readString(111);
          }
        }
        if (!param1) {
          PlayerTileAnimation.field_b = NanoFrameTimer.readHuffmanCompressedText(var9, 116, 80);
          WhirlpoolLookupTables.field_f = null;
        } else {
          var5 = var9.readUnsignedShort((byte) -7);
          try {
            var10 = SoundCache.field_g.getQuickChatPhraseDefinition(127, var5);
            PlayerTileAnimation.field_b = var10.formatPhrasePreview(60);
            if (CipherPacketBuffer.field_s.equals(SessionMenuAndScoreState.field_g)) {
              stackIn_24_0 = null;
            } else {
              stackIn_24_0 = var10.field_o;
            }
            WhirlpoolLookupTables.field_f = stackIn_24_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (Exception) (Object) decompiledCaughtException;
            ClientErrorReporter.reportClientError((Throwable) ((Object) var6), "CC1", 21862);
            PlayerTileAnimation.field_b = null;
            WhirlpoolLookupTables.field_f = null;
          }
        }
        return new GameChatMessage(param1);
    }

    public static void clearHoleTutorialText(int param0) {
        field_e = null;
        if (param0 != 25648) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          LevelLostEntrancePhase.hasStatsButtonMarker((java.applet.Applet) null, -82);
        }
    }

    LevelLostEntrancePhase(LevelLostScene param0) {
        try {
          this.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "hl.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = "This is a hole.<br><br>Watch out! You can fall<br>into holes - unless they<br>have been filled.";
        field_g = 0;
    }
}
