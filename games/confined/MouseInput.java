/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseInput implements java.awt.event.MouseListener, java.awt.event.MouseMotionListener, java.awt.event.FocusListener {
    static int[] field_b;
    static ResourceArchive field_a;

    public final synchronized void mouseExited(java.awt.event.MouseEvent param0) {
        try {
          if (null != EntityMotionSnapshot.field_a) {
            ExplosionEffect.field_L = 0;
            AccountAndHighscoreSubmission.field_a = -1;
            EnemyFighter.field_Nb = -1;
            ConcussionMissile.field_cb = true;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "bh.mouseExited(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 != 5083) {
          field_b = (int[]) null;
        }
    }

    public final synchronized void mouseReleased(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != EntityMotionSnapshot.field_a) {
            ExplosionEffect.field_L = 0;
            BytePayloadReadRequest.field_n = 0;
            ConcussionMissile.field_cb = true;
            var2_int = param0.getModifiers();
            if ((var2_int & 16) != 0) {
              ArchiveNameHashAndStartupState.field_e = ArchiveNameHashAndStartupState.field_e & -2;
            }
            if ((var2_int & 8) != 0) {
              ArchiveNameHashAndStartupState.field_e = ArchiveNameHashAndStartupState.field_e & -3;
            }
            if (0 != (4 & var2_int)) {
              ArchiveNameHashAndStartupState.field_e = ArchiveNameHashAndStartupState.field_e & -5;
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
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("bh.mouseReleased(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public final synchronized void mouseEntered(java.awt.event.MouseEvent param0) {
        try {
          if (null != EntityMotionSnapshot.field_a) {
            ExplosionEffect.field_L = 0;
            AccountAndHighscoreSubmission.field_a = param0.getX();
            EnemyFighter.field_Nb = param0.getY();
            ConcussionMissile.field_cb = true;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "bh.mouseEntered(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseMoved(java.awt.event.MouseEvent param0) {
        try {
          if (null != EntityMotionSnapshot.field_a) {
            ExplosionEffect.field_L = 0;
            AccountAndHighscoreSubmission.field_a = param0.getX();
            EnemyFighter.field_Nb = param0.getY();
            ConcussionMissile.field_cb = true;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "bh.mouseMoved(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void mouseClicked(java.awt.event.MouseEvent param0) {
        try {
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "bh.mouseClicked(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mousePressed(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != EntityMotionSnapshot.field_a) {
            ExplosionEffect.field_L = 0;
            EmailValidationError.field_a = param0.getX();
            ByteStorage.field_f = param0.getY();
            ClientTimeAndListSupport.correctedCurrentTimeMillis(-3);
            if (!javax.swing.SwingUtilities.isRightMouseButton(param0)) {
              ModalDialogHost.field_K = 1;
              BytePayloadReadRequest.field_n = 1;
            } else {
              ModalDialogHost.field_K = 2;
              BytePayloadReadRequest.field_n = 2;
            }
            var2_int = param0.getModifiers();
            if ((16 & var2_int) != 0) {
              ArchiveNameHashAndStartupState.field_e = ArchiveNameHashAndStartupState.field_e | 1;
            }
            if ((var2_int & 8) != 0) {
              ArchiveNameHashAndStartupState.field_e = ArchiveNameHashAndStartupState.field_e | 2;
            }
            if (0 != (4 & var2_int)) {
              ArchiveNameHashAndStartupState.field_e = ArchiveNameHashAndStartupState.field_e | 4;
            }
            ConcussionMissile.field_cb = true;
          }
          if (!param0.isPopupTrigger()) {
            return;
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_17_0 = var2;
          stackIn_17_1 = new StringBuilder().append("bh.mousePressed(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        try {
          if (null != EntityMotionSnapshot.field_a) {
            BytePayloadReadRequest.field_n = 0;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "bh.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final synchronized void mouseDragged(java.awt.event.MouseEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (EntityMotionSnapshot.field_a == null) {
            return;
          }
          ExplosionEffect.field_L = 0;
          AccountAndHighscoreSubmission.field_a = param0.getX();
          EnemyFighter.field_Nb = param0.getY();
          ConcussionMissile.field_cb = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("bh.mouseDragged(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void showLoginFormAfterNotice(int param0) {
        String var1 = null;
        String var1Lifetime1;
        if (!IntrusiveNode.field_f) {
          throw new IllegalStateException();
        }
        if (AccountDialogState.field_c != null) {
          AccountDialogState.field_c.closeDialog(10);
          var1 = BufferedSocket.getLoginFormIdentifier(85);
          IntRecordWriteRequest.field_p = new LoginPanel(var1, (String) null, true, false, false);
          if (param0 == 2) {
            TunnelCamera.field_Z.showDialog(DialogFrameAndHudResources.field_b, 0);
            DialogFrameAndHudResources.field_b.replaceContent((UiWidget) (IntRecordWriteRequest.field_p), (byte) -72);
            DialogFrameAndHudResources.field_b.finishResize(118);
            return;
          }
          return;
        }
        var1Lifetime1 = BufferedSocket.getLoginFormIdentifier(85);
        IntRecordWriteRequest.field_p = new LoginPanel(var1Lifetime1, (String) null, true, false, false);
        if (param0 == 2) {
          TunnelCamera.field_Z.showDialog(DialogFrameAndHudResources.field_b, 0);
          DialogFrameAndHudResources.field_b.replaceContent((UiWidget) (IntRecordWriteRequest.field_p), (byte) -72);
          DialogFrameAndHudResources.field_b.finishResize(118);
          return;
        }
    }

    static {
        field_b = new int[18];
    }
}
