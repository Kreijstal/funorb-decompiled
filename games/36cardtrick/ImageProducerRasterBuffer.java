/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ImageProducerRasterBuffer extends AwtRasterBuffer implements java.awt.image.ImageProducer, java.awt.image.ImageObserver {
    static String field_l;
    static boolean field_n;
    static int[] field_i;
    private java.awt.image.ImageConsumer field_j;
    static String field_k;
    private java.awt.image.ColorModel field_m;

    public final synchronized void addConsumer(java.awt.image.ImageConsumer param0) {
        try {
          this.field_j = param0;
          param0.setDimensions(this.field_b, this.field_d);
          param0.setProperties((Hashtable) null);
          param0.setColorModel(this.field_m);
          param0.setHints(14);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "jf.addConsumer(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawStartupOrMenuFrame(java.awt.Canvas param0, boolean param1, boolean param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        java.awt.Canvas var5 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Main.field_T;
        try {
          if (param1) {
            var5 = (java.awt.Canvas) null;
            ImageProducerRasterBuffer.drawStartupOrMenuFrame((java.awt.Canvas) null, false, false);
          }
          if (DequeWidgetContainer.field_A < 10) {
            var3_int = 0;
            if (ClientFocusAndValidationState.field_a) {
              var3_int = 1;
              ClientFocusAndValidationState.field_a = false;
            }
            IndexedSpriteState.drawStartupProgressBar(StandardContentDialog.getCommonUiLoadPercent(-6545), var3_int != 0, (byte) -96, TooltipStyle.field_p, TextLayout.getStartupLoadingStatusText(-1));
            return;
          }
          if (!StartupMusicState.hasStartupDelayElapsed((byte) -82)) {
            SoftwareRasterizer.clearRaster();
            SoftwareMeshGeometry.drawStartupLogoAnimation(320, 207, 240);
            FullscreenAndAccountMessages.drawRasterToCanvas(0, (byte) 115, param0, 0);
            return;
          }
          if (SecondaryLinkDeque.field_e != 0) {
            PointerAndMeshState.drawLoadingProgressToCanvas(param0, -125);
            return;
          }
          StandardContentDialog.drawAccountDialogBackdrop(false, (byte) 55, param2);
          FullscreenAndAccountMessages.drawRasterToCanvas(0, (byte) 115, param0, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("jf.C(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public final void requestTopDownLeftRightResend(java.awt.image.ImageConsumer param0) {
    }

    public final void startProduction(java.awt.image.ImageConsumer param0) {
        try {
          this.addConsumer(param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "jf.startProduction(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_i = null;
        field_k = null;
        if (param0 != -14143) {
          field_n = true;
          field_l = null;
          return;
        }
        field_l = null;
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
          stackIn_4_1 = new StringBuilder().append("jf.imageUpdate(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void drawImage(java.awt.Graphics param0, int param1, int param2, byte param3) {
        try {
          if (param3 <= 110) {
            this.field_j = (java.awt.image.ImageConsumer) null;
          }
          this.publishPixelsToConsumer(14);
          param0.drawImage(this.field_a, param1, param2, (java.awt.image.ImageObserver) (this));
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "jf.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public final synchronized void removeConsumer(java.awt.image.ImageConsumer param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != this.field_j) {
            return;
          }
          this.field_j = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("jf.removeConsumer(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void initialize(java.awt.Component param0, int param1, byte param2, int param3) {
        this.field_d = param1;
        this.field_b = param3;
        if (param2 != 68) {
          return;
        }
        try {
          this.field_h = new int[param1 * param3 + 1];
          this.field_m = (java.awt.image.ColorModel) ((Object) new java.awt.image.DirectColorModel(32, 16711680, 65280, 255));
          this.field_a = param0.createImage((java.awt.image.ImageProducer) (this));
          this.publishPixelsToConsumer(14);
          param0.prepareImage(this.field_a, (java.awt.image.ImageObserver) (this));
          this.publishPixelsToConsumer(14);
          param0.prepareImage(this.field_a, (java.awt.image.ImageObserver) (this));
          this.publishPixelsToConsumer(param2 ^ 74);
          param0.prepareImage(this.field_a, (java.awt.image.ImageObserver) (this));
          this.setAsRasterTarget(200);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "jf.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static ContactListEntry findContactInSecondaryListByName(int param0, String param1) {
        String var2 = null;
        ContactListEntry var3 = null;
        String var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        Object stackIn_7_0 = null;
        Object stackIn_10_0 = null;
        ContactListEntry stackIn_13_0 = null;
        ContactListEntry stackIn_19_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = Main.field_T;
        try {
          if (null == AsyncUrlDownload.field_d) {
            return null;
          }
          if (param1 == null) {
            return null;
          }
          if (0 == param1.length()) {
            stackIn_7_0 = null;
            return (ContactListEntry) (stackIn_7_0);
          }
          var6 = (CharSequence) ((Object) param1);
          var2 = LoginCredentials.normalizeAccountName((byte) 116, var6);
          if (var2 == null) {
            stackIn_10_0 = null;
            return (ContactListEntry) (stackIn_10_0);
          }
          var3 = (ContactListEntry) (AsyncUrlDownload.field_d.findFirstByKey(-78, (long)var2.hashCode()));
          if (param0 != 0) {
            stackIn_13_0 = (ContactListEntry) null;
            return stackIn_13_0;
          }
          while (var3 != null) {
            var7 = (CharSequence) ((Object) var3.field_gb);
            var4 = LoginCredentials.normalizeAccountName((byte) 116, var7);
            if (var4.equals(var2)) {
              stackIn_19_0 = var3;
              return stackIn_19_0;
            }
            var3 = (ContactListEntry) (AsyncUrlDownload.field_d.findNextByKey(26847));
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_24_0 = var2_ref;
          stackIn_24_1 = new StringBuilder().append("jf.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    public final synchronized boolean isConsumer(java.awt.image.ImageConsumer param0) {
        return this.field_j == param0;
    }

    ImageProducerRasterBuffer() {
    }

    private final synchronized void publishPixelsToConsumer(int param0) {
        if (param0 != 14) {
          field_k = (String) null;
          if (null == this.field_j) {
            return;
          }
          this.field_j.setPixels(0, 0, this.field_b, this.field_d, this.field_m, this.field_h, 0, this.field_b);
          this.field_j.imageComplete(2);
          return;
        }
        if (null == this.field_j) {
          return;
        }
        this.field_j.setPixels(0, 0, this.field_b, this.field_d, this.field_m, this.field_h, 0, this.field_b);
        this.field_j.imageComplete(2);
    }

    static {
        field_n = false;
        field_k = "Connection timed out. Please try using a different server.";
    }
}
