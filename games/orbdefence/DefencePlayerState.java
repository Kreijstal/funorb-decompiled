/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DefencePlayerState {
    static String field_a;
    private int field_h;
    static int field_g;
    private int field_e;
    int field_i;
    int field_f;
    int field_j;
    int field_d;
    private int field_b;
    int field_c;

    final static void exitFullscreen(boolean param0) {
        if (PacketBuffer.field_k == null) {
          return;
        }
        ContentTransitionDialog.detachCanvasInputListeners(PacketBuffer.field_k, 125);
        PacketBuffer.field_k.exitFullscreenAndDisposeFrame(SpriteDecodeOffsetsAndPlatformState.field_c, -128);
        PacketBuffer.field_k = null;
        if (!param0) {
          return;
        }
        if (StartupMeshesAndDisplayCapabilities.field_b != null) {
          StartupMeshesAndDisplayCapabilities.field_b.restoreWindowedSize((byte) -113);
        }
        GameAppletShell.field_f.requestFocus();
    }

    final void adjustAvailableResources(byte param0, int param1) {
        if (param0 != -6) {
          field_g = -15;
        }
        this.field_e = this.field_e + param1;
        this.field_b = this.field_b - param1;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -98) {
          return;
        }
        field_a = null;
    }

    final static void handleAchievementServiceReply(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        BitPacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var9 = null;
        int[] var10 = null;
        AchievementSubmission var11 = null;
        BitPacketBuffer var12 = null;
        int[] var13 = null;
        SavedAchievementRequest var14 = null;
        SavedAchievementRequest var15 = null;
        int[] var16 = null;
        var8 = OrbDefence.field_D ? 1 : 0;
        try {
          var12 = NetworkArchiveRequest.field_t;
          var2 = var12.readUnsignedByte((byte) 90);
          if (var2 == 0) {
            var10 = KeyboardListener.createAwardResultArray(8);
            var16 = var10;
            var13 = var16;
            var3 = var13;
            var9 = var10;
            var4 = var9;
            var5 = var12;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte((byte) 90);
            for (var7 = 0; var7 < var6; var7++) {
              var9[var7] = ((PacketBuffer) ((Object) var5)).readInt(0);
            }
            var14 = (SavedAchievementRequest) (PendingValueRequest.field_m.beginForward((byte) 117));
            if (var14 == null) {
              GameSocketAndNoticeTextSupport.closeGameSocket(124);
              return;
            }
            var14.field_i = var16[0];
            var14.field_g = true;
            var14.field_f = var3;
            var14.unlink(57);
          } else {
            if (var2 == 1) {
              var11 = (AchievementSubmission) (PcmOutputWorker.field_d.beginForward((byte) 122));
              if (var11 == null) {
                GameSocketAndNoticeTextSupport.closeGameSocket(103);
                return;
              }
              var11.unlink(57);
            } else {
              if (var2 != 2) {
                MouseWheelInput.reportClientError((byte) -13, (Throwable) null, "A1: " + StatefulWidgetPainter.formatIncomingPacketDiagnostics(true));
                GameSocketAndNoticeTextSupport.closeGameSocket(107);
              } else {
                var15 = (SavedAchievementRequest) (PendingValueRequest.field_m.beginForward((byte) 118));
                if (var15 == null) {
                  GameSocketAndNoticeTextSupport.closeGameSocket(121);
                  return;
                }
                var15.field_f = KeyboardListener.createAwardResultArray(8);
                var15.field_g = true;
                var15.field_i = var15.field_f[0];
                var15.unlink(57);
              }
            }
          }
          if (param0 <= 108) {
            DefencePlayerState.exitFullscreen(false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "lb.D(" + param0 + ')');
        }
    }

    final int getAvailableResources(boolean param0) {
        if (!param0) {
          this.field_h = 100;
        }
        return this.field_e;
    }

    final void decayPlayerDisplayTimer(int param0) {
        if (this.field_h > param0) {
          this.field_h = this.field_h - 1;
        }
    }

    final boolean hasConsistentResources(int param0) {
        if (param0 >= -18) {
          field_a = (String) null;
        }
        return this.field_e == (16777215 ^ this.field_b) ? true : false;
    }

    final void resetAvailableResources(boolean param0) {
        if (param0) {
          return;
        }
        this.field_e = 0;
        this.field_b = 16777215;
    }

    final static void applyPackedChatModeSettings(boolean param0, int param1) {
        if (!param0) {
          field_a = (String) null;
        }
        AccountNameAndMenuTextSupport.field_Z = param1 >> 4 & 3;
        RichTextLayout.field_p = (14 & param1) >> 2;
        if (AccountNameAndMenuTextSupport.field_Z > 2) {
          AccountNameAndMenuTextSupport.field_Z = 2;
        }
        ActiveDefenceRunState.field_a = 3 & param1;
        if (RichTextLayout.field_p > 2) {
          RichTextLayout.field_p = 2;
        }
        if (ActiveDefenceRunState.field_a > 2) {
          ActiveDefenceRunState.field_a = 2;
        }
    }

    final void checkPlayerTickGuard(byte param0) {
        int var2 = -58 / ((20 - param0) / 55);
    }

    DefencePlayerState(DefenceRun param0, int param1) {
        try {
          this.field_d = 0;
          this.field_i = param1;
          this.resetAvailableResources(false);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "lb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_a = "As you are under 13, we won't save your email address on our systems. Your email address will still be used to log in, but you won't recieve any emails from Jagex. For more information, please check the relevant parts of our <%0><hotspot=0>Terms and Conditions</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
    }
}
