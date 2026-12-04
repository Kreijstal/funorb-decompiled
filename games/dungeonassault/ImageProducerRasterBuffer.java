/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ImageProducerRasterBuffer extends AwtRasterBuffer implements java.awt.image.ImageProducer, java.awt.image.ImageObserver {
    private java.awt.image.ColorModel field_l;
    static SpriteAnimation field_j;
    static PlatformTask field_m;
    static RgbSprite field_k;
    static String field_q;
    static String field_i;
    static PlatformTaskDispatcher field_o;
    static ResourceArchive field_p;
    private java.awt.image.ImageConsumer field_n;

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
          stackIn_4_1 = new StringBuilder().append("kf.imageUpdate(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static int getMenuOptionWidth(int param0, int param1, int param2) {
        if (param2 > -75) {
          return -59;
        }
        return 30;
    }

    public static void clearStaticReferences(boolean param0) {
        field_q = null;
        if (!param0) {
          field_k = null;
          field_j = null;
          field_i = null;
          field_o = null;
          field_p = null;
          field_m = null;
          return;
        }
        field_j = (SpriteAnimation) null;
        field_k = null;
        field_j = null;
        field_i = null;
        field_o = null;
        field_p = null;
        field_m = null;
    }

    public final void requestTopDownLeftRightResend(java.awt.image.ImageConsumer param0) {
    }

    public final void startProduction(java.awt.image.ImageConsumer param0) {
        try {
          this.addConsumer(param0);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "kf.startProduction(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void addConsumer(java.awt.image.ImageConsumer param0) {
        try {
          this.field_n = param0;
          param0.setDimensions(this.field_b, this.field_f);
          param0.setProperties((Hashtable) null);
          param0.setColorModel(this.field_l);
          param0.setHints(14);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "kf.addConsumer(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized boolean isConsumer(java.awt.image.ImageConsumer param0) {
        return param0 == this.field_n;
    }

    private final synchronized void publishPixelsToConsumer(int param0) {
        if (this.field_n == null) {
          return;
        }
        this.field_n.setPixels(param0, 0, this.field_b, this.field_f, this.field_l, this.field_g, 0, this.field_b);
        this.field_n.imageComplete(2);
    }

    public final synchronized void removeConsumer(java.awt.image.ImageConsumer param0) {
        try {
          if (param0 == this.field_n) {
            this.field_n = null;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "kf.removeConsumer(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawImage(int param0, boolean param1, java.awt.Graphics param2, int param3) {
        try {
          this.publishPixelsToConsumer(0);
          param2.drawImage(this.field_a, param0, param3, (java.awt.image.ImageObserver) (this));
          if (!param1) {
            java.awt.Graphics var6 = (java.awt.Graphics) null;
            this.drawImage(-93, true, (java.awt.Graphics) null, -124);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "kf.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final void initialize(byte param0, java.awt.Component param1, int param2, int param3) {
        try {
          this.field_b = param3;
          this.field_f = param2;
          this.field_g = new int[param3 * param2 + 1];
          this.field_l = (java.awt.image.ColorModel) ((Object) new java.awt.image.DirectColorModel(32, 16711680, 65280, 255));
          this.field_a = param1.createImage((java.awt.image.ImageProducer) (this));
          this.publishPixelsToConsumer(0);
          param1.prepareImage(this.field_a, (java.awt.image.ImageObserver) (this));
          this.publishPixelsToConsumer(0);
          param1.prepareImage(this.field_a, (java.awt.image.ImageObserver) (this));
          int var5_int = -26 % ((-15 - param0) / 33);
          this.publishPixelsToConsumer(0);
          param1.prepareImage(this.field_a, (java.awt.image.ImageObserver) (this));
          this.setAsRasterTarget(true);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "kf.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    ImageProducerRasterBuffer() {
    }

    static {
        field_q = "Hell Beast";
        field_i = "Sorceress";
    }
}
