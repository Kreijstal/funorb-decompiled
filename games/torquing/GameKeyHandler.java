/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameKeyHandler implements java.awt.event.KeyListener, java.awt.event.FocusListener {
    static IndexedSprite[] field_a;
    static String field_b;
    static int[] field_d;
    static String field_c;

    public final void keyTyped(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        int var3 = 0;
        try {
          if (null != FrameTimer.field_b) {
            var2_int = param0.getKeyChar();
            if (0 != var2_int && var2_int != 65535 &&
              GuestPlayConfirmationForm.isSupportedCp1252KeyCharacter((byte) 32, (char) var2_int)) {
              var3 = 127 & 1 + IsaacCipher.field_d;
              if (IntrusiveNode.field_g != var3) {
                ContactCandidateSupport.field_c[IsaacCipher.field_d] = -1;
                LoginPanel.field_H[IsaacCipher.field_d] = (char)var2_int;
                IsaacCipher.field_d = var3;
              }
            }
          }
          param0.consume();
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "ml.keyTyped(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 > -3) {
          return;
        }
        field_d = null;
        field_c = null;
        field_a = null;
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (FrameTimer.field_b == null) {
            return;
          }
          MandelbrotTextureOperation.field_y = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ml.focusLost(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void keyPressed(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var3Lifetime1;
        try {
          if (FrameTimer.field_b == null) {
            return;
          }
          ConstantColorTextureOperation.field_w = 0;
          var2_int = param0.getKeyCode();
          if (0 <= var2_int &&
            var2_int < MenuScreenState.field_a.length) {
            var2_int = MenuScreenState.field_a[var2_int];
            if ((var2_int & 128) != 0) {
              var2_int = -1;
            }
          } else {
            var2_int = -1;
          }
          if (MandelbrotTextureOperation.field_y >= 0 &&
            var2_int >= 0) {
            BufferedSocket.field_i[MandelbrotTextureOperation.field_y] = var2_int;
            MandelbrotTextureOperation.field_y = MandelbrotTextureOperation.field_y + 1 & 127;
            if (NoisePermutationEntry.field_w == MandelbrotTextureOperation.field_y) {
              MandelbrotTextureOperation.field_y = -1;
            }
          }
          if (0 <= var2_int) {
            var3 = IsaacCipher.field_d + 1 & 127;
            if (IntrusiveNode.field_g != var3) {
              ContactCandidateSupport.field_c[IsaacCipher.field_d] = var2_int;
              LoginPanel.field_H[IsaacCipher.field_d] = (char)0;
              IsaacCipher.field_d = var3;
            }
          }
          var3Lifetime1 = param0.getModifiers();
          if ((var3Lifetime1 & 10) == 0 &&
            var2_int != 85 &&
            var2_int != 10) {
            return;
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("ml.keyPressed(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final synchronized void keyReleased(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (FrameTimer.field_b != null) {
            ConstantColorTextureOperation.field_w = 0;
            var2_int = param0.getKeyCode();
            if (var2_int >= 0 &&
              var2_int < MenuScreenState.field_a.length) {
              var2_int = -129 & MenuScreenState.field_a[var2_int];
            } else {
              var2_int = -1;
            }
            if (MandelbrotTextureOperation.field_y >= 0 &&
              var2_int >= 0) {
              BufferedSocket.field_i[MandelbrotTextureOperation.field_y] = ~var2_int;
              MandelbrotTextureOperation.field_y = 127 & 1 + MandelbrotTextureOperation.field_y;
              if (MandelbrotTextureOperation.field_y == NoisePermutationEntry.field_w) {
                MandelbrotTextureOperation.field_y = -1;
              }
            }
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("ml.keyReleased(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    static {
        field_b = "Names should contain a maximum of 12 characters";
        field_d = new int[3];
        field_c = "Change display name";
    }
}
