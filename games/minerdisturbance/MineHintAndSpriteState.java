/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineHintAndSpriteState {
    static String field_d;
    static boolean field_c;
    static Sprite[] field_a;
    static IntrusiveDeque field_b;

    final static void queueMineHintIfEligible(boolean param0, int param1, int param2, int param3) {
        int var5;
        var5 = MinerDisturbance.field_ab;
        if (!MineHintHistory.field_b[param1][AchievementPopupEntry.field_o]) {
          return;
        }
        if (!param0) {
          return;
        }
        if (!ValidatedTextField.field_X[param1] &&
          ValidatedTextField.field_V &&
          BeveledFrameFactory.field_b &&
          !HintAndKeyboardSupport.hasSeenMineHint(param1, AchievementPopupEntry.field_o, (byte) 68)) {
          boolean decompiledFrameRemainder0 = true;
          if (0 <= param3 &&
            param2 >= 0 &&
            ToggleEndGameScreenAction.field_c > 0 &&
            ClientException.field_d > 0) {
            if ((-ToggleEndGameScreenAction.field_c + param3 >= 0 &&
              608 >= -ToggleEndGameScreenAction.field_c + param3) &&
              (decompiledFrameRemainder0 = (!(-ClientException.field_d + param2 >= 0) ||
              !(-ClientException.field_d + param2 <= 448)))) {
              return;
            }
            if (decompiledFrameRemainder0) {
              return;
            }
          }
          ValidatedTextField.field_X[param1] = true;
          if (!MineIntroAndHintSupport.field_a[param1]) {
            if (DebouncedFieldValidator.field_b.isEmpty((byte) 119) &&
              CacheValueEntry.hasSolidTileContact(0) &&
              MineHintTimingNode.field_u > 150) {
              DebouncedFieldValidator.field_b.addLast((byte) -93, new MineHintPopup(param1, param3, param2, false));
              AccountNameRules.suppressRelatedMineHints(param1, (byte) -59);
              MineHintTimingNode.field_u = 0;
            } else {
              ValidatedTextField.field_X[param1] = false;
            }
          } else {
            LoginCredentialKind.field_c.addLast((byte) -93, new MineHintPopup(param1, param3, param2, true));
            AccountNameRules.suppressRelatedMineHints(param1, (byte) -59);
          }
        }
    }

    public static void clearSavedDataQueueAndArtwork(boolean param0) {
        field_b = null;
        field_a = null;
        field_d = null;
        if (param0) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          MineHintAndSpriteState.readSavedAppletSettings((java.applet.Applet) null, false);
        }
    }

    final static void writeSavedDataPacket(SavedDataWriteRequest param0, int param1, int param2) {
        CipherPacketBuffer var6 = null;
        int var4 = 0;
        try {
          var6 = OutgoingGamePacketState.field_c;
          if (param2 >= -107) {
            java.applet.Applet var5 = (java.applet.Applet) null;
            MineHintAndSpriteState.readSavedAppletSettings((java.applet.Applet) null, false);
          }
          var6.writeCipheredByte((byte) -46, param1);
          var6.position = var6.position + 1;
          var4 = var6.position;
          var6.writeByte(1, 25564);
          if (null == param0.field_n) {
            var6.writeByte(0, 25564);
          } else {
            var6.writeByte(param0.field_n.length, 25564);
            var6.writeBytes(0, param0.field_n.length, true, param0.field_n);
          }
          var6.appendCrc32(74, var4);
          var6.position = var6.position - 4;
          param0.field_o = var6.readInt((byte) 51);
          var6.backpatchByteLength(-1, -var4 + var6.position);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ag.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static String readSavedAppletSettings(java.applet.Applet param0, boolean param1) {
        try {
          int var6 = 0;
          String var3 = null;
          String var4 = null;
          String[] var5 = null;
          int var7 = 0;
          int var8 = 0;
          String var9 = null;
          String stackIn_7_0 = null;
          String stackIn_14_0 = null;
          RuntimeException stackIn_17_0 = null;
          StringBuilder stackIn_17_1 = null;
          String stackIn_18_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          RuntimeException var2_ref = null;
          var8 = MinerDisturbance.field_ab;
          try {
            try {
              var9 = param0.getParameter("cookieprefix");
              var3 = var9 + "settings";
              var4 = (String) (JavaScriptBridge.callWithoutArguments((byte) 18, "getcookies", param0));
              var5 = ClientTextAndRasterSupport.splitOnCharacter(';', param1, var4);
              for (var6 = 0; var6 < var5.length; var6++) {
                var7 = var5[var6].indexOf('=');
                if (var7 >= 0 &&
                  var5[var6].substring(0, var7).trim().equals(var3)) {
                  stackIn_7_0 = var5[var6].substring(1 + var7).trim();
                  return stackIn_7_0;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = decompiledCaughtException;
            }
            if (null == MineMenuBackdrop.field_a) {
              return param0.getParameter("settings");
            }
            stackIn_14_0 = MineMenuBackdrop.field_a;
            return stackIn_14_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_17_0 = var2_ref;
            stackIn_17_1 = new StringBuilder().append("ag.A(");
            if (param0 == null) {
              stackIn_18_2 = "null";
            } else {
              stackIn_18_2 = "{...}";
            }
            throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_c = false;
        field_b = new IntrusiveDeque();
    }
}
