/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseInputHandler implements java.awt.event.MouseListener, java.awt.event.MouseMotionListener, java.awt.event.FocusListener {
    static double field_b;
    static String field_c;
    static RgbSprite[][] field_d;
    static int[] field_a;

    public static void clearMouseInputSupportReferences(int param0) {
        field_a = null;
        field_d = (RgbSprite[][]) null;
        field_c = null;
        if (param0 != 1) {
          CharSequence var2 = (CharSequence) null;
          MouseInputHandler.canonicalizeDisplayName((CharSequence) null, (byte) -95);
        }
    }

    public final synchronized void mouseEntered(java.awt.event.MouseEvent param0) {
        try {
          if (null != ContentTransitionDialog.field_cb) {
            LobbyChatMenuState.field_a = 0;
            IntrusiveNode.field_b = param0.getX();
            VertexNormalAccumulator.field_b = param0.getY();
            ChatAndFontSupport.field_d = true;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "rl.mouseEntered(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static String canonicalizeDisplayName(CharSequence param0, byte param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        String stackIn_2_0 = null;
        String stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -70) {
            stackIn_2_0 = (String) null;
            return stackIn_2_0;
          }
          var2 = DelayedGamePacket.decodeBase37DisplayName(37, AccountReplyFraming.encodeBase37AccountName(param0, false));
          if (var2 == null) {
            var2 = "";
          }
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("rl.B(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void mouseClicked(java.awt.event.MouseEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0.isPopupTrigger()) {
            return;
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("rl.mouseClicked(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void clearGlobalKeyboardInputHandler(int param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (param0 < 59) {
          field_b = -0.663807600848664;
        }
        if (ChatVisibilityAndAccountResultState.field_d == null) {
          return;
        }
        var1 = ChatVisibilityAndAccountResultState.field_d;
        synchronized (var1) {
          ChatVisibilityAndAccountResultState.field_d = null;
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        try {
          if (ContentTransitionDialog.field_cb != null) {
            CheckboxWidgetRenderer.field_l = 0;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "rl.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseExited(java.awt.event.MouseEvent param0) {
        try {
          if (ContentTransitionDialog.field_cb != null) {
            LobbyChatMenuState.field_a = 0;
            IntrusiveNode.field_b = -1;
            VertexNormalAccumulator.field_b = -1;
            ChatAndFontSupport.field_d = true;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "rl.mouseExited(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mousePressed(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != ContentTransitionDialog.field_cb) {
            LobbyChatMenuState.field_a = 0;
            TextLayout.field_b = param0.getX();
            LobbyScrollbar.field_Eb = param0.getY();
            ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
            if (javax.swing.SwingUtilities.isRightMouseButton(param0)) {
              IterableNodeHashTable.field_g = 2;
              CheckboxWidgetRenderer.field_l = 2;
            } else {
              IterableNodeHashTable.field_g = 1;
              CheckboxWidgetRenderer.field_l = 1;
            }
            var2_int = param0.getModifiers();
            if ((4 & var2_int) == 0) {
            }
            if (0 == (8 & var2_int)) {
            }
            ChatAndFontSupport.field_d = true;
            if ((16 & var2_int) == 0) {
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
          stackIn_13_0 = var2;
          stackIn_13_1 = new StringBuilder().append("rl.mousePressed(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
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
          if (ContentTransitionDialog.field_cb != null) {
            LobbyChatMenuState.field_a = 0;
            CheckboxWidgetRenderer.field_l = 0;
            ChatAndFontSupport.field_d = true;
            var2_int = param0.getModifiers();
            if ((var2_int & 16) != 0) {
            }
            if (0 != (8 & var2_int)) {
            }
            if ((var2_int & 4) == 0) {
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
          stackIn_10_1 = new StringBuilder().append("rl.mouseReleased(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final synchronized void mouseDragged(java.awt.event.MouseEvent param0) {
        try {
          if (ContentTransitionDialog.field_cb != null) {
            LobbyChatMenuState.field_a = 0;
            IntrusiveNode.field_b = param0.getX();
            VertexNormalAccumulator.field_b = param0.getY();
            ChatAndFontSupport.field_d = true;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "rl.mouseDragged(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseMoved(java.awt.event.MouseEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == ContentTransitionDialog.field_cb) {
            return;
          }
          LobbyChatMenuState.field_a = 0;
          IntrusiveNode.field_b = param0.getX();
          VertexNormalAccumulator.field_b = param0.getY();
          ChatAndFontSupport.field_d = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("rl.mouseMoved(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_b = 0.0;
        field_d = new RgbSprite[2][7];
        field_c = "Name is available";
        field_a = new int[]{2};
    }
}
