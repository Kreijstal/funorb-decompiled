/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AsyncUrlDownload implements Runnable {
    private PlatformTaskDispatcher field_i;
    private PlatformTask field_h;
    private PlatformTask field_a;
    static LoginDialogSupport field_b;
    private int field_d;
    private PacketBuffer field_e;
    private PlatformTask field_f;
    private DataInputStream field_g;
    private java.net.URL field_c;

    final static void readPackedScoreRow(byte param0, PacketBuffer param1) {
        int var2_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var2_intLifetime1;
        int var2_intLifetime2;
        try {
          ClientInputAndNoticeResources.field_f = param1.readUnsignedShort(98203176) << 5;
          var2_int = param1.readUnsignedByte((byte) 90);
          ClientInputAndNoticeResources.field_f = ClientInputAndNoticeResources.field_f + (var2_int >> 3);
          TextHotspotBounds.field_l = (var2_int & 7) << 18;
          TextHotspotBounds.field_l = TextHotspotBounds.field_l + (param1.readUnsignedShort(98203176) << 2);
          var2_intLifetime1 = param1.readUnsignedByte((byte) 90);
          SavedAchievementState.field_b = (var2_intLifetime1 & 63) << 15;
          TextHotspotBounds.field_l = TextHotspotBounds.field_l + (var2_intLifetime1 >> 6);
          SavedAchievementState.field_b = SavedAchievementState.field_b + (param1.readUnsignedByte((byte) 90) << 7);
          var2_intLifetime2 = param1.readUnsignedByte((byte) 90);
          SavedAchievementState.field_b = SavedAchievementState.field_b + (var2_intLifetime2 >> 1);
          LabeledWidgetContainer.field_E = (var2_intLifetime2 & 1) << 16;
          LabeledWidgetContainer.field_E = LabeledWidgetContainer.field_E + param1.readUnsignedShort(param0 + 98203261);
          if (param0 != -85) {
            field_b = (LoginDialogSupport) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_5_0 = var2;
          stackIn_5_1 = new StringBuilder().append("uj.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final static void shutdownClientServices(byte param0) {
        DefencePlayerState.exitFullscreen(true);
        if (null != GameAppletShell.field_f) {
          ContentTransitionDialog.detachCanvasInputListeners(GameAppletShell.field_f, 106);
        }
        ClientInputAndNoticeResources.clearSharedInputHandler(-82);
        IntrusiveDequeCursor.clearKeyboardInputReference(-100);
        IntHashTable.closeArchiveServices(109);
        if (AsyncUrlDownload.hasUsableGameConnection((byte) -36)) {
          GameOutputPacketState.field_b.writeCipheredByte(1, -53);
          ClientNetworkPump.flushOutgoingGamePackets(0, -1);
        }
        GameSocketAndNoticeTextSupport.closeGameSocket(106);
        if (param0 != 63) {
          AsyncUrlDownload.clearStaticReferences(33);
        }
    }

    public final void run() {
        try {
          int var1_int = 0;
          Object var1 = null;
          Throwable var2 = null;
          int var4 = 0;
          Throwable decompiledCaughtException = null;
          Object var2_ref = null;
          var4 = OrbDefence.field_D ? 1 : 0;
          try {
            while (this.field_e.payload.length > this.field_e.position) {
              var1_int = this.field_g.read(this.field_e.payload, this.field_e.position, this.field_e.payload.length - this.field_e.position);
              if (var1_int >= 0) {
                this.field_e.position = this.field_e.position + var1_int;
                continue;
              }
              break;
            }
            if (this.field_e.payload.length == this.field_e.position) {
              throw AsyncUrlDownload.<RuntimeException>throwUnchecked(new Exception("HG1: " + this.field_e.payload.length + " " + this.field_c));
            }
            var1 = this;
            synchronized (var1) {
              this.finalize();
              this.field_d = 3;
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (Exception) (Object) decompiledCaughtException;
            var2_ref = this;
            synchronized (var2_ref) {
              this.finalize();
              this.field_d = this.field_d + 1;
            }
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static java.applet.Applet getActiveApplet(byte param0) {
        if (param0 != -120) {
          AsyncUrlDownload.getActiveApplet((byte) 89);
        }
        if (PendingValueRequest.field_j != null) {
          return PendingValueRequest.field_j;
        }
        return (java.applet.Applet) ((Object) AppletRuntimeState.field_b);
    }

    final static boolean pollIncomingGamePacket(int[] param0, int param1) {
        int var6_int = 0;
        int var7 = 0;
        RuntimeException stackIn_38_0 = null;
        StringBuilder stackIn_38_1 = null;
        String stackIn_39_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        long var3 = 0L;
        TimedIncomingPacket var5_ref_hc = null;
        int var5 = 0;
        TimedIncomingPacket var6 = null;
        int var8 = 0;
        var8 = OrbDefence.field_D ? 1 : 0;
        try {
          if (Bzip2State.field_r != ProgressMessageDialog.field_bb) {
            return false;
          }
          var2_int = 28 / ((param1 - 65) / 36);
          var3 = ClientClockAndIntroState.correctedCurrentTimeMillis(125);
          if (0 != TrackedSoundEffect.field_i &&
            PendingBinarySubmission.field_i < 0) {
            var5_ref_hc = (TimedIncomingPacket) (CrossfadingMidiPcmStream.field_q.beginForward((byte) 121));
            if (var5_ref_hc != null &&
              var5_ref_hc.field_h < var3) {
              var5_ref_hc.unlink(57);
              GameAppletShell.field_c = var5_ref_hc.field_m.length;
              NetworkArchiveRequest.field_t.position = 0;
              for (var6_int = 0; var6_int < GameAppletShell.field_c; var6_int++) {
                NetworkArchiveRequest.field_t.payload[var6_int] = var5_ref_hc.field_m[var6_int];
              }
              AppletSessionCookieSupport.field_c = GameReadinessSupport.field_b;
              GameReadinessSupport.field_b = GamePacketAndEffectsSupport.field_d;
              GamePacketAndEffectsSupport.field_d = CircularSliderPainter.field_l;
              CircularSliderPainter.field_l = var5_ref_hc.field_g;
              return true;
            }
          }
          while (true) {
            if (PendingBinarySubmission.field_i < 0) {
              NetworkArchiveRequest.field_t.position = 0;
              if (!AccountRequestState.tryReadIncomingBytes(true, 1)) {
                return false;
              }
              PendingBinarySubmission.field_i = NetworkArchiveRequest.field_t.readCipheredByte(-75);
              NetworkArchiveRequest.field_t.position = 0;
              GameAppletShell.field_c = param0[PendingBinarySubmission.field_i];
            }
            if (!GamePacketAndEffectsSupport.hasCompleteIncomingPacket(-106)) {
              return false;
            }
            if (TrackedSoundEffect.field_i == 0) {
              AppletSessionCookieSupport.field_c = GameReadinessSupport.field_b;
              GameReadinessSupport.field_b = GamePacketAndEffectsSupport.field_d;
              GamePacketAndEffectsSupport.field_d = CircularSliderPainter.field_l;
              CircularSliderPainter.field_l = PendingBinarySubmission.field_i;
              PendingBinarySubmission.field_i = -1;
              return true;
            }
            var5 = TrackedSoundEffect.field_i;
            if (SpriteGeometry.field_q != 0.0) {
              var5 = (int)((double)var5 + GameConnectionPhase.field_f.nextGaussian() * SpriteGeometry.field_q);
              if (var5 < 0) {
                var5 = 0;
              }
            }
            var6 = new TimedIncomingPacket(var3 + (long)var5, PendingBinarySubmission.field_i, new byte[GameAppletShell.field_c]);
            for (var7 = 0; var7 < GameAppletShell.field_c; var7++) {
              var6.field_m[var7] = NetworkArchiveRequest.field_t.payload[var7];
            }
            CrossfadingMidiPcmStream.field_q.addLast(-97, var6);
            PendingBinarySubmission.field_i = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_38_0 = var2;
          stackIn_38_1 = new StringBuilder().append("uj.G(");
          if (param0 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param1).append(')').toString());
        }
    }

    final PacketBuffer getDownloadedResponse(int param0) {
        if (this.field_d == 3) {
          return this.field_e;
        }
        if (param0 == 5) {
          return null;
        }
        return (PacketBuffer) null;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != 0) {
          AsyncUrlDownload.clearStaticReferences(113);
        }
    }

    private final static boolean hasUsableGameConnection(byte param0) {
        boolean stackIn_6_0 = false;
        if (param0 != -36) {
          field_b = (LoginDialogSupport) null;
        }
        stackIn_6_0 = (GameSocketState.field_d != null) && (ProgressMessageDialog.field_bb.acceptsGameConnectionTraffic((byte) 74));
        return stackIn_6_0;
    }

    protected final void finalize() {
        if (null != this.field_a) {
          if (this.field_a.result != null) {
            try {
              ((DataInputStream) (this.field_a.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_a = null;
        }
        if (null != this.field_f) {
          if (this.field_f.result != null) {
            try {
              ((java.net.Socket) (this.field_f.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_f = null;
        }
        if (null != this.field_g) {
          try {
            this.field_g.close();
          } catch (Exception exception) {
          }
          this.field_g = null;
        }
        this.field_h = null;
    }

    final synchronized boolean pollDownloadCompletion(int param0) {
        Throwable decompiledCaughtException = null;
        IOException var2 = null;
        OutputStream var3 = null;
        java.net.Socket var4 = null;
        CharSequence var5 = null;
        if (this.field_d >= 2) {
          return true;
        }
        if (param0 >= -2) {
          this.field_a = (PlatformTask) null;
        }
        boolean decompiledFrameRemainder1 = true;
        if (0 == this.field_d) {
          if (this.field_a == null) {
            this.field_a = this.field_i.requestUrlStream(this.field_c, (byte) -49);
          }
          if (this.field_a.status == 0) {
            return false;
          }
          if (this.field_a.status != 1) {
            this.field_a = null;
            decompiledFrameRemainder1 = false;
          }
        }
        if (decompiledFrameRemainder1) {
          boolean decompiledFrameRemainder0 = true;
          if (this.field_d == 1) {
            if (null == this.field_f) {
              this.field_f = this.field_i.requestDirectSocket(443, 0, this.field_c.getHost());
            }
            if (this.field_f.status == 0) {
              return false;
            }
            if (this.field_f.status != 1) {
              this.field_f = null;
              decompiledFrameRemainder0 = false;
            }
          }
          if (decompiledFrameRemainder0) {
            if (null == this.field_g) {
              try {
                if (this.field_d == 0) {
                  this.field_g = (DataInputStream) (this.field_a.result);
                }
                if (this.field_d == 1) {
                  var4 = (java.net.Socket) (this.field_f.result);
                  var4.setSoTimeout(10000);
                  var3 = var4.getOutputStream();
                  var3.write(17);
                  var5 = (CharSequence) ((Object) ("JAGGRAB " + this.field_c.getFile() + "\n\n"));
                  var3.write(ValidatedTextField.encodeCp1252Bytes(true, var5));
                  this.field_g = new DataInputStream(var4.getInputStream());
                }
                this.field_e.position = 0;
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var2 = (IOException) (Object) decompiledCaughtException;
                this.finalize();
                this.field_d = this.field_d + 1;
              }
            }
            if (null == this.field_h) {
              this.field_h = this.field_i.requestThreadStart(314572800, 5, (Runnable) (this));
            }
            if (this.field_h.status == 0) {
              return false;
            }
            if (1 == this.field_h.status) {
              return false;
            }
            this.finalize();
          }
        }
        this.field_d = this.field_d + 1;
        return false;
    }

    AsyncUrlDownload(PlatformTaskDispatcher param0, java.net.URL param1, int param2) {
        try {
          this.field_i = param0;
          this.field_c = param1;
          this.field_e = new PacketBuffer(param2);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "uj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_b = new LoginDialogSupport();
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
