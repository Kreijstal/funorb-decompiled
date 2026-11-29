/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ImageProducerRasterBuffer extends AwtRasterBuffer implements java.awt.image.ImageProducer, java.awt.image.ImageObserver {
    private java.awt.image.ColorModel field_j;
    static String field_i;
    private java.awt.image.ImageConsumer field_k;
    static int field_m;
    static int field_l;
    static IntrusiveDeque field_n;

    final void drawImage(java.awt.Graphics param0, int param1, int param2, byte param3) {
        try {
          if (param3 < 19) {
            java.awt.Component var6 = (java.awt.Component) null;
            this.initialize((java.awt.Component) null, 87, -48, 10);
          }
          this.publishPixelsToConsumer((byte) -112);
          param0.drawImage(this.field_b, param2, param1, (java.awt.image.ImageObserver) (this));
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bj.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          field_n = (IntrusiveDeque) null;
          field_i = null;
          field_n = null;
          return;
        }
        field_i = null;
        field_n = null;
    }

    final void initialize(java.awt.Component param0, int param1, int param2, int param3) {
        this.field_g = new int[param1 * param2 + 1];
        this.field_h = param1;
        this.field_f = param2;
        this.field_j = (java.awt.image.ColorModel) ((Object) new java.awt.image.DirectColorModel(32, 16711680, 65280, 255));
        this.field_b = param0.createImage((java.awt.image.ImageProducer) (this));
        this.publishPixelsToConsumer((byte) -112);
        param0.prepareImage(this.field_b, (java.awt.image.ImageObserver) (this));
        if (param3 > -72) {
          return;
        }
        try {
          this.publishPixelsToConsumer((byte) -112);
          param0.prepareImage(this.field_b, (java.awt.image.ImageObserver) (this));
          this.publishPixelsToConsumer((byte) -112);
          param0.prepareImage(this.field_b, (java.awt.image.ImageObserver) (this));
          this.setAsRasterTarget((byte) 74);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bj.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void queueReflectionCheckReplies(byte param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        var3 = fleas.field_A ? 1 : 0;
        try {
          var1 = OutgoingPacketState.field_b;
          while (ByteStorage.isPendingReflectionCheckReady(-101)) {
            var1.writeCipheredByte(8, 8);
            fieldTemp$0 = var1.position + 1;
            var1.position = var1.position + 1;
            var2 = fieldTemp$0;
            PcmOutputWorker.writeReadyReflectionCheckResults(var1, false);
            OutgoingPacketState.field_b.backpatchByteLength((byte) -80, var1.position - var2);
          }
          if (param0 == -41) {
            return;
          }
          ImageProducerRasterBuffer.queueReflectionCheckReplies((byte) -119);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1_ref), "bj.K(" + param0 + ')');
        }
    }

    ImageProducerRasterBuffer() {
    }

    final static EmailValidationError validateEmailDomainLabel(int param0, String param1) {
        int var3 = 0;
        int var2_int = 0;
        int var4 = 0;
        int var5 = 0;
        EmailValidationError stackIn_3_0 = null;
        EmailValidationError stackIn_6_0 = null;
        EmailValidationError stackIn_15_0 = null;
        EmailValidationError stackIn_19_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var5 = fleas.field_A ? 1 : 0;
        try {
          var2_int = param1.length();
          if (var2_int == 0) {
            stackIn_3_0 = AlphaWidgetContainer.field_H;
            return stackIn_3_0;
          }
          if (~var2_int < param0) {
            stackIn_6_0 = RankingRequest.field_i;
            return stackIn_6_0;
          }
          for (var3 = 0; var2_int > var3; var3++) {
            var4 = param1.charAt(var3);
            if (var4 == 45) {
              if (var3 == 0 ||
                var3 == -1 + var2_int) {
                stackIn_15_0 = ValidationStatusIcon.field_M;
                return stackIn_15_0;
              }
            } else {
              if (RecentAwardUnlock.field_j.indexOf(var4) == -1) {
                stackIn_19_0 = ValidationStatusIcon.field_M;
                return stackIn_19_0;
              }
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("bj.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    public final void requestTopDownLeftRightResend(java.awt.image.ImageConsumer param0) {
    }

    public final synchronized void removeConsumer(java.awt.image.ImageConsumer param0) {
        try {
          if (this.field_k == param0) {
            this.field_k = null;
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bj.removeConsumer(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized boolean isConsumer(java.awt.image.ImageConsumer param0) {
        return this.field_k == param0;
    }

    final static void setAppletStartupMarker(int param0, java.applet.Applet param1) {
        String var2 = null;
        String var3 = null;
        long var4 = 0L;
        if (param0 != 14) {
          return;
        }
        try {
          DropTargetWidgetContainer.field_G = true;
          var2 = "tuhstatbut";
          var3 = "rvnadlm";
          var4 = -1L;
          AppletCookieSupport.writeBrowserCookie(var3, var4, 0, param1, var2);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bj.J(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final synchronized void publishPixelsToConsumer(byte param0) {
        if (param0 != -112) {
          return;
        }
        if (this.field_k == null) {
          return;
        }
        this.field_k.setPixels(0, 0, this.field_h, this.field_f, this.field_j, this.field_g, 0, this.field_h);
        this.field_k.imageComplete(2);
    }

    public final void startProduction(java.awt.image.ImageConsumer param0) {
        try {
          this.addConsumer(param0);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bj.startProduction(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void addConsumer(java.awt.image.ImageConsumer param0) {
        try {
          this.field_k = param0;
          param0.setDimensions(this.field_h, this.field_f);
          param0.setProperties((Hashtable) null);
          param0.setColorModel(this.field_j);
          param0.setHints(14);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bj.addConsumer(" + (param0 != null ? "{...}" : "null") + ')');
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
          stackIn_4_1 = new StringBuilder().append("bj.imageUpdate(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    static {
        field_m = 0;
        field_l = 9;
        field_i = "Your email address is used to identify this account";
    }
}
