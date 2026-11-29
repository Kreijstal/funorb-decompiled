/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardInput implements java.awt.event.KeyListener, java.awt.event.FocusListener {
    static String field_e;
    static BufferedRandomAccessFile field_b;
    static int field_f;
    static QuickChatParameterType field_g;
    static GameMenuDialog field_a;
    static UiTheme field_d;
    static RgbSprite field_c;

    final static boolean isAccountNameSeparator(int param0, char param1) {
        if (param0 != 175) {
          KeyboardInput.isAccountNameSeparator(-126, 'ﾻ');
          if (160 == param1) {
            return true;
          }
          if (param1 == 32) {
            return true;
          }
          if (95 == param1) {
            return true;
          }
          if (param1 != 45) {
            return false;
          }
          return true;
        }
        if (160 == param1) {
          return true;
        }
        if (param1 == 32) {
          return true;
        }
        if (95 == param1) {
          return true;
        }
        if (param1 != 45) {
          return false;
        }
        return true;
    }

    public final void keyTyped(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        int var3 = 0;
        try {
          if (null != EntityMotionSnapshot.field_p) {
            var2_int = param0.getKeyChar();
            if (var2_int != 0 &&
              var2_int != 65535 &&
              WeightedCacheEntry.isSupportedCp1252KeyCharacter((char) var2_int, (byte) -18)) {
              var3 = ModalDialog.field_W + 1 & 127;
              if (BitLengthAndHudAssets.field_b != var3) {
                AccountRegistrationPanel.field_P[ModalDialog.field_W] = -1;
                AlternateNameLoginCredentials.field_n[ModalDialog.field_W] = (char)var2_int;
                ModalDialog.field_W = var3;
              }
            }
          }
          param0.consume();
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "bg.keyTyped(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static int getConfiguredTickRate(int param0) {
        if (param0 != 12398) {
          return 114;
        }
        return (int)(1000000000L / SkeletalAnimationRig.field_u);
    }

    public final synchronized void keyPressed(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var3Lifetime1;
        try {
          if (null != EntityMotionSnapshot.field_p) {
            KeyboardIdleAndMenuResources.field_d = 0;
            var2_int = param0.getKeyCode();
            if (var2_int >= 0 &&
              CachedArchiveSource.field_z.length > var2_int) {
              var2_int = CachedArchiveSource.field_z[var2_int];
              if (0 != (128 & var2_int)) {
                var2_int = -1;
              }
            } else {
              var2_int = -1;
            }
            if (MenuHitAndAudioSupport.field_a >= 0 &&
              var2_int >= 0) {
              CanvasRasterBufferFactory.field_f[MenuHitAndAudioSupport.field_a] = var2_int;
              MenuHitAndAudioSupport.field_a = 127 & 1 + MenuHitAndAudioSupport.field_a;
              if (MenuHitAndAudioSupport.field_a == ResourceArchive.field_g) {
                MenuHitAndAudioSupport.field_a = -1;
              }
            }
            if (var2_int >= 0) {
              var3 = 127 & 1 + ModalDialog.field_W;
              if (BitLengthAndHudAssets.field_b != var3) {
                AccountRegistrationPanel.field_P[ModalDialog.field_W] = var2_int;
                AlternateNameLoginCredentials.field_n[ModalDialog.field_W] = (char)0;
                ModalDialog.field_W = var3;
              }
            }
            var3Lifetime1 = param0.getModifiers();
            if ((var3Lifetime1 & 10) != 0) {
              param0.consume();
              return;
            }
            if (var2_int == 85) {
              param0.consume();
              return;
            }
            if (10 == var2_int) {
              param0.consume();
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_26_0 = var2;
          stackIn_26_1 = new StringBuilder().append("bg.keyPressed(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    public final synchronized void keyReleased(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (EntityMotionSnapshot.field_p != null) {
            KeyboardIdleAndMenuResources.field_d = 0;
            var2_int = param0.getKeyCode();
            if (0 <= var2_int &&
              CachedArchiveSource.field_z.length > var2_int) {
              var2_int = CachedArchiveSource.field_z[var2_int] & -129;
            } else {
              var2_int = -1;
            }
            if (MenuHitAndAudioSupport.field_a >= 0 &&
              0 <= var2_int) {
              CanvasRasterBufferFactory.field_f[MenuHitAndAudioSupport.field_a] = ~var2_int;
              MenuHitAndAudioSupport.field_a = 1 + MenuHitAndAudioSupport.field_a & 127;
              if (ResourceArchive.field_g == MenuHitAndAudioSupport.field_a) {
                MenuHitAndAudioSupport.field_a = -1;
              }
            }
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("bg.keyReleased(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public static void clearKeyboardListenerStatics(byte param0) {
        field_d = null;
        field_a = null;
        if (param0 < -45) {
          field_e = null;
          field_c = null;
          field_g = null;
          field_b = null;
          return;
        }
        KeyboardInput.isAccountNameSeparator(104, '\024');
        field_e = null;
        field_c = null;
        field_g = null;
        field_b = null;
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        try {
          if (null != EntityMotionSnapshot.field_p) {
            MenuHitAndAudioSupport.field_a = -1;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "bg.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    static {
        field_e = "Invalid password.";
        field_g = new QuickChatParameterType(12, 0, 1, 0);
        field_c = new RgbSprite(270, 70);
    }
}
