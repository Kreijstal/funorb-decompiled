/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MonochromeImageRowCache {
    static String field_f;
    private int[][] field_k;
    private int field_e;
    private int field_a;
    private PixelCacheSlot[] field_c;
    static int[] field_d;
    private int field_g;
    static String field_b;
    private IntrusiveDeque field_j;
    private int field_h;
    boolean field_i;

    final static void fillClippedBorderedRectangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        if (param5 < CanvasInputAndMusicPatchSupport.field_e) {
          IterableNodeHashTable.fillBorderedRectangleWithClipping(param1, (byte) -124, param2, param5, param0, param4, param7, param3);
        } else {
          if (BitAndTextureDimensions.field_a < param0) {
            IterableNodeHashTable.fillBorderedRectangleWithClipping(param1, (byte) -124, param2, param5, param0, param4, param7, param3);
          } else {
            if (param7 < LobbyStyleAndMessageResources.field_e) {
              IterableNodeHashTable.fillBorderedRectangleWithClipping(param1, (byte) -124, param2, param5, param0, param4, param7, param3);
            } else {
              if (WidgetContainer.field_D < param4) {
                IterableNodeHashTable.fillBorderedRectangleWithClipping(param1, (byte) -124, param2, param5, param0, param4, param7, param3);
              } else {
                HashNoiseTextureFilter.fillInBoundsBorderedRectangle(param0, param5, param7, param4, param1, (byte) -11, param2, param3);
              }
            }
          }
        }
        if (param6 != 0) {
          MonochromeImageRowCache.fillClippedBorderedRectangle(-63, 66, 94, 110, -117, 90, -38, -16);
        }
    }

    final void clearImageCache(boolean param0) {
        int var2 = 0;
        int var3 = Vertigo2.field_L ? 1 : 0;
        for (var2 = 0; var2 < this.field_h; var2++) {
          this.field_k[var2] = null;
        }
        this.field_c = null;
        if (param0) {
          this.field_g = 40;
        }
        this.field_k = (int[][]) null;
        this.field_j.clear(0);
        this.field_j = null;
    }

    final int[] getMonochromeRow(int param0, byte param1) {
        boolean stackIn_4_1 = false;
        boolean stackIn_16_1 = false;
        int var3;
        PixelCacheSlot var4;
        PixelCacheSlot var5;
        int var6;
        PixelCacheSlot var5Lifetime1;
        PixelCacheSlot var5Lifetime2;
        var6 = Vertigo2.field_L ? 1 : 0;
        var3 = 28 % ((param1 - 6) / 48);
        if (this.field_h == this.field_g) {
          stackIn_4_1 = (null == this.field_c[param0]);
          this.field_i = stackIn_4_1;
          this.field_c[param0] = CrossPatternTextureFilter.field_F;
          return this.field_k[param0];
        }
        if (this.field_h == 1) {
          stackIn_16_1 = (this.field_a != param0);
          this.field_i = stackIn_16_1;
          this.field_a = param0;
          return this.field_k[0];
        }
        var4 = this.field_c[param0];
        var5 = var4;
        var5Lifetime1 = var4;
        if (var4 != null) {
          this.field_i = false;
        } else {
          this.field_i = true;
          if (this.field_h <= this.field_e) {
            var5Lifetime2 = (PixelCacheSlot) (this.field_j.beginForward((byte) -127));
            var4 = new PixelCacheSlot(param0, var5Lifetime2.field_n);
            this.field_c[var5Lifetime2.field_r] = null;
            var5Lifetime2.unlink(2);
          } else {
            var4 = new PixelCacheSlot(param0, this.field_e);
            this.field_e = this.field_e + 1;
          }
          this.field_c[param0] = var4;
        }
        this.field_j.addLast(var4, (byte) 27);
        return this.field_k[var4.field_n];
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_d = null;
        field_f = null;
        if (param0 > -80) {
          MonochromeImageRowCache.clearStaticReferences(79);
        }
    }

    final static void checkLobbyThemeInitializationGuard(NineSliceFrame param0, byte param1, int param2, int param3) {
        try {
          int var4_int = 57 / ((param1 + 27) / 53);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "aq.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final int[][] getFullMonochromeImage(int param0) {
        int var2 = 0;
        int var3 = Vertigo2.field_L ? 1 : 0;
        if (param0 != 100) {
          this.field_j = (IntrusiveDeque) null;
        }
        if (this.field_h != this.field_g) {
          throw new RuntimeException("Can only retrieve a full image cache");
        }
        for (var2 = 0; var2 < this.field_h; var2++) {
          this.field_c[var2] = CrossPatternTextureFilter.field_F;
        }
        return this.field_k;
    }

    MonochromeImageRowCache(int param0, int param1, int param2) {
        this.field_e = 0;
        this.field_a = -1;
        this.field_j = new IntrusiveDeque();
        this.field_i = false;
        this.field_h = param0;
        this.field_g = param1;
        this.field_c = new PixelCacheSlot[this.field_g];
        this.field_k = new int[this.field_h][param2];
    }

    static {
        field_d = new int[]{100, 100, 200, 300, 200, 300, 300, 500, 300, 1000, 300, 300, 200};
        field_b = "Decline invitation to <%0>'s game";
        field_f = "Offline";
    }
}
