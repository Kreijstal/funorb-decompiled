/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedObjectCache {
    private int field_d;
    static String field_b;
    private IterableNodeHashTable field_a;
    private DualLinkDeque field_f;
    static String[] field_e;
    private int field_c;

    final static boolean isSupportedCp1252KeyCharacter(char param0, byte param1) {
        int var3 = 0;
        char[] var2 = null;
        int var2_int = 0;
        RuntimeException var2_ref = null;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = stellarshard.field_B;
        try {
          if (param0 > 0 &&
            param0 < 128) {
            return true;
          }
          if (param0 >= 160 &&
            255 >= param0) {
            return true;
          }
          if (param0 != 0) {
            var6 = ArchiveProvider.field_a;
            var2 = var6;
            for (var3 = 0; var6.length > var3; var3++) {
              var4 = var6[var3];
              if (param0 == var4) {
                return true;
              }
            }
          }
          var2_int = -80 / ((77 - param1) / 45);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2_ref), "wa.G(" + param0 + ',' + param1 + ')');
        }
    }

    final static String readPendingBrowserUrl(int param0) {
        if (param0 != -1) {
          return (String) null;
        }
        return EditableTextField.field_N.readString((byte) 91);
    }

    public static void clearWeightedCacheReferences(int param0) {
        field_e = null;
        field_b = null;
        if (param0 != 0) {
          WeightedObjectCache.isSupportedCp1252KeyCharacter('\n', (byte) 2);
        }
    }

    final void put(Object param0, long param1, int param2) {
        try {
          if (param2 != -22424) {
            field_b = (String) null;
          }
          this.putWeighted(-123, 1, param1, param0);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "wa.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void putWeighted(int param0, int param1, long param2, Object param3) {
        ObjectCacheEntry var6 = null;
        StrongObjectCacheEntry var6_ref = null;
        int var7 = stellarshard.field_B;
        try {
          if (param1 > this.field_c) {
            throw new IllegalStateException();
          }
          if (param0 >= -113) {
            this.remove(-81L, (byte) 23);
          }
          this.remove(param2, (byte) 110);
          this.field_d = this.field_d - param1;
          while (0 > this.field_d) {
            var6 = (ObjectCacheEntry) (this.field_f.removeFirst((byte) 103));
            this.removeEntry(var6, (byte) 124);
          }
          var6_ref = new StrongObjectCacheEntry(param3, param1);
          this.field_a.put((byte) 30, var6_ref, param2);
          this.field_f.addLast(true, var6_ref);
          ((ObjectCacheEntry) ((Object) var6_ref)).field_o = 0L;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "wa.D(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final Object get(long param0, byte param1) {
        StrongObjectCacheEntry var6 = null;
        ObjectCacheEntry var7 = (ObjectCacheEntry) (this.field_a.get(param0, -1));
        if (var7 == null) {
          return null;
        }
        Object var5 = var7.getValue(-118);
        if (var5 == null) {
          var7.unlink(20);
          var7.unlinkSecondary((byte) 36);
          this.field_d = this.field_d + var7.field_u;
          return null;
        }
        if (var7.isSoftReference(0)) {
          var6 = new StrongObjectCacheEntry(var5, var7.field_u);
          this.field_a.put((byte) 81, var6, var7.key);
          this.field_f.addLast(true, var6);
          ((ObjectCacheEntry) ((Object) var6)).field_o = 0L;
          var7.unlink(20);
          var7.unlinkSecondary((byte) 36);
          if (param1 != 58) {
            this.field_a = (IterableNodeHashTable) null;
            return var5;
          }
          return var5;
        }
        this.field_f.addLast(true, var7);
        var7.field_o = 0L;
        if (param1 != 58) {
          this.field_a = (IterableNodeHashTable) null;
          return var5;
        }
        return var5;
    }

    private final void removeEntry(ObjectCacheEntry param0, byte param1) {
        if (param1 < 116) {
          return;
        }
        try {
          if (param0 != null) {
            param0.unlink(20);
            param0.unlinkSecondary((byte) 36);
            this.field_d = this.field_d + param0.field_u;
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "wa.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void remove(long param0, byte param1) {
        ObjectCacheEntry var4 = (ObjectCacheEntry) (this.field_a.get(param0, -1));
        if (param1 > 106) {
          this.removeEntry(var4, (byte) 118);
          return;
        }
        WeightedObjectCache.clearWeightedCacheReferences(-119);
        this.removeEntry(var4, (byte) 118);
    }

    private WeightedObjectCache() throws Throwable {
        throw new Error();
    }

    static {
        field_b = "Email address is unavailable";
        field_e = new String[]{"Connection lost - attempting to reconnect", "Connection lost - attempting to reconnect.", "Connection lost - attempting to reconnect..", "Connection lost - attempting to reconnect..."};
    }
}
