/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ImageProducerRasterBuffer extends RasterBuffer implements java.awt.image.ImageProducer, java.awt.image.ImageObserver {
    static String[] field_h;
    static String field_n;
    static int[] field_m;
    static String field_i;
    private java.awt.image.ColorModel field_l;
    private java.awt.image.ImageConsumer field_j;
    static byte[][] field_k;

    public final void requestTopDownLeftRightResend(java.awt.image.ImageConsumer param0) {
    }

    public final void startProduction(java.awt.image.ImageConsumer param0) {
        try {
          this.addConsumer(param0);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "of.startProduction(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void removeConsumer(java.awt.image.ImageConsumer param0) {
        try {
          if (param0 == this.field_j) {
            this.field_j = null;
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "of.removeConsumer(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    private final synchronized void publishPixelsToConsumer(boolean param0) {
        if (null == this.field_j) {
          return;
        }
        this.field_j.setPixels(0, 0, this.field_b, this.field_f, this.field_l, this.pixels, 0, this.field_b);
        if (!param0) {
          field_n = (String) null;
        }
        this.field_j.imageComplete(2);
    }

    public final synchronized void addConsumer(java.awt.image.ImageConsumer param0) {
        try {
          this.field_j = param0;
          param0.setDimensions(this.field_b, this.field_f);
          param0.setProperties((Hashtable) null);
          param0.setColorModel(this.field_l);
          param0.setHints(14);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "of.addConsumer(" + (param0 != null ? "{...}" : "null") + ')');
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
          stackIn_4_1 = new StringBuilder().append("of.imageUpdate(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void initialize(int param0, int param1, byte param2, java.awt.Component param3) {
        try {
          this.pixels = new int[1 + param1 * param0];
          this.field_b = param0;
          this.field_f = param1;
          this.field_l = (java.awt.image.ColorModel) ((Object) new java.awt.image.DirectColorModel(32, 16711680, 65280, 255));
          if (param2 != -36) {
            java.awt.image.ImageConsumer var6 = (java.awt.image.ImageConsumer) null;
            this.addConsumer((java.awt.image.ImageConsumer) null);
          }
          this.field_d = param3.createImage((java.awt.image.ImageProducer) (this));
          this.publishPixelsToConsumer(true);
          param3.prepareImage(this.field_d, (java.awt.image.ImageObserver) (this));
          this.publishPixelsToConsumer(true);
          param3.prepareImage(this.field_d, (java.awt.image.ImageObserver) (this));
          this.publishPixelsToConsumer(true);
          param3.prepareImage(this.field_d, (java.awt.image.ImageObserver) (this));
          this.setAsRasterTarget(0);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "of.E(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawImage(int param0, int param1, java.awt.Graphics param2, int param3) {
        try {
          this.publishPixelsToConsumer(true);
          if (param3 <= 34) {
            java.awt.Component var6 = (java.awt.Component) null;
            this.initialize(16, 118, (byte) 14, (java.awt.Component) null);
          }
          param2.drawImage(this.field_d, param1, param0, (java.awt.image.ImageObserver) (this));
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "of.F(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 < 66) {
          field_n = (String) null;
        }
        field_n = null;
        field_h = null;
        field_i = null;
        field_k = (byte[][]) null;
        field_m = null;
    }

    final static DisplayMode[] enumerateDisplayModes(PlatformTaskDispatcher param0, int param1) {
        int var5 = 0;
        DisplayMode[] stackIn_3_0 = null;
        DisplayMode[] stackIn_9_0 = null;
        DisplayMode[] stackIn_12_0 = null;
        DisplayMode[] stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int[] var3 = null;
        DisplayMode[] var4 = null;
        DisplayMode var6 = null;
        int var7 = 0;
        AsyncRequest var8 = null;
        int[] var9 = null;
        int[] var10 = null;
        var7 = Terraphoenix.field_V;
        try {
          if (!param0.isFullscreenAvailable(2)) {
            stackIn_3_0 = new DisplayMode[]{};
            return stackIn_3_0;
          }
          var8 = param0.requestDisplayModes(-84);
          while (var8.status == 0) {
            BattleProjectile.sleepMillis((byte) -64, 10L);
          }
          if (var8.status == 2) {
            stackIn_9_0 = new DisplayMode[]{};
            return stackIn_9_0;
          }
          var10 = (int[]) (var8.result);
          var9 = var10;
          var3 = var9;
          var4 = new DisplayMode[var10.length >> 2];
          if (param1 != 5) {
            stackIn_12_0 = (DisplayMode[]) null;
            return stackIn_12_0;
          }
          for (var5 = 0; var5 < var4.length; var5++) {
            var6 = new DisplayMode();
            var4[var5] = var6;
            var6.field_d = var3[var5 << 2];
            var6.field_e = var3[1 + (var5 << 2)];
            var6.field_g = var3[2 + (var5 << 2)];
            var6.field_f = var3[3 + (var5 << 2)];
          }
          stackIn_17_0 = var4;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("of.J(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    public final synchronized boolean isConsumer(java.awt.image.ImageConsumer param0) {
        return this.field_j == param0;
    }

    ImageProducerRasterBuffer() {
    }

    static {
        field_n = "Armour: ";
        field_m = new int[]{1, 1, 1, 2, 3, 2, 3, 2, 2, 2, 3, 5, 5, 10, 10, 10, 3};
        field_i = "Toggle schematic view";
        field_h = new String[]{"", "", "", "", "", "", "Experimental Laser", "Laser Carbine", "Alien Weapon", "Large Alien Weapon", "Pulse Carbine", "Pulse Grenade", "New Alien Weapons", "New Alien Weapons", "Heavy Fusion Gun", "Fusion Launcher", "Fusion Rifle", "Alien Shield", "", "", ""};
    }
}
