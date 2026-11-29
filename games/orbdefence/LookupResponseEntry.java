/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LookupResponseEntry {
    String field_d;
    boolean field_c;
    String field_a;
    static String field_b;

    final static void enterFullscreenForNotice(boolean param0, byte param1) {
        int var2;
        int var3;
        var3 = OrbDefence.field_D ? 1 : 0;
        if (0 >= StartupMeshAndSettingsSupport.field_b) {
          var2 = (GuestPlayState.isGuestPlay((byte) 127)) ? 0 : 1;
        } else {
          if (null != StartupMeshesAndDisplayCapabilities.field_b) {
            PacketBuffer.field_k = StartupMeshesAndDisplayCapabilities.field_b.enterFullscreen(126);
            RasterBuffer.notifyAppletResize(17489, 2);
          } else {
            PacketBuffer.field_k = StartupMesh.createFullscreenCanvas(480, (byte) 109, 0, 0, SpriteDecodeOffsetsAndPlatformState.field_c, 640);
          }
          if (PacketBuffer.field_k != null) {
            var2 = 2;
            StagedArchiveLoader.attachCanvasInputListeners(PacketBuffer.field_k, -80);
          } else {
            var2 = 3;
          }
        }
        if (null == StartupMeshesAndDisplayCapabilities.field_b &&
          RasterBuffer.field_c) {
          WeightedLruCache.showClientNotice(true, var2, param0);
        }
        if (param1 > -119) {
          LookupResponseEntry.clearStaticReferences(108);
        }
    }

    final static void handleLookupServiceResponse(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        PendingIntegerLookup var4 = null;
        int var4_int = 0;
        int var5 = 0;
        PendingLookupUpdate var5_ref_qf = null;
        int[] var6 = null;
        int var8 = 0;
        BitPacketBuffer var9 = null;
        int[] var10 = null;
        int[] var11 = null;
        var8 = OrbDefence.field_D ? 1 : 0;
        try {
          var9 = NetworkArchiveRequest.field_t;
          if (param0 != 554553416) {
            field_b = (String) null;
          }
          var2 = var9.readUnsignedByte((byte) 90);
          var3 = var9.readUnsignedByte((byte) 90);
          if (var2 == 0) {
            var4 = (PendingIntegerLookup) (PacketBuffer.field_l.beginForward((byte) -41));
            if (var4 == null) {
              GameSocketAndNoticeTextSupport.closeGameSocket(113);
              return;
            }
            var5 = GameAppletShell.field_c - var9.position;
            var11 = var4.field_g;
            var10 = var11;
            var6 = var10;
            if (var11.length << 2 < var5) {
              var5 = var11.length << 2;
            }
            for (var7 = 0; var7 < var5; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var9.readUnsignedByte((byte) 90) << (EditableTextField.bitwiseAnd(3, var7) << 8));
            }
            var4.unlink(57);
            return;
          }
          if (1 == var2) {
            var4_int = var9.readSignedSmart(true);
            var5_ref_qf = (PendingLookupUpdate) (PendingBinarySubmission.field_h.beginForward((byte) -124));
            while (var5_ref_qf != null) {
              if (var5_ref_qf.field_j != var3 ||
                var4_int != var5_ref_qf.field_i) {
                var5_ref_qf = (PendingLookupUpdate) (PendingBinarySubmission.field_h.nextForward(853));
                continue;
              }
              break;
            }
            if (var5_ref_qf == null) {
              GameSocketAndNoticeTextSupport.closeGameSocket(param0 ^ 554553381);
              return;
            }
            var5_ref_qf.unlink(param0 ^ 554553457);
            return;
          }
          MouseWheelInput.reportClientError((byte) -13, (Throwable) null, "LR1: " + StatefulWidgetPainter.formatIncomingPacketDiagnostics(true));
          GameSocketAndNoticeTextSupport.closeGameSocket(106);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "hb.C(" + param0 + ')');
        }
    }

    final static void drawClippedSpriteGlow(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, RgbSprite param8) {
        int var9_int = 0;
        int var10 = 0;
        int var11 = 0;
        int var9_intLifetime1;
        int var10Lifetime1;
        try {
          var9_int = -param0 + (param5 + param8.field_p + param1);
          var10 = param1 + (param8.field_p - (-param5 - param6));
          var11 = param8.field_u - (-param7 - (param8.field_k >> 1));
          SoftwareRasterizer.intersectClip(var9_int, 0, var10, param2 + var11);
          param8.drawAdditive(param5 + param4, param7 - 1, param3);
          param8.drawAdditive(-1 + param5, param7 + 1, param3);
          SoftwareRasterizer.restoreClip(MenuPageTransitionSupport.field_e);
          SoftwareRasterizer.intersectClip(1 + var9_int, 0, var10 + 1, param2 + var11);
          param8.drawAdditive(param5 + 1, -1 + param7, param3);
          param8.drawAdditive(param5 + 1, 1 + param7, param3);
          SoftwareRasterizer.restoreClip(MenuPageTransitionSupport.field_e);
          var9_intLifetime1 = -param6 + param8.field_o + param8.field_p + (param5 - param1);
          var10Lifetime1 = -param0 + (-param1 + (param5 + param8.field_o + param8.field_p));
          SoftwareRasterizer.intersectClip(var9_intLifetime1, var11 - param2, var10Lifetime1, 480);
          param8.drawAdditive(-1 + param5, -1 + param7, param3);
          param8.drawAdditive(-1 + param5, param7 + 1, param3);
          SoftwareRasterizer.restoreClip(MenuPageTransitionSupport.field_e);
          SoftwareRasterizer.intersectClip(var9_intLifetime1 + 1, var11 - param2, var10Lifetime1 + 1, 480);
          param8.drawAdditive(1 + param5, param7 - 1, param3);
          param8.drawAdditive(1 + param5, param7 + 1, param3);
          SoftwareRasterizer.restoreClip(MenuPageTransitionSupport.field_e);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "hb.E(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ')');
        }
    }

    final static void sleepMillis(long param0, int param1) {
        if (param0 <= 0L) {
          return;
        }
        if (param1 < 93) {
          return;
        }
        if (0L == param0 % 10L) {
          IntrusiveDequeCursor.sleepIgnoringInterrupts(param0 - 1L, -25680);
          IntrusiveDequeCursor.sleepIgnoringInterrupts(1L, -25680);
        } else {
          IntrusiveDequeCursor.sleepIgnoringInterrupts(param0, -25680);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 < 98) {
          field_b = (String) null;
        }
        field_b = null;
    }

    static {
        field_b = "Loading sound effects";
    }
}
