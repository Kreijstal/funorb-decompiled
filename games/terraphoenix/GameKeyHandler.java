/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameKeyHandler implements java.awt.event.KeyListener, java.awt.event.FocusListener {
    static String field_b;
    static String field_c;
    static PcmStreamMixer field_a;

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (BattleMessage.field_g != null) {
            MeshMaterial.field_e = -1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("cf.focusLost(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void keyPressed(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var3Lifetime1;
        try {
          if (null != BattleMessage.field_g) {
            InteractiveWidget.field_F = 0;
            var2_int = param0.getKeyCode();
            if (var2_int >= 0 &&
              var2_int < KeyboardState.field_a.length) {
              var2_int = KeyboardState.field_a[var2_int];
              if ((128 & var2_int) != 0) {
                var2_int = -1;
              }
            } else {
              var2_int = -1;
            }
            if (0 <= MeshMaterial.field_e &&
              var2_int >= 0) {
              LoginDialogAndParagraphLayout.field_g[MeshMaterial.field_e] = var2_int;
              MeshMaterial.field_e = MeshMaterial.field_e + 1 & 127;
              if (SquadEquipmentScreen.field_h == MeshMaterial.field_e) {
                MeshMaterial.field_e = -1;
              }
            }
            if (var2_int >= 0) {
              var3 = 1 + ClientErrorsAndLoadingText.field_g & 127;
              if (var3 != BattleUnit.field_V) {
                BrowserCookieSupport.field_b[ClientErrorsAndLoadingText.field_g] = var2_int;
                PasswordFieldStyle.field_E[ClientErrorsAndLoadingText.field_g] = (char)0;
                ClientErrorsAndLoadingText.field_g = var3;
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
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("cf.keyPressed(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    final static void postAwtWakeupEvent(PlatformTaskDispatcher param0, boolean param1, Object param2) {
        int var3_int = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        var4 = Terraphoenix.field_V;
        try {
          if (param1) {
            field_a = (PcmStreamMixer) null;
          }
          if (param0.field_g == null) {
            return;
          }
          for (var3_int = 0; var3_int < 50; var3_int++) {
            if (null != param0.field_g.peekEvent()) {
              BattleProjectile.sleepMillis((byte) -78, 1L);
              continue;
            }
            break;
          }
          try {
            if (param2 != null) {
              param0.field_g.postEvent((java.awt.AWTEvent) ((Object) new java.awt.event.ActionEvent(param2, 1001, "dummy")));
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("cf.B(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    public final void keyTyped(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        int var3 = 0;
        try {
          if (null != BattleMessage.field_g) {
            var2_int = param0.getKeyChar();
            if (var2_int != 0 &&
              var2_int != 65535 &&
              EquipmentDefinition.isSupportedCp1252KeyCharacter(-10152, (char) var2_int)) {
              var3 = 127 & ClientErrorsAndLoadingText.field_g + 1;
              if (BattleUnit.field_V != var3) {
                BrowserCookieSupport.field_b[ClientErrorsAndLoadingText.field_g] = -1;
                PasswordFieldStyle.field_E[ClientErrorsAndLoadingText.field_g] = (char)var2_int;
                ClientErrorsAndLoadingText.field_g = var3;
              }
            }
          }
          param0.consume();
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "cf.keyTyped(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_b = (String) null;
        }
        field_c = null;
        field_b = null;
        field_a = null;
    }

    public final synchronized void keyReleased(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != BattleMessage.field_g) {
            InteractiveWidget.field_F = 0;
            var2_int = param0.getKeyCode();
            if (var2_int >= 0 &&
              KeyboardState.field_a.length > var2_int) {
              var2_int = -129 & KeyboardState.field_a[var2_int];
            } else {
              var2_int = -1;
            }
            if (MeshMaterial.field_e >= 0 &&
              0 <= var2_int) {
              LoginDialogAndParagraphLayout.field_g[MeshMaterial.field_e] = ~var2_int;
              MeshMaterial.field_e = 1 + MeshMaterial.field_e & 127;
              if (SquadEquipmentScreen.field_h == MeshMaterial.field_e) {
                MeshMaterial.field_e = -1;
              }
            }
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("cf.keyReleased(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    static {
        field_b = "Achieved";
        field_c = "Captain ";
    }
}
