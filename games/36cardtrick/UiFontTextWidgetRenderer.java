/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class UiFontTextWidgetRenderer extends OutlinedTextWidgetRenderer {
    static int field_u;
    static String field_t;

    final static void exitFullscreenFrame(boolean param0, PlatformTaskDispatcher param1, java.awt.Frame param2) {
        PlatformTask var3 = null;
        int var4 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var4 = Main.field_T;
        try {
          while (true) {
            var3 = param1.requestFullscreenExit((byte) -39, param2);
            while (var3.status == 0) {
              BoundedRandomAccessFile.sleepMillis((byte) -114, 10L);
            }
            if (var3.status != 1) {
              BoundedRandomAccessFile.sleepMillis((byte) -90, 100L);
              continue;
            }
            break;
          }
          param2.setVisible(param0);
          param2.dispose();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("rl.FA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private UiFontTextWidgetRenderer(BitmapFont param0, int param1) {
        super(param0, param1);
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    UiFontTextWidgetRenderer(int param0) {
        this(ModalDialogHost.field_C, param0);
    }

    public static void clearRendererStaticText(byte param0) {
        if (param0 > -65) {
          ContactListEntry var2 = (ContactListEntry) null;
          UiFontTextWidgetRenderer.isContactSortedBefore((byte) -120, (ContactListEntry) null, (ContactListEntry) null);
        }
        field_t = null;
    }

    final static String joinTextRange(CharSequence[] param0, int param1, int param2, boolean param3) {
        int var6_int = 0;
        int var7 = 0;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        CharSequence var4 = null;
        int var4_int = 0;
        RuntimeException var4_ref = null;
        int var5 = 0;
        StringBuilder var6 = null;
        CharSequence var7_ref_CharSequence = null;
        CharSequence var8 = null;
        int var9 = 0;
        CharSequence var10 = null;
        String stackIn_3_0 = null;
        String stackIn_8_0 = null;
        String stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = Main.field_T;
        try {
          if (0 == param2) {
            stackIn_3_0 = "";
            return stackIn_3_0;
          }
          if (param2 == 1) {
            var10 = param0[param1];
            var4 = var10;
            if (var4 != null) {
              return var10.toString();
            }
            stackIn_8_0 = "null";
            return stackIn_8_0;
          }
          var4_int = param1 + param2;
          var5 = 0;
          if (!param3) {
            field_u = -12;
          }
          for (var6_int = param1; var6_int < var4_int; var6_int++) {
            var7_ref_CharSequence = param0[var6_int];
            if (var7_ref_CharSequence == null) {
              var5 += 4;
            } else {
              var5 = var5 + var7_ref_CharSequence.length();
            }
          }
          var6 = new StringBuilder(var5);
          for (var7 = param1; var7 < var4_int; var7++) {
            var8 = param0[var7];
            if (var8 != null) {
              discarded$3 = var6.append(var8);
            } else {
              discarded$4 = var6.append("null");
            }
          }
          stackIn_24_0 = var6.toString();
          return stackIn_24_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_27_0 = var4_ref;
          stackIn_27_1 = new StringBuilder().append("rl.HA(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean isContactSortedBefore(byte param0, ContactListEntry param1, ContactListEntry param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Main.field_T;
        try {
          var3_int = -param1.field_eb + param2.field_eb;
          if (param0 <= 123) {
            field_u = -23;
          }
          if (ScoreRowDecoder.field_b != param2.field_cb) {
            if (param2.field_cb == null) {
              var3_int += 200;
            }
          } else {
            var3_int -= 200;
          }
          if (ScoreRowDecoder.field_b == param1.field_cb) {
            var3_int += 200;
          } else {
            if (param1.field_cb == null) {
              var3_int -= 200;
            }
          }
          return !(0 >= var3_int);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_17_0 = var3;
          stackIn_17_1 = new StringBuilder().append("rl.GA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final String resolveDisplayText(int param0, UiWidget param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 64 % ((-48 - param0) / 42);
          stackIn_1_0 = ByteArrayStore.repeatChar(4, param1.field_r.length(), '*');
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_4_0 = var3;
          stackIn_4_1 = new StringBuilder().append("rl.U(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final static void updateOverlayFrameBounds(boolean param0) {
        int var1 = ModalDialog.getPopupMenuWidth(-32749);
        if (param0) {
          field_u = -103;
        }
        int var2 = ValidatedTextField.getPopupMenuHeight((byte) -111);
        AchievementQueueAndOverlayResources.field_f.draw((byte) -115, RegistrationAgreementPane.field_E - AchievementSubmission.field_k, var2 + (AchievementSubmission.field_k << 1), GameConnectionState.field_i - ButtonSpritesAndOverlayState.field_d, var1 + (ButtonSpritesAndOverlayState.field_d << 1));
        KeyboardAndLeaderboardState.drawPopupMenuRows((byte) -100);
    }

    static {
        field_t = "Invalid password.";
        field_u = 0;
    }
}
