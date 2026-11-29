/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseInputHandler implements java.awt.event.MouseListener, java.awt.event.MouseMotionListener, java.awt.event.FocusListener {
    static java.awt.Font field_a;

    public final synchronized void mousePressed(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (TextHotspotBounds.field_y != null) {
            DirectByteStorage.field_c = 0;
            DualLinkNode.field_n = param0.getX();
            DiskArchiveRequest.field_G = param0.getY();
            MonotonicClientClock.correctedCurrentTimeMillis((byte) -42);
            if (!javax.swing.SwingUtilities.isRightMouseButton(param0)) {
              ProxySocketConnector.field_n = 1;
              GuestPlayConfirmationForm.field_J = 1;
            } else {
              ProxySocketConnector.field_n = 2;
              GuestPlayConfirmationForm.field_J = 2;
            }
            var2_int = param0.getModifiers();
            DecodedSpriteFrames.field_d = true;
            if ((4 & var2_int) != 0) {
            }
            if ((var2_int & 8) != 0) {
            }
            if ((var2_int & 16) == 0) {
            }
          }
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("kh.mousePressed(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public final void mouseClicked(java.awt.event.MouseEvent param0) {
        try {
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "kh.mouseClicked(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearMouseInputSharedSprite(boolean param0) {
        if (!param0) {
          ChatHistoryEntry var2 = (ChatHistoryEntry) null;
          MouseInputHandler.appendBoundedChatHistory((ChatHistoryEntry) null, -124);
        }
        field_a = null;
    }

    public final synchronized void mouseMoved(java.awt.event.MouseEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (TextHotspotBounds.field_y != null) {
            DirectByteStorage.field_c = 0;
            SoundEffectPlayback.field_o = param0.getX();
            DiskCacheWorker.field_a = param0.getY();
            DecodedSpriteFrames.field_d = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("kh.mouseMoved(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final synchronized void mouseExited(java.awt.event.MouseEvent param0) {
        try {
          if (TextHotspotBounds.field_y != null) {
            DirectByteStorage.field_c = 0;
            SoundEffectPlayback.field_o = -1;
            DiskCacheWorker.field_a = -1;
            DecodedSpriteFrames.field_d = true;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "kh.mouseExited(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static byte[] copyBytes(byte[] param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        byte[] var3 = null;
        byte[] stackIn_2_0 = null;
        byte[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -16) {
            stackIn_2_0 = (byte[]) null;
            return stackIn_2_0;
          }
          var2_int = param0.length;
          var3 = new byte[var2_int];
          ArrayBlockSupport.copyByteRange(param0, 0, var3, 0, var2_int);
          stackIn_4_0 = var3;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("kh.A(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void resendClientMetricsRequests(int param0, int param1) {
        int var3 = 0;
        ClientMetricsRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = MinerDisturbance.field_ab;
        try {
          if (param0 != -1) {
            MouseInputHandler.resendClientMetricsRequests(-47, -60);
          }
          var4 = (ClientMetricsRequest) (LoginDialogSupport.field_a.beginForward(92));
          while (var4 != null) {
            PlaceEffluviumOreEditorTool.writeClientMetricsRequest(var4, param1, (byte) -102);
            var4 = (ClientMetricsRequest) (LoginDialogSupport.field_a.nextForward((byte) 56));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "kh.D(" + param0 + ',' + param1 + ')');
        }
    }

    public final synchronized void mouseEntered(java.awt.event.MouseEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (TextHotspotBounds.field_y != null) {
            DirectByteStorage.field_c = 0;
            SoundEffectPlayback.field_o = param0.getX();
            DiskCacheWorker.field_a = param0.getY();
            DecodedSpriteFrames.field_d = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("kh.mouseEntered(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void appendBoundedChatHistory(ChatHistoryEntry param0, int param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        byte[] var6 = null;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = MinerDisturbance.field_ab;
        try {
          for (var2_int = 0; var2_int < 3; var2_int++) {
            MineResultsProcessor.field_c[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; var2_intLifetime1 < PacketBuffer.field_p; var2_intLifetime1++) {
            if (param0.field_g == GamePacketInput.field_a[var2_intLifetime1].field_g) {
              dupTemp$3 = GamePacketInput.field_a[var2_intLifetime1].getChatRetentionCategory(126);
              MineResultsProcessor.field_c[dupTemp$3] = MineResultsProcessor.field_c[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param0.getChatRetentionCategory(119);
          MineResultsProcessor.field_c[dupTemp$0] = MineResultsProcessor.field_c[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          for (var3 = 0; PacketBuffer.field_p > var3; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (param0.field_g == GamePacketInput.field_a[var3].field_g) {
              var4 = GamePacketInput.field_a[var3].getChatRetentionCategory(60);
              if (FinishEditingAction.field_c < MineResultsProcessor.field_c[var4]) {
                MineResultsProcessor.field_c[var4] = MineResultsProcessor.field_c[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              GamePacketInput.field_a[incrementValue$2] = GamePacketInput.field_a[var3];
            }
          }
          if (param1 != 14288) {
            var6 = (byte[]) null;
            MouseInputHandler.copyBytes((byte[]) null, (byte) -81);
          }
          PacketBuffer.field_p = var2_intLifetime2;
          fieldTemp$1 = PacketBuffer.field_p;
          PacketBuffer.field_p = PacketBuffer.field_p + 1;
          GamePacketInput.field_a[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_26_0 = var2;
          stackIn_26_1 = new StringBuilder().append("kh.E(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(')').toString());
        }
    }

    public final synchronized void mouseReleased(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (TextHotspotBounds.field_y != null) {
            DirectByteStorage.field_c = 0;
            GuestPlayConfirmationForm.field_J = 0;
            DecodedSpriteFrames.field_d = true;
            var2_int = param0.getModifiers();
            if ((16 & var2_int) != 0) {
            }
            if ((4 & var2_int) == 0) {
            }
            if ((var2_int & 8) != 0) {
            }
          }
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("kh.mouseReleased(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    public final synchronized void mouseDragged(java.awt.event.MouseEvent param0) {
        try {
          if (null != TextHotspotBounds.field_y) {
            DirectByteStorage.field_c = 0;
            SoundEffectPlayback.field_o = param0.getX();
            DiskCacheWorker.field_a = param0.getY();
            DecodedSpriteFrames.field_d = true;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "kh.mouseDragged(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        try {
          if (TextHotspotBounds.field_y != null) {
            GuestPlayConfirmationForm.field_J = 0;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "kh.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void resumeTrackedMineSounds(byte param0) {
        int var1_int = 0;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = MinerDisturbance.field_ab;
        try {
          for (var1_int = 0; var1_int < 25; var1_int++) {
            if (MineDebrisParticle.field_t[var1_int] != null) {
              if (MineDebrisParticle.field_t[var1_int].isSamplePositionOutOfRange()) {
                MineDebrisParticle.field_t[var1_int] = null;
              } else {
                TextLineMetrics.registerSoundEffectStream(1963987425, MineDebrisParticle.field_t[var1_int]);
              }
            }
            if (ReflectionCheckRequest.field_u[var1_int] != null) {
              if (ReflectionCheckRequest.field_u[var1_int].isSamplePositionOutOfRange()) {
                ReflectionCheckRequest.field_u[var1_int] = null;
              } else {
                TextLineMetrics.registerSoundEffectStream(param0 ^ 1963987389, ReflectionCheckRequest.field_u[var1_int]);
              }
            }
          }
          if (param0 != 92) {
            field_a = (java.awt.Font) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "kh.C(" + param0 + ')');
        }
    }

    static {
    }
}
