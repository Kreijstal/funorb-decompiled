/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LruNodeCache {
    static int[] field_a;
    private DualLinkNode field_b;
    static boolean field_f;
    static volatile boolean field_c;
    static int field_e;
    static int field_g;
    private IntrusiveNodeHashTable field_h;
    private int field_i;
    private DualNodeDeque field_d;

    final static void resetFrameTimingHistory(int param0) {
        int var1_int = 0;
        int var2 = Torquing.field_u;
        int var1_intLifetime1;
        IsaacPacketBuffer.field_q.resetTiming(30752);
        for (var1_int = 0; 32 > var1_int; var1_int++) {
          MonochromeCacheRow.field_l[var1_int] = 0L;
        }
        for (var1_intLifetime1 = 0; var1_intLifetime1 < 32; var1_intLifetime1++) {
          FootballSkinMesh.field_V[var1_intLifetime1] = 0L;
        }
        if (param0 != 6639) {
          return;
        }
        try {
          IndexedSpriteFactory.field_b = 0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "cf.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 1) {
          LruNodeCache.clearStaticReferences(-90);
        }
        field_a = null;
    }

    final void put(long param0, DualLinkNode param1, int param2) {
        RuntimeException runtimeException = null;
        DualLinkNode var5 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_i != param2) {
            this.field_i = this.field_i - 1;
          } else {
            var5 = this.field_d.pollFirst(param2 ^ 7);
            var5.unlink(param2 + 0);
            var5.unlinkSecondary(0);
            if (this.field_b == var5) {
              var5 = this.field_d.pollFirst(-45);
              var5.unlink(0);
              var5.unlinkSecondary(param2 ^ 0);
            }
          }
          this.field_h.put(false, param0, param1);
          this.field_d.addLast((byte) 122, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("cf.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(')').toString());
        }
    }

    final DualLinkNode get(long param0, int param1) {
        if (param1 != 4604) {
          this.field_h = (IntrusiveNodeHashTable) null;
        }
        DualLinkNode var4 = (DualLinkNode) (this.field_h.findByKey(param0, (byte) 89));
        if (var4 != null) {
          this.field_d.addLast((byte) 118, var4);
        }
        return var4;
    }

    LruNodeCache(int param0) {
        int var2 = 0;
        this.field_b = new DualLinkNode();
        this.field_d = new DualNodeDeque();
        this.field_i = param0;
        for (var2 = 1; var2 + var2 < param0; var2 = var2 + var2) {
        }
        this.field_h = new IntrusiveNodeHashTable(var2);
    }

    static {
        int var0 = 0;
        field_a = new int[4096];
        for (var0 = 0; 4096 > var0; var0++) {
          field_a[var0] = RichTextLayout.quinticNoiseFade(45, var0);
        }
        field_e = 250;
        field_c = true;
        field_g = 0;
    }
}
