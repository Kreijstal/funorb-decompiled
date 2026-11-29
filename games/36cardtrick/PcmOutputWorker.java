/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmOutputWorker implements Runnable {
    PlatformTaskDispatcher field_a;
    volatile AudioOutput[] field_e;
    volatile boolean field_d;
    volatile boolean field_c;
    static MeshMaterial[] field_b;

    final static void drawAccountDialogLayers(boolean param0, int param1) {
        DialogAndTextResources.field_c.drawAllLayers(0, (byte) -124, 0);
        if (param1 < 35) {
          field_b = (MeshMaterial[]) null;
        }
    }

    public static void clearStaticAssetReferences(boolean param0) {
        field_b = null;
        if (!param0) {
          byte[] var2 = (byte[]) null;
          PcmOutputWorker.createBitmapFontFromGlyphSprites(-5, (IndexedSprite[]) null, (byte[]) null);
        }
    }

    final static BinaryBitmapFont createBitmapFontFromGlyphSprites(int param0, IndexedSprite[] param1, byte[] param2) {
        int var9 = 0;
        BinaryBitmapFont stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int[] var4 = null;
        int[] var5 = null;
        int[] var6 = null;
        int[] var7 = null;
        byte[][] var8 = null;
        int var10 = 0;
        int[] var11 = null;
        int[] var12 = null;
        int[] var13 = null;
        int[] var14 = null;
        byte[][] var15 = null;
        int[] var16 = null;
        int[] var17 = null;
        int[] var18 = null;
        int[] var19 = null;
        byte[][] var20 = null;
        var10 = Main.field_T;
        try {
          if (256 != param1.length) {
            throw new IllegalArgumentException();
          }
          var3_int = 81 % ((56 - param0) / 43);
          var16 = new int[256];
          var11 = var16;
          var4 = var11;
          var17 = new int[256];
          var12 = var17;
          var5 = var12;
          var18 = new int[256];
          var13 = var18;
          var6 = var13;
          var19 = new int[256];
          var14 = var19;
          var7 = var14;
          var20 = new byte[256][];
          var15 = var20;
          var8 = var15;
          for (var9 = 0; 256 > var9; var9++) {
            var4[var9] = param1[var9].field_h;
            var5[var9] = param1[var9].field_c;
            var6[var9] = param1[var9].field_g;
            var7[var9] = param1[var9].field_b;
            var8[var9] = param1[var9].field_i;
          }
          stackIn_8_0 = new BinaryBitmapFont(param2, var16, var17, var18, var19, var20);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("ga.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static void exitFullscreenAndRestoreFocus(boolean param0) {
        if (!param0) {
          field_b = (MeshMaterial[]) null;
        }
        if (DiskCacheWorker.field_a == null) {
          return;
        }
        AccountCreationResultPanel.detachCanvasInputListeners(DiskCacheWorker.field_a, (byte) -111);
        DiskCacheWorker.field_a.exitFullscreen((byte) -81, AccountRequestText.field_a);
        DiskCacheWorker.field_a = null;
        if (null != DropTargetWidgetContainer.field_A) {
          DropTargetWidgetContainer.field_A.restoreWindowedSize((byte) 10);
        }
        MarkerSliderRenderer.field_c.requestFocus();
    }

    public final void run() {
        int var1_int = 0;
        AudioOutput var2 = null;
        int var4 = Main.field_T;
        this.field_c = true;
        try {
          while (!this.field_d) {
            for (var1_int = 0; var1_int < 2; var1_int++) {
              var2 = this.field_e[var1_int];
              if (var2 != null) {
                var2.serviceOutput();
              }
            }
            BoundedRandomAccessFile.sleepMillis((byte) -123, 10L);
            Main.postAwtWakeupEvent((Object) null, this.field_a, (byte) 109);
          }
        } catch (Exception exception) {
          String var5 = (String) null;
          DebouncedFieldValidator.reportClientError((Throwable) ((Object) exception), (byte) -96, (String) null);
        } finally {
          this.field_c = false;
        }
    }

    PcmOutputWorker() {
        this.field_e = new AudioOutput[2];
        this.field_d = false;
        this.field_c = false;
    }

    static {
    }
}
