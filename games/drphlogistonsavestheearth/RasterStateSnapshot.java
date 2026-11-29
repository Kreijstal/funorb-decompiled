/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class RasterStateSnapshot extends IntrusiveNode {
    int field_j;
    int field_k;
    static int field_h;
    static String field_q;
    static IndexedSprite[] field_l;
    static IndexedSprite[] field_t;
    int field_o;
    static IndexedSprite field_m;
    int field_r;
    static int field_n;
    int field_u;
    int field_s;
    static String field_p;
    int[] field_i;

    final static void switchGameMenuPage(int param0, boolean param1, int param2) {
        if (param0 > -40) {
          return;
        }
        ValidationIndicatorPainter.field_b = 0;
        GouraudRasterizer.field_d = param2;
        if (GouraudRasterizer.field_d >= 0) {
          ClientFrameQueues.field_a[GouraudRasterizer.field_d].initializeMenuPageSelection(param1, (byte) 89);
        }
        if (0 == GouraudRasterizer.field_d) {
          ByteArrayPoolSupport.switchMusicTrack(-1, true, PasswordValidator.field_q);
        } else {
          if (GouraudRasterizer.field_d == -2) {
            ByteArrayPoolSupport.switchMusicTrack(-1, true, PasswordValidator.field_q);
          }
        }
        if (GouraudRasterizer.field_d != 11) {
          return;
        }
        ProxyAuthenticationRequiredException.field_c = false;
    }

    final static boolean pollClientSocketConnection(boolean param0, boolean param1) {
        try {
          long dupTemp$0 = 0L;
          int stackIn_10_0 = 0;
          Throwable decompiledCaughtException = null;
          IOException var2 = null;
          BitPacketBuffer var4 = null;
          BitPacketBuffer var5 = null;
          if (null == CachedArchiveSource.field_q) {
            CachedArchiveSource.field_q = DraggableWidgetContainer.field_I.requestDirectSocket(TrackedSoundEffect.field_n, TextFieldValidator.field_o, 105);
          }
          if (CachedArchiveSource.field_q.status == 0) {
            return false;
          }
          dupTemp$0 = InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false);
          ParticleTrail.field_e = dupTemp$0;
          StandardContentDialog.field_rb = dupTemp$0;
          if (CachedArchiveSource.field_q.status != 1) {
            MarkerSliderWidget.field_O = AppletSessionSupport.field_b;
          } else {
            try {
              PendingPayloadRequest.field_j = new BufferedSocket((java.net.Socket) (CachedArchiveSource.field_q.result), DraggableWidgetContainer.field_I);
              var4 = LabeledWidgetContainer.field_N;
              var5 = var4;
              WhirlpoolHasher.field_p.position = 0;
              stackIn_10_0 = (!param1) ? -1 : -2;
              DefaultTextWidgetRenderer.field_q = stackIn_10_0;
              BranchingArcEffect.field_l = stackIn_10_0;
              field_h = stackIn_10_0;
              var5.position = 0;
              MarkerSliderWidget.field_O = ActCompletionArtwork.field_b;
              FullscreenFocusCanvas.writeClientVersionHeader(ValidationStatusWidget.field_W, ArchiveRequest.field_v, 26800, DebouncedFieldValidator.field_e, WhirlpoolHasher.field_p);
              OutgoingClientTraffic.flushOutgoingClientPackets(-1, 14656);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = (IOException) (Object) decompiledCaughtException;
              MarkerSliderWidget.field_O = AppletSessionSupport.field_b;
              if (!param0) {
                return false;
              }
              CachedArchiveSource.field_q = null;
              return true;
            }
          }
          if (!param0) {
            return false;
          }
          CachedArchiveSource.field_q = null;
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void captureRasterState(int param0, int[] param1, int param2, int param3, byte param4, int param5, int param6, int param7) {
        try {
          this.field_k = param7;
          this.field_j = param6;
          this.field_s = param0;
          this.field_i = param1;
          this.field_o = param2;
          this.field_r = param3;
          this.field_u = param5;
          if (param4 < 24) {
            RasterStateSnapshot.switchGameMenuPage(41, false, 105);
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ek.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final static void disposeAudioOutputs(int param0) {
        if (null != StandardContentDialog.field_sb) {
          StandardContentDialog.field_sb.dispose();
          if (param0 == -2) {
            if (ModalDialogHost.field_J != null) {
              ModalDialogHost.field_J.dispose();
            }
            return;
          }
          return;
        }
        if (param0 == -2) {
          if (ModalDialogHost.field_J != null) {
            ModalDialogHost.field_J.dispose();
          }
          return;
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_l = null;
        field_t = null;
        field_q = null;
        field_m = null;
        int var1 = -81 % ((param0 + 57) / 45);
        field_p = null;
    }

    RasterStateSnapshot() {
    }

    static {
        field_n = -1;
        field_h = -1;
        field_p = "to over <%0> great games";
        field_q = "World <%0>, Stage <%1>";
    }
}
