/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryNodeHashTable {
    private DualLinkNode field_d;
    private long field_c;
    private int field_f;
    private DualLinkNode[] field_b;
    static ResourceArchive field_e;
    static String field_a;

    final void put(long param0, DualLinkNode param1, int param2) {
        DualLinkNode var5 = null;
        try {
          if (null != param1.field_q) {
            param1.unlinkSecondary(true);
          }
          var5 = this.field_b[(int)(param0 & (long)(-1 + this.field_f))];
          param1.field_o = var5;
          param1.field_q = var5.field_q;
          if (param2 < 115) {
            this.field_f = -72;
          }
          param1.field_q.field_o = param1;
          param1.field_o.field_q = param1;
          param1.field_r = param0;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "pb.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final DualLinkNode findFirstByKey(long param0, int param1) {
        DualLinkNode var5 = null;
        int var6 = Confined.field_J ? 1 : 0;
        this.field_c = param0;
        DualLinkNode var4 = this.field_b[(int)(param0 & (long)(param1 + this.field_f))];
        this.field_d = var4.field_o;
        while (var4 != this.field_d) {
          if (param0 == this.field_d.field_r) {
            var5 = this.field_d;
            this.field_d = this.field_d.field_o;
            return var5;
          }
          this.field_d = this.field_d.field_o;
        }
        this.field_d = null;
        return null;
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        if (param0 <= 14) {
          field_e = (ResourceArchive) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    SecondaryNodeHashTable(int param0) {
        int var2 = 0;
        DualLinkNode dupTemp$0 = null;
        DualLinkNode var3 = null;
        this.field_f = param0;
        this.field_b = new DualLinkNode[param0];
        for (var2 = 0; var2 < param0; var2++) {
          dupTemp$0 = new DualLinkNode();
          var3 = dupTemp$0;
          this.field_b[var2] = dupTemp$0;
          var3.field_q = var3;
          var3.field_o = var3;
        }
    }

    final static void configureMenuFrameStyles(NineSliceFrame param0, byte param1, NineSliceFrame param2, int param3, int param4, int param5) {
        try {
          SocketConnector.field_d = param3;
          if (param1 >= -63) {
            NineSliceFrame var7 = (NineSliceFrame) null;
            SecondaryNodeHashTable.configureMenuFrameStyles((NineSliceFrame) null, (byte) -101, (NineSliceFrame) null, 96, -46, -6);
          }
          AccountTextFieldRenderer.field_v = param0;
          SliderWidget.field_T = param2;
          IndexedSpriteLoader.field_b = param5;
          GameEffectAndFrameSupport.field_g = param4;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "pb.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final DualLinkNode findNextByKey(int param0) {
        DualLinkNode var4 = null;
        int var5 = Confined.field_J ? 1 : 0;
        if (this.field_d == null) {
          return null;
        }
        int var2 = 86 / ((49 - param0) / 55);
        DualLinkNode var3 = this.field_b[(int)((long)(-1 + this.field_f) & this.field_c)];
        while (var3 != this.field_d) {
          if (~this.field_d.field_r == ~this.field_c) {
            var4 = this.field_d;
            this.field_d = this.field_d.field_o;
            return var4;
          }
          this.field_d = this.field_d.field_o;
        }
        this.field_d = null;
        return null;
    }

    final static void initializeLogoGammaTable(int param0) {
        int var1_int = 0;
        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        var4 = Confined.field_J ? 1 : 0;
        try {
          TriangleRasterizer.useRasterClip();
          StrongCacheEntry.field_D = new int[260];
          DiskCacheWorker.field_h = 11;
          for (var1_int = 0; 256 > var1_int; var1_int++) {
            var2 = 15.0;
            StrongCacheEntry.field_D[var1_int] = (int)(255.0 * Math.pow((double)((float)var1_int / 256.0f), var2));
          }
          if (param0 < 122) {
            field_a = (String) null;
          }
          var5 = 256;
          var1_intLifetime1 = var5;
          while (StrongCacheEntry.field_D.length > var5) {
            StrongCacheEntry.field_D[var5] = 255;
            var5++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1), "pb.B(" + param0 + ')');
        }
    }

    static {
        field_a = "Waiting for fonts";
    }
}
