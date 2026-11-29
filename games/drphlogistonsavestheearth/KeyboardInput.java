/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardInput implements java.awt.event.KeyListener, java.awt.event.FocusListener {
    static int field_a;
    static String field_b;

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        try {
          if (KeyboardAndHudState.field_c != null) {
            ValidationStatusIcon.field_O = -1;
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "fe.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void keyTyped(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        int var3 = 0;
        try {
          if (null != KeyboardAndHudState.field_c) {
            var2_int = param0.getKeyChar();
            if (var2_int != 0 &&
              65535 != var2_int &&
              ProxySocketConnector.isSupportedCp1252KeyCharacter((char) var2_int, 8192)) {
              var3 = 1 + DirectByteStorage.field_j & 127;
              if (var3 != RankingAndProgressState.field_g) {
                QuickChatPhraseRepository.field_f[DirectByteStorage.field_j] = -1;
                AwtRasterBuffer.field_a[DirectByteStorage.field_j] = (char)var2_int;
                DirectByteStorage.field_j = var3;
              }
            }
          }
          param0.consume();
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "fe.keyTyped(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        if (param0 <= 116) {
          field_a = 14;
          field_b = null;
          return;
        }
        field_b = null;
    }

    public final synchronized void keyPressed(java.awt.event.KeyEvent param0) {
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var3Lifetime1;
        try {
          if (null == KeyboardAndHudState.field_c) {
            return;
          }
          ClientInputAndLoginState.field_c = 0;
          var2_int = param0.getKeyCode();
          if (var2_int >= 0 &&
            DisplayNameValidation.field_d.length > var2_int) {
            var2_int = DisplayNameValidation.field_d[var2_int];
            if ((var2_int & 128) != 0) {
              var2_int = -1;
            }
          } else {
            var2_int = -1;
          }
          if (ValidationStatusIcon.field_O >= 0 &&
            var2_int >= 0) {
            ProxyAuthenticationRequiredException.field_f[ValidationStatusIcon.field_O] = var2_int;
            ValidationStatusIcon.field_O = 127 & ValidationStatusIcon.field_O + 1;
            if (RankingQuery.field_l == ValidationStatusIcon.field_O) {
              ValidationStatusIcon.field_O = -1;
            }
          }
          if (var2_int >= 0) {
            var3 = 127 & DirectByteStorage.field_j + 1;
            if (RankingAndProgressState.field_g != var3) {
              QuickChatPhraseRepository.field_f[DirectByteStorage.field_j] = var2_int;
              AwtRasterBuffer.field_a[DirectByteStorage.field_j] = (char)0;
              DirectByteStorage.field_j = var3;
            }
          }
          var3Lifetime1 = param0.getModifiers();
          if ((10 & var3Lifetime1) != 0) {
            param0.consume();
            return;
          }
          if (var2_int == 85) {
            param0.consume();
            return;
          }
          if (var2_int != 10) {
            return;
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_28_0 = var2;
          stackIn_28_1 = new StringBuilder().append("fe.keyPressed(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final synchronized void keyReleased(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != KeyboardAndHudState.field_c) {
            ClientInputAndLoginState.field_c = 0;
            var2_int = param0.getKeyCode();
            if (var2_int >= 0 &&
              DisplayNameValidation.field_d.length > var2_int) {
              var2_int = DisplayNameValidation.field_d[var2_int] & -129;
            } else {
              var2_int = -1;
            }
            if (ValidationStatusIcon.field_O >= 0 &&
              var2_int >= 0) {
              ProxyAuthenticationRequiredException.field_f[ValidationStatusIcon.field_O] = ~var2_int;
              ValidationStatusIcon.field_O = ValidationStatusIcon.field_O + 1 & 127;
              if (RankingQuery.field_l == ValidationStatusIcon.field_O) {
                ValidationStatusIcon.field_O = -1;
              }
            }
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("fe.keyReleased(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
        field_b = "Return to game";
    }
}
