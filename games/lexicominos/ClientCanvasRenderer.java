/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientCanvasRenderer {
    static int field_c;
    static String field_b;
    static ResourceArchive field_a;

    final static void writeHighScoreSubmission(PendingHighScoreSubmission param0, int param1, int param2) {
        int var4 = 0;
        int var5 = 0;
        int var6 = Lexicominos.field_L ? 1 : 0;
        BitPacketBuffer var7 = SpriteGeometry.field_q;
        BitPacketBuffer var8 = var7;
        if (param2 <= 71) {
          return;
        }
        try {
          var8.writeCipheredByte(param1, 0);
          var8.position = var8.position + 1;
          var4 = var8.position;
          var8.writeByte(1, -1);
          var8.writeShort(96, param0.field_j);
          var8.writeShort(105, param0.field_k);
          var8.writeShort(111, param0.field_l);
          var8.writeInt(param0.field_i, -32287);
          var8.writeInt(param0.field_q, -32287);
          var8.writeInt(param0.field_o, -32287);
          var8.writeInt(param0.field_s, -32287);
          var8.writeByte(param0.field_m.length, -1);
          for (var5 = 0; param0.field_m.length > var5; var5++) {
            var7.writeInt(param0.field_m[var5], -32287);
          }
          var8.appendCrc32(var4, (byte) 29);
          var8.backpatchByteLength(-var4 + var8.position, (byte) -124);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "ga.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void drawClientCanvas(byte param0, boolean param1, java.awt.Canvas param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Lexicominos.field_L ? 1 : 0;
        try {
          if (PacketBuffer.field_i >= 10) {
            if (SliderWidgetPainter.hasStartupLogoIntroElapsed(23440)) {
              if (IntrusiveDequeCursor.field_g != 0) {
                HyperlinkWidgetPainter.drawLoadingFrame(param0 - 126, param2);
              } else {
                PendingPayloadRequest.drawAccountOverlay(param1, false, param0 + 49);
                ClientRasterPresenter.drawRasterToCanvas(0, param2, 0, (byte) -128);
              }
            } else {
              SoftwareRasterizer.clearRaster();
              FullscreenFocusCanvas.drawStartupLogoSequence(320, 150, 240);
              ClientRasterPresenter.drawRasterToCanvas(0, param2, 0, (byte) -128);
            }
          } else {
            var3_int = 0;
            if (SectorCacheStore.field_b) {
              SectorCacheStore.field_b = false;
              var3_int = 1;
            }
            StartupProgressRenderer.drawStartupProgressBar(ImageProducerRasterBuffer.getInitialLoadingPercent((byte) 92), (byte) -90, DefaultTextWidgetRenderer.getStartupLoadingLabel((byte) 94), var3_int != 0, CheckboxWidget.field_E);
          }
          if (param0 == 57) {
            return;
          }
          field_b = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("ga.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static void showAccountEntryPanel(int param0) {
        if (param0 != 0) {
          return;
        }
        PasswordFieldPainter.field_x.replaceContent(123, new GuestPlayConfirmationForm());
    }

    public static void clearCanvasSupportReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != 0) {
          java.awt.Canvas var2 = (java.awt.Canvas) null;
          ClientCanvasRenderer.drawClientCanvasWithIntGuard(-81, true, (java.awt.Canvas) null);
        }
    }

    static {
        field_c = 0;
        field_b = "GAME OVER";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void drawClientCanvasWithIntGuard(int param0, boolean param1, java.awt.Canvas param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Lexicominos.field_L ? 1 : 0;
        try {
          if (PacketBuffer.field_i >= 10) {
            if (SliderWidgetPainter.hasStartupLogoIntroElapsed(23440)) {
              if (IntrusiveDequeCursor.field_g != 0) {
                HyperlinkWidgetPainter.drawLoadingFrame(param0 - 126, param2);
              } else {
                PendingPayloadRequest.drawAccountOverlay(param1, false, param0 + 49);
                ClientRasterPresenter.drawRasterToCanvas(0, param2, 0, (byte) -128);
              }
            } else {
              SoftwareRasterizer.clearRaster();
              FullscreenFocusCanvas.drawStartupLogoSequence(320, 150, 240);
              ClientRasterPresenter.drawRasterToCanvas(0, param2, 0, (byte) -128);
            }
          } else {
            var3_int = 0;
            if (SectorCacheStore.field_b) {
              SectorCacheStore.field_b = false;
              var3_int = 1;
            }
            StartupProgressRenderer.drawStartupProgressBar(ImageProducerRasterBuffer.getInitialLoadingPercent((byte) 92), (byte) -90, DefaultTextWidgetRenderer.getStartupLoadingLabel((byte) 94), var3_int != 0, CheckboxWidget.field_E);
          }
          if (param0 == 57) {
            return;
          }
          field_b = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("ga.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }
}
