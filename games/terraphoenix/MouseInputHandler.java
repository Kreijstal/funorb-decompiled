/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseInputHandler implements java.awt.event.MouseListener, java.awt.event.MouseMotionListener, java.awt.event.FocusListener {
    static String field_a;
    static int field_b;

    public final synchronized void mouseExited(java.awt.event.MouseEvent param0) {
        try {
          if (ClientSharedState.mouseHandler != null) {
            BeveledTextFieldStyle.field_t = 0;
            CredentialBufferState.mouseX = -1;
            ResearchScreen.mouseY = -1;
            LoginDialogAndParagraphLayout.field_c = true;
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "db.mouseExited(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseMoved(java.awt.event.MouseEvent param0) {
        try {
          if (null != ClientSharedState.mouseHandler) {
            BeveledTextFieldStyle.field_t = 0;
            CredentialBufferState.mouseX = param0.getX();
            ResearchScreen.mouseY = param0.getY();
            LoginDialogAndParagraphLayout.field_c = true;
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "db.mouseMoved(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ClientSharedState.mouseHandler == null) {
            return;
          }
          ArmourAssetsAndSpriteOutlines.field_p = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("db.focusLost(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mousePressed(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != ClientSharedState.mouseHandler) {
            BeveledTextFieldStyle.field_t = 0;
            IsaacCipher.field_l = param0.getX();
            MusicPatch.field_i = param0.getY();
            BrowserCookieSupport.correctedCurrentTimeMillis(1000);
            if (javax.swing.SwingUtilities.isRightMouseButton(param0)) {
              MusicPatchNode.field_z = 2;
              ArmourAssetsAndSpriteOutlines.field_p = 2;
            } else {
              MusicPatchNode.field_z = 1;
              ArmourAssetsAndSpriteOutlines.field_p = 1;
            }
            var2_int = param0.getModifiers();
            if ((var2_int & 4) != 0) {
            }
            if (0 == (8 & var2_int)) {
            }
            if ((var2_int & 16) != 0) {
            }
            LoginDialogAndParagraphLayout.field_c = true;
          }
          if (!param0.isPopupTrigger()) {
            return;
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("db.mousePressed(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public final void mouseClicked(java.awt.event.MouseEvent param0) {
        try {
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "db.mouseClicked(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseReleased(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ClientSharedState.mouseHandler != null) {
            BeveledTextFieldStyle.field_t = 0;
            ArmourAssetsAndSpriteOutlines.field_p = 0;
            LoginDialogAndParagraphLayout.field_c = true;
            var2_int = param0.getModifiers();
            if ((var2_int & 16) == 0) {
            }
            if ((var2_int & 8) == 0) {
            }
            if ((4 & var2_int) == 0) {
            }
          }
          if (!param0.isPopupTrigger()) {
            return;
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("db.mouseReleased(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final synchronized void mouseEntered(java.awt.event.MouseEvent param0) {
        try {
          if (null != ClientSharedState.mouseHandler) {
            BeveledTextFieldStyle.field_t = 0;
            CredentialBufferState.mouseX = param0.getX();
            ResearchScreen.mouseY = param0.getY();
            LoginDialogAndParagraphLayout.field_c = true;
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "db.mouseEntered(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseDragged(java.awt.event.MouseEvent param0) {
        try {
          if (ClientSharedState.mouseHandler != null) {
            BeveledTextFieldStyle.field_t = 0;
            CredentialBufferState.mouseX = param0.getX();
            ResearchScreen.mouseY = param0.getY();
            LoginDialogAndParagraphLayout.field_c = true;
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "db.mouseDragged(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 38 / ((param0 + 67) / 37);
        field_a = null;
    }

    static {
        field_a = "Select 'sprint' mode";
    }
}
