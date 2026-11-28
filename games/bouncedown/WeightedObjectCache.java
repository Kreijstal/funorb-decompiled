/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedObjectCache {
    private IterableNodeHashTable field_b;
    private int field_a;
    static String field_c;
    private int field_d;
    static BinaryBitmapFont field_f;
    private SecondaryNodeDeque field_e;

    private final void putWithWeight(Object param0, long param1, boolean param2, int param3) {
        WeightedCacheEntry var6 = null;
        StrongCacheEntry var6_ref = null;
        int var7 = Bounce.field_N;
        try {
          if (param3 > this.field_d) {
            throw new IllegalStateException();
          }
          this.removeByKey(-101, param1);
          this.field_a = this.field_a - param3;
          while (this.field_a < 0) {
            var6 = (WeightedCacheEntry) (this.field_e.removeFirst(14));
            this.removeEntry(0, var6);
          }
          var6_ref = new StrongCacheEntry(param0, param3);
          if (param2) {
            this.field_a = -61;
          }
          this.field_b.put(-110, param1, var6_ref);
          this.field_e.addLast(6753, var6_ref);
          ((WeightedCacheEntry) ((Object) var6_ref)).field_j = 0L;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "od.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final Object get(long param0, int param1) {
        StrongCacheEntry var6 = null;
        WeightedCacheEntry var7 = (WeightedCacheEntry) (this.field_b.get((byte) -35, param0));
        StrongCacheEntry var6Lifetime1;
        if (var7 == null) {
          return null;
        }
        Object var5 = var7.getValue(-103);
        if (var5 == null) {
          var7.unlink(2);
          var7.unlinkSecondary(-122);
          this.field_a = this.field_a + var7.field_m;
          return null;
        }
        if (param1 == 1872) {
          if (!var7.requiresStrongPromotion((byte) -125)) {
            this.field_e.addLast(6753, var7);
            var7.field_j = 0L;
          } else {
            var6 = new StrongCacheEntry(var5, var7.field_m);
            this.field_b.put(param1 ^ -1828, var7.field_d, var6);
            this.field_e.addLast(6753, var6);
            ((WeightedCacheEntry) ((Object) var6)).field_j = 0L;
            var7.unlink(param1 - 1870);
            var7.unlinkSecondary(89);
          }
          return var5;
        }
        this.field_a = -101;
        if (!var7.requiresStrongPromotion((byte) -125)) {
          this.field_e.addLast(6753, var7);
          var7.field_j = 0L;
        } else {
          var6Lifetime1 = new StrongCacheEntry(var5, var7.field_m);
          this.field_b.put(param1 ^ -1828, var7.field_d, var6Lifetime1);
          this.field_e.addLast(6753, var6Lifetime1);
          ((WeightedCacheEntry) ((Object) var6Lifetime1)).field_j = 0L;
          var7.unlink(param1 - 1870);
          var7.unlinkSecondary(89);
        }
        return var5;
    }

    private final void removeByKey(int param0, long param1) {
        WeightedCacheEntry var5 = null;
        Object var4 = null;
        WeightedCacheEntry var5Lifetime1;
        if (param0 <= -37) {
          var5 = (WeightedCacheEntry) (this.field_b.get((byte) 118, param1));
          this.removeEntry(0, var5);
          return;
        }
        WeightedObjectCache.clearStaticReferences(-67);
        var5Lifetime1 = (WeightedCacheEntry) (this.field_b.get((byte) 118, param1));
        this.removeEntry(0, var5Lifetime1);
    }

    final static void reopenLoginWithSubmittedAccount(byte param0) {
        String var2 = (String) null;
        MidiPcmStream.showPrefilledLoginForm((String) null, RegistrationAgreementPane.field_z, -98);
        if (param0 != 24) {
          field_c = (String) null;
        }
    }

    final void put(Object param0, long param1, int param2) {
        try {
          this.putWithWeight(param0, param1, false, param2);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "od.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void removeEntry(int param0, WeightedCacheEntry param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            WeightedObjectCache.clearStaticReferences(68);
          }
          if (param1 == null) {
            return;
          }
          param1.unlink(param0 + 2);
          param1.unlinkSecondary(109);
          this.field_a = this.field_a + param1.field_m;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("od.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_c = null;
        if (param0 != 0) {
          field_f = (BinaryBitmapFont) null;
        }
    }

    private WeightedObjectCache() throws Throwable {
        throw new Error();
    }

    static {
        field_c = "Prev";
    }
}
