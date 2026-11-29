/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ImageProducerRasterBuffer extends AwtRasterBuffer implements java.awt.image.ImageProducer, java.awt.image.ImageObserver {
    static LobbyWidget field_l;
    private java.awt.image.ImageConsumer field_m;
    static int field_n;
    static volatile int field_o;
    private java.awt.image.ColorModel field_k;

    public static void clearDeclaredStaticReferences(int param0) {
        field_l = null;
        int var1 = -63 % ((param0 + 32) / 55);
    }

    final void initialize(java.awt.Component param0, int param1, int param2, int param3) {
        try {
          this.field_e = param3;
          int var5_int = -68 % ((param1 - 16) / 60);
          this.field_b = new int[param2 * param3 + 1];
          this.field_i = param2;
          this.field_k = (java.awt.image.ColorModel) ((Object) new java.awt.image.DirectColorModel(32, 16711680, 65280, 255));
          this.field_j = param0.createImage((java.awt.image.ImageProducer) (this));
          this.publishPixelsToConsumer(126);
          param0.prepareImage(this.field_j, (java.awt.image.ImageObserver) (this));
          this.publishPixelsToConsumer(125);
          param0.prepareImage(this.field_j, (java.awt.image.ImageObserver) (this));
          this.publishPixelsToConsumer(98);
          param0.prepareImage(this.field_j, (java.awt.image.ImageObserver) (this));
          this.setAsRasterTarget(48);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "si.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public final synchronized void removeConsumer(java.awt.image.ImageConsumer param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != this.field_m) {
            return;
          }
          this.field_m = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("si.removeConsumer(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void closeLobbySocket(int param0) {
        if (param0 != 65280) {
          return;
        }
        if (ArchiveIndex.field_a != null) {
          ArchiveIndex.field_a.close(-1);
          ArchiveIndex.field_a = null;
        }
    }

    final void drawImage(int param0, int param1, java.awt.Graphics param2, int param3) {
        try {
          this.publishPixelsToConsumer(118);
          if (param1 != 12105912) {
            ImageProducerRasterBuffer.clearDeclaredStaticReferences(65);
          }
          param2.drawImage(this.field_j, param0, param3, (java.awt.image.ImageObserver) (this));
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "si.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static String getLoginPasswordText(int param0) {
        if (DelegatingCanvas.field_a == LobbyWidget.field_ub) {
          return NumericDateInputWidget.field_Q;
        }
        if (param0 != 1633075718) {
          return (String) null;
        }
        return ViewportSizingController.field_a;
    }

    public final void requestTopDownLeftRightResend(java.awt.image.ImageConsumer param0) {
    }

    final static void writeLobbyTableOptions(int param0, int param1) {
        BitPacketBuffer var2 = EditableTextField.field_U;
        var2.writeCipheredByte(param1, -68);
        var2.position = var2.position + 1;
        int var3 = -54 % ((param0 - 63) / 36);
        int var4 = var2.position;
        var2.writeByte(5, (byte) -79);
        var2.writeByte(LobbyScrollbar.field_Rb.field_hc, (byte) 66);
        int var5 = (LobbyScrollbar.field_Rb.field_Mb << 6) + LobbyScrollbar.field_Rb.field_ic;
        var2.writeByte(var5, (byte) -62);
        var2.writeBytes(LobbyScrollbar.field_Rb.field_sc, (byte) -45, 0, LobbyScrollbar.field_Rb.field_sc.length);
        var2.backpatchByteLength(var2.position - var4, -1);
    }

    public final void startProduction(java.awt.image.ImageConsumer param0) {
        try {
          this.addConsumer(param0);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "si.startProduction(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    private final synchronized void publishPixelsToConsumer(int param0) {
        if (param0 < 97) {
          ImageProducerRasterBuffer.readChatAvailabilityReply((byte) 127);
          if (null != this.field_m) {
            this.field_m.setPixels(0, 0, this.field_e, this.field_i, this.field_k, this.field_b, 0, this.field_e);
            this.field_m.imageComplete(2);
            return;
          }
          return;
        }
        if (null != this.field_m) {
          this.field_m.setPixels(0, 0, this.field_e, this.field_i, this.field_k, this.field_b, 0, this.field_e);
          this.field_m.imageComplete(2);
          return;
        }
    }

    public final boolean imageUpdate(java.awt.Image param0, int param1, int param2, int param3, int param4, int param5) {
        RuntimeException var7 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_4_0 = var7;
          stackIn_4_1 = new StringBuilder().append("si.imageUpdate(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public final synchronized boolean isConsumer(java.awt.image.ImageConsumer param0) {
        return param0 == this.field_m;
    }

    final static void readChatAvailabilityReply(byte param0) {
        if (param0 < -52) {
          LobbyChatMenuState.field_b = false;
          NanoFrameTimer.field_o = GameConnectionStage.field_h.readUnsignedByte(-122) == 0 ? true : false;
          return;
        }
        field_n = -122;
        LobbyChatMenuState.field_b = false;
        NanoFrameTimer.field_o = GameConnectionStage.field_h.readUnsignedByte(-122) == 0 ? true : false;
    }

    public final synchronized void addConsumer(java.awt.image.ImageConsumer param0) {
        try {
          this.field_m = param0;
          param0.setDimensions(this.field_e, this.field_i);
          param0.setProperties((Hashtable) null);
          param0.setColorModel(this.field_k);
          param0.setHints(14);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "si.addConsumer(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    ImageProducerRasterBuffer() {
    }

    static {
        field_o = 0;
    }
}
