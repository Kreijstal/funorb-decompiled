/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedObjectCache {
    private IterableNodeHashTable field_b;
    static String field_a;
    static TrackerMusicModule field_i;
    static volatile int field_c;
    static boolean field_h;
    private int field_e;
    static String field_f;
    private int field_d;
    private SecondaryNodeDeque field_g;

    private final void putWeighted(Object param0, int param1, int param2, long param3) {
        CacheValueEntry var6 = null;
        StrongCacheValueEntry var6_ref = null;
        int var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param1 > this.field_d) {
            throw new IllegalStateException();
          }
          this.removeByKey(0, param3);
          this.field_e = this.field_e - param1;
          while (this.field_e < 0) {
            var6 = (CacheValueEntry) (this.field_g.removeFirst((byte) -86));
            this.removeEntry(var6, 4821);
          }
          var6_ref = new StrongCacheValueEntry(param0, param1);
          this.field_b.put(param3, true, var6_ref);
          this.field_g.addLast(12, var6_ref);
          ((CacheValueEntry) ((Object) var6_ref)).field_f = (long)param2;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "je.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void showEmptyLoginForm(int param0) {
        String var2 = (String) null;
        ValidationStatusIcon.showLoginForm("", (String) null, (byte) 115);
        int var1 = 58 / ((-18 - param0) / 61);
    }

    private final void removeEntry(CacheValueEntry param0, int param1) {
        RuntimeException var3 = null;
        Object var4 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 4821) {
            var4 = (Object) null;
            this.put(72L, (Object) null, 37);
          }
          if (param0 == null) {
            return;
          }
          param0.unlink(param1 - 24643);
          param0.unlinkSecondary(7847);
          this.field_e = this.field_e + param0.field_n;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("je.C(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final void put(long param0, Object param1, int param2) {
        try {
          int var5_int = -91 / ((-39 - param2) / 45);
          this.putWeighted(param1, 1, 0, param0);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "je.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final Object get(long param0, byte param1) {
        CacheValueEntry var8 = (CacheValueEntry) (this.field_b.get((byte) -83, param0));
        int var5 = -6 / ((param1 + 61) / 51);
        if (var8 == null) {
          return null;
        }
        Object var6 = var8.getValue((byte) -78);
        if (var6 == null) {
          var8.unlink(-19822);
          var8.unlinkSecondary(7847);
          this.field_e = this.field_e + var8.field_n;
          return null;
        }
        if (!var8.isSoftReference((byte) 63)) {
          this.field_g.addLast(12, var8);
          var8.field_f = 0L;
          return var6;
        }
        StrongCacheValueEntry var7 = new StrongCacheValueEntry(var6, var8.field_n);
        this.field_b.put(var8.key, true, var7);
        this.field_g.addLast(12, var7);
        ((CacheValueEntry) ((Object) var7)).field_f = 0L;
        var8.unlink(-19822);
        var8.unlinkSecondary(7847);
        return var6;
    }

    private final void removeByKey(int param0, long param1) {
        CacheValueEntry var4 = (CacheValueEntry) (this.field_b.get((byte) -85, param1));
        if (param0 == 0) {
          this.removeEntry(var4, 4821);
          return;
        }
        this.field_d = 94;
        this.removeEntry(var4, 4821);
    }

    final static ProgressMarkerRequest queueProgressMarkerRequest(int param0, int param1) {
        ProgressMarkerRequest var2 = new ProgressMarkerRequest();
        int var3 = -77 % ((-39 - param1) / 46);
        AccountServiceResult.field_a.addFirst(-8212, var2);
        AccountIdCredentials.writeProgressMarker(param0, 22492);
        return var2;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 == 12) {
          field_a = null;
          field_f = null;
          field_i = null;
          return;
        }
        WeightedObjectCache.clearStaticReferences((byte) -81);
        field_a = null;
        field_f = null;
        field_i = null;
    }

    private WeightedObjectCache() throws Throwable {
        throw new Error();
    }

    static {
        field_a = "<shad=6767667>Goal<br></shad>Remove all the monkeys from the level. Clear nuts and monkeys by matching their colours. When three monkeys or nuts of the same colour touch, they'll fall off the vines.<br><br><shad=6767667>Scoring<br></shad>You will score 10,000 points for each level you complete, plus a bonus which drops as the water rises. It starts at 10,000 points and drops to 0 by the time the water has covered a third of the screen.<br><br><shad=6767667>Tips<br></shad>Click the button below to enable or disable popup tips. <%0>";
        field_f = "Please send me news and updates (I can unsubscribe at any time)";
        field_c = 0;
    }
}
