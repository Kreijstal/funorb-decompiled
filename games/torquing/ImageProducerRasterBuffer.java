/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ImageProducerRasterBuffer extends RasterBuffer implements java.awt.image.ImageProducer, java.awt.image.ImageObserver {
    private java.awt.image.ColorModel field_j;
    private java.awt.image.ImageConsumer field_k;
    static int field_i;

    final void initialize(java.awt.Component param0, byte param1, int param2, int param3) {
        try {
          this.field_d = new int[1 + param3 * param2];
          this.field_a = param2;
          this.field_g = param3;
          this.field_j = (java.awt.image.ColorModel) ((Object) new java.awt.image.DirectColorModel(32, 16711680, 65280, 255));
          this.field_c = param0.createImage((java.awt.image.ImageProducer) (this));
          this.publishPixelsToConsumer(0);
          param0.prepareImage(this.field_c, (java.awt.image.ImageObserver) (this));
          this.publishPixelsToConsumer(param1 ^ 24);
          if (param1 != 24) {
            this.field_j = (java.awt.image.ColorModel) null;
          }
          param0.prepareImage(this.field_c, (java.awt.image.ImageObserver) (this));
          this.publishPixelsToConsumer(0);
          param0.prepareImage(this.field_c, (java.awt.image.ImageObserver) (this));
          this.setAsRasterTarget(-104);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "sn.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public final void requestTopDownLeftRightResend(java.awt.image.ImageConsumer param0) {
    }

    public final synchronized boolean isConsumer(java.awt.image.ImageConsumer param0) {
        return param0 == this.field_k;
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
          stackIn_4_1 = new StringBuilder().append("sn.imageUpdate(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void drawImage(int param0, int param1, int param2, java.awt.Graphics param3) {
        try {
          this.publishPixelsToConsumer(0);
          if (param0 <= 70) {
            field_i = -86;
          }
          param3.drawImage(this.field_c, param1, param2, (java.awt.image.ImageObserver) (this));
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "sn.C(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void addConsumer(java.awt.image.ImageConsumer param0) {
        try {
          this.field_k = param0;
          param0.setDimensions(this.field_g, this.field_a);
          param0.setProperties((Hashtable) null);
          param0.setColorModel(this.field_j);
          param0.setHints(14);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "sn.addConsumer(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void addDefaultScrollingCircleCluster(byte param0) {
        FrameTimingSupport.addScrollingCircleCluster(false, 0, false);
        if (param0 != 88) {
          field_i = -89;
        }
    }

    public final void startProduction(java.awt.image.ImageConsumer param0) {
        try {
          this.addConsumer(param0);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "sn.startProduction(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void removeConsumer(java.awt.image.ImageConsumer param0) {
        try {
          if (this.field_k == param0) {
            this.field_k = null;
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "sn.removeConsumer(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    ImageProducerRasterBuffer() {
    }

    private final synchronized void publishPixelsToConsumer(int param0) {
        if (this.field_k == null) {
          return;
        }
        this.field_k.setPixels(0, 0, this.field_g, this.field_a, this.field_j, this.field_d, param0, this.field_g);
        this.field_k.imageComplete(2);
    }

    static {
    }
}
