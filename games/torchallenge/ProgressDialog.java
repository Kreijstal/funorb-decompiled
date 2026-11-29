/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProgressDialog extends ResizableModalDialog {
    private boolean field_ib;
    private String field_fb;
    private boolean field_cb;
    static Sprite[] field_eb;
    static int[] field_db;
    static int[] field_gb;
    private StripedProgressWidget field_bb;
    private String field_hb;

    final void freezeNormalProgressAnimation(int param0) {
        this.field_cb = true;
        this.field_bb.field_L = false;
        if (param0 != 100) {
          ProgressDialog.releaseDeclaredStaticReferences(118);
        }
    }

    ProgressDialog(ModalDialogHost param0, String param1) {
        super(param0, 300, 120);
        int var3_int = 0;
        try {
          this.field_hb = param1;
          if (null != this.field_hb) {
            var3_int = MusicPatchNode.field_H.textHeight(this.field_hb, 260, MusicPatchNode.field_H.field_x);
            this.setCenteredSize(0, 150 + var3_int, 300);
          }
          this.field_bb = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_cb = false;
          this.field_ib = false;
          this.field_bb.field_L = true;
          this.addChild(0, this.field_bb);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "pe.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_gb = null;
        field_db = null;
        if (param0 != 4210752) {
          return;
        }
        field_eb = null;
    }

    final void setProgress(boolean param0, String param1, float param2, boolean param3) {
        RuntimeException var5 = null;
        boolean stackIn_5_1 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != this.field_ib) {
            stackIn_5_1 = (param0);
            this.field_ib = stackIn_5_1;
            if (this.field_ib) {
              this.field_bb.setColours(23927, 8405024, 4210752);
              this.field_bb.field_L = true;
            } else {
              this.field_bb.setColours(23927, 2113632, 4210752);
              if (this.field_cb) {
                this.field_bb.field_L = false;
              }
            }
          }
          this.field_bb.field_A = (int)(65536.0f * (param2 / 100.0f));
          this.field_fb = param1;
          if (!param3) {
            return;
          }
          ProgressDialog.fillIncomingPacketBuffer((byte) 25, -36);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("pe.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawDialogBackground(int param0, int param1, int param2) {
        super.drawDialogBackground(param0, param1, param2);
        MusicPatchNode.field_H.drawCentred(this.field_fb, (this.field_p >> 1) + param2, 103 + param1, 16777215, -1);
        if (this.field_hb != null) {
          SoftwareRasterizer.drawHorizontalLine(20 + param2, 120 + (param1 - 7), 260, 8421504);
          MusicPatchNode.field_H.drawParagraph(this.field_hb, 20 + param2, 8 + param1 + 120, 260, 100, 16777215, -1, 1, 0, MusicPatchNode.field_H.field_x);
        }
    }

    final static ResourceArchive openCachedGameArchive(int param0, int param1) {
        if (param1 != -1) {
          return (ResourceArchive) null;
        }
        return PcmOutputWorker.createResourceArchiveWithDiskCache(param0, true, 1, (byte) 95, false, false);
    }

    final static boolean fillIncomingPacketBuffer(byte param0, int param1) {
        try {
          if (!(ClientTimingAndPacketState.field_b.position < param1)) {
            return true;
          }
          if (param0 < 58) {
            field_gb = (int[]) null;
          }
          if (null == MenuFontResources.field_a) {
            return false;
          }
          int var2_int = MenuFontResources.field_a.availableBytes(0);
          if (var2_int > 0) {
            if (!(-ClientTimingAndPacketState.field_b.position + param1 >= var2_int)) {
              var2_int = param1 - ClientTimingAndPacketState.field_b.position;
            }
            MenuFontResources.field_a.readFully(-1, ClientTimingAndPacketState.field_b.position, var2_int, ClientTimingAndPacketState.field_b.payload);
            LoginAndClientSupport.field_e = ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
            ClientTimingAndPacketState.field_b.position = ClientTimingAndPacketState.field_b.position + var2_int;
            if (!(param1 <= ClientTimingAndPacketState.field_b.position)) {
              return false;
            }
            ClientTimingAndPacketState.field_b.position = 0;
            return true;
          }
          try {
            if (false) throw (IOException) null;
            if (var2_int >= 0 &&
              ProxySocketConnector.getIncomingPacketIdleMillis(106) <= 30000L) {
              return false;
            }
            GameSocketAndScoreSupport.closeGameSocket(-111);
          } catch (IOException iOException) {
            GameSocketAndScoreSupport.closeGameSocket(-93);
          }
          return false;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
    }
}
