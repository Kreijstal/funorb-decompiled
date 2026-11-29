/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseInputHandler implements java.awt.event.MouseListener, java.awt.event.MouseMotionListener, java.awt.event.FocusListener {
    static String field_g;
    static int field_e;
    static String field_c;
    static int field_f;
    static FrameTimer field_b;
    static int field_d;
    static int field_a;

    public final synchronized void mouseExited(java.awt.event.MouseEvent param0) {
        try {
          if (DropTargetWidgetContainer.field_B != null) {
            IntrusiveDequeIterator.field_a = 0;
            OutlinedTextWidgetRenderer.field_s = -1;
            QuickChatPhraseDefinition.field_s = -1;
            AudioAndViewportState.field_d = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ag.mouseExited(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean scheduleLoginRetryAndCheckProgress(int param0) {
        StartupFlagsAndSoundState.field_e = true;
        if (param0 < -81) {
          PlayerStatsRequest.field_j = ClientClockAndStartupResources.correctedCurrentTimeMillis(62) + 15000L;
          return SecondaryLinkDeque.field_e == 11 ? true : false;
        }
        return true;
    }

    final static void setActiveMusicVolume(int param0, int param1) {
        if (param1 != 0) {
          field_f = -41;
          if (LoginCredentialType.field_a != param0) {
            LoginCredentialType.field_a = param0;
            if (null != ProxyAuthenticationRequiredException.field_a) {
              ProxyAuthenticationRequiredException.field_a.setMusicVolume(param0 * 64 / 80);
            }
            return;
          }
          return;
        }
        if (LoginCredentialType.field_a != param0) {
          LoginCredentialType.field_a = param0;
          if (null != ProxyAuthenticationRequiredException.field_a) {
            ProxyAuthenticationRequiredException.field_a.setMusicVolume(param0 * 64 / 80);
          }
          return;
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
          if (DropTargetWidgetContainer.field_B != null) {
            IntrusiveDequeIterator.field_a = 0;
            GzipInflater.field_a = 0;
            AudioAndViewportState.field_d = true;
            var2_int = param0.getModifiers();
            if ((16 & var2_int) == 0) {
            }
            if ((8 & var2_int) != 0) {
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
          stackIn_10_1 = new StringBuilder().append("ag.mouseReleased(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void replaceLoginDialogWithSavedNameForm(int param0) {
        if (!DirectByteArrayStore.field_e) {
          throw new IllegalStateException();
        }
        if (null != Crc32Table.field_a) {
          Crc32Table.field_a.closeDialog(2);
        }
        String var1 = AchievementNotification.getPlayerDisplayName((byte) 23);
        LoginDialogState.field_a = new LoginPanel(var1, (String) null, true, false, false);
        DialogAndTextResources.field_c.showDialog(IntrusiveNodeHashTable.field_h, (byte) -71);
        if (param0 == -9145) {
          IntrusiveNodeHashTable.field_h.replaceContent(LoginDialogState.field_a, (byte) 33);
          IntrusiveNodeHashTable.field_h.finishResize(0);
          return;
        }
        field_c = (String) null;
        IntrusiveNodeHashTable.field_h.replaceContent(LoginDialogState.field_a, (byte) 33);
        IntrusiveNodeHashTable.field_h.finishResize(0);
    }

    public final synchronized void mouseEntered(java.awt.event.MouseEvent param0) {
        try {
          if (DropTargetWidgetContainer.field_B != null) {
            IntrusiveDequeIterator.field_a = 0;
            OutlinedTextWidgetRenderer.field_s = param0.getX();
            QuickChatPhraseDefinition.field_s = param0.getY();
            AudioAndViewportState.field_d = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ag.mouseEntered(" + (param0 != null ? "{...}" : "null") + ')');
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
          if (DropTargetWidgetContainer.field_B != null) {
            IntrusiveDequeIterator.field_a = 0;
            PointerAndMeshState.field_d = param0.getX();
            FrameTimer.field_b = param0.getY();
            ClientClockAndStartupResources.correctedCurrentTimeMillis(39);
            if (javax.swing.SwingUtilities.isRightMouseButton(param0)) {
              LogoMeshResources.field_b = 2;
              GzipInflater.field_a = 2;
            } else {
              LogoMeshResources.field_b = 1;
              GzipInflater.field_a = 1;
            }
            var2_int = param0.getModifiers();
            if ((var2_int & 4) == 0) {
            }
            AudioAndViewportState.field_d = true;
            if ((16 & var2_int) != 0) {
            }
            if ((8 & var2_int) != 0) {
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
          stackIn_13_1 = new StringBuilder().append("ag.mousePressed(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_c = null;
        field_b = null;
        field_g = null;
        if (param0 != 98) {
          MouseInputHandler.setActiveMusicVolume(-47, 60);
        }
    }

    public final void mouseClicked(java.awt.event.MouseEvent param0) {
        try {
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ag.mouseClicked(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseMoved(java.awt.event.MouseEvent param0) {
        try {
          if (null != DropTargetWidgetContainer.field_B) {
            IntrusiveDequeIterator.field_a = 0;
            OutlinedTextWidgetRenderer.field_s = param0.getX();
            QuickChatPhraseDefinition.field_s = param0.getY();
            AudioAndViewportState.field_d = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ag.mouseMoved(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == DropTargetWidgetContainer.field_B) {
            return;
          }
          GzipInflater.field_a = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ag.focusLost(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mouseDragged(java.awt.event.MouseEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == DropTargetWidgetContainer.field_B) {
            return;
          }
          IntrusiveDequeIterator.field_a = 0;
          OutlinedTextWidgetRenderer.field_s = param0.getX();
          QuickChatPhraseDefinition.field_s = param0.getY();
          AudioAndViewportState.field_d = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ag.mouseDragged(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_g = "Create a free account to start using this feature";
        field_c = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        field_f = 500;
        field_a = 0;
    }
}
