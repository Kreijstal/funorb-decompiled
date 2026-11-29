/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardAndLoginSupport {
    static Sprite field_e;
    static MouseInputHandler field_b;
    static String field_a;
    static String field_c;
    static byte[] field_d;

    public static void clearKeyboardAndLoginResources(byte param0) {
        if (param0 != -50) {
          ShortValueRequest var2 = (ShortValueRequest) null;
          KeyboardAndLoginSupport.writeShortValueRequest(-56, 39, (ShortValueRequest) null);
        }
        field_d = null;
        field_c = null;
        field_b = null;
        field_e = null;
        field_a = null;
    }

    final static void handleGameLoginResult(int param0, int param1, String param2) {
        int var3_int = 0;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          StatefulWidgetStyle.field_y = false;
          ClientClockAndInterfaceSupport.field_e = false;
          if (param0 != -1) {
            return;
          }
          if (null != IntrusiveNode.field_c) {
            if (!IntrusiveNode.field_c.field_K) {
              return;
            }
            var3_int = 1;
            if (param1 == 8) {
              param1 = 2;
              if (SavedGameLoadRequest.field_m) {
                param2 = ContentTransitionDialog.field_fb;
              } else {
                param2 = QuickChatFieldType.field_f;
              }
              MidiPcmStream.field_O.setAccountAndClearPassword(TextLayout.field_b, 10);
            }
            if (param1 == 10) {
              ContactEntry.showDisplayNameSelection((byte) -80);
              var3_int = 0;
            }
            if (var3_int != 0) {
              if (StatefulWidgetStyle.field_y) {
                param2 = ArchiveLoadRequirement.substituteIndexedPlaceholders(new String[]{param2}, 0, GameApplet.field_a);
              }
              if (HighscoreQuery.field_C) {
                param2 = StrongCacheEntry.field_z;
              }
              IntrusiveNode.field_c.showResult(true, param2, param1);
            }
            if (param1 != 256 &&
              param1 != 10 &&
              !SavedGameLoadRequest.field_m) {
              MidiPcmStream.field_O.clearCredentials(~param0);
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_27_0 = var3;
          stackIn_27_1 = new StringBuilder().append("te.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    final static void consumeKeyboardQueue(int param0) {
        Object var1 = null;
        int var2 = 0;
        int var4 = 0;
        Throwable decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          var1 = ClientClockAndInterfaceSupport.field_d;
          synchronized (var1) {
            DisplayMode.field_f = ConfirmedEmailAvailabilityValidator.field_n;
            if (param0 != -11) {
              KeyboardAndLoginSupport.consumeKeyboardQueue(-52);
            }
            MouseInputHandler.field_a = MouseInputHandler.field_a + 1;
            if (RichTextWidget.field_Q < 0) {
              for (var2 = 0; var2 < 112; var2++) {
                IntrusiveDequeCursor.field_c[var2] = false;
              }
              RichTextWidget.field_Q = AccountInputValue.field_a;
            } else {
              while (AccountInputValue.field_a != RichTextWidget.field_Q) {
                var2 = PcmOutputWorker.field_g[AccountInputValue.field_a];
                AccountInputValue.field_a = AccountInputValue.field_a + 1 & 127;
                if (0 <= var2) {
                  IntrusiveDequeCursor.field_c[var2] = true;
                  continue;
                }
                IntrusiveDequeCursor.field_c[~var2] = false;
              }
            }
            ConfirmedEmailAvailabilityValidator.field_n = ModalDialog.field_M;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1_ref), "te.B(" + param0 + ')');
        }
    }

    final static void writeShortValueRequest(int param0, int param1, ShortValueRequest param2) {
        IsaacPacketBuffer var3 = null;
        if (param1 != 9082) {
          return;
        }
        try {
          var3 = TooltipAndWidgetTheme.field_s;
          var3.writeCipheredOpcode(25, param0);
          var3.writeByte(param2.field_p, (byte) 122);
          var3.writeShort(param2.field_o, (byte) 106);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "te.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new MouseInputHandler();
        field_a = "Player names can be up to 12 letters, numbers and underscores";
        field_c = "Reload game";
    }
}
