/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedLruCache {
    private int field_d;
    private int field_e;
    static int[] field_a;
    static int field_g;
    private IterableNodeHashTable field_b;
    private SecondaryNodeDeque field_c;
    static String field_f;

    final static void snapshotPointerInput(byte param0) {
        int var2 = 0;
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = DraggableWidgetContainer.field_M;
        synchronized (var1) {
          RasterState.field_o = NameSuggestionsPanel.field_I;
          ProgressMessageDialog.field_eb = ProgressMessageDialog.field_eb + 1;
          AccountCreationState.field_b = MidiNoteMask.field_i;
          ResourceArchive.field_e = TileDropComponent.field_h;
          OrbCoinArtwork.field_c = ResizableModalDialog.field_K;
          ResizableModalDialog.field_K = false;
          NetworkGameClient.field_z = ClientRasterPresenter.field_a;
          LoginCredentialsFactory.field_a = GameAppletShell.field_j;
          ProxyAuthenticationRequiredException.field_a = GzipDecompressor.field_b;
          ClientRasterPresenter.field_a = 0;
          var2 = -8 / ((param0 - 30) / 41);
        }
    }

    final void putWithUnitWeight(Object param0, int param1, long param2) {
        try {
          this.putWeighted(param2, (byte) 62, 1, param0);
          if (param1 != -25253) {
            field_g = -94;
          }
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "bf.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static IndexedSprite copyIndexedSpriteWithPalette(int[] param0, IndexedSprite param1, int param2) {
        IndexedSprite var3 = null;
        RuntimeException var3_ref = null;
        IndexedSprite stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new IndexedSprite(param2, 0, 0);
          var3.field_h = param1.field_h;
          var3.field_e = param1.field_e;
          var3.field_c = param1.field_c;
          var3.field_j = param0;
          var3.field_g = param1.field_g;
          var3.field_f = param1.field_f;
          var3.field_b = param1.field_b;
          var3.field_i = param1.field_i;
          stackIn_1_0 = var3;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_4_0 = var3_ref;
          stackIn_4_1 = new StringBuilder().append("bf.D(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    final Object get(long param0, int param1) {
        WeightedCacheEntry var9 = null;
        Object var10 = null;
        StrongCacheEntry var6 = null;
        StrongCacheEntry var6Lifetime1;
        if (param1 != 0) {
          WeightedCacheEntry var7 = (WeightedCacheEntry) null;
          this.unlinkCacheEntryAndRestoreWeight((WeightedCacheEntry) null, (byte) 68);
          var9 = (WeightedCacheEntry) (this.field_b.get((byte) 42, param0));
          if (var9 == null) {
            return null;
          }
          var10 = var9.getCachedValue((byte) 30);
          if (var10 != null) {
            if (!var9.isSoftReference((byte) -90)) {
              this.field_c.addLast(var9, (byte) 25);
              var9.field_j = 0L;
            } else {
              var6 = new StrongCacheEntry(var10, var9.field_q);
              this.field_b.put(var6, 1, var9.key);
              this.field_c.addLast(var6, (byte) 25);
              ((WeightedCacheEntry) ((Object) var6)).field_j = 0L;
              var9.unlink((byte) -122);
              var9.unlinkSecondary(12);
            }
            return var10;
          }
          var9.unlink((byte) -124);
          var9.unlinkSecondary(param1 ^ 12);
          this.field_d = this.field_d + var9.field_q;
          return null;
        }
        WeightedCacheEntry var11 = (WeightedCacheEntry) (this.field_b.get((byte) 42, param0));
        if (var11 == null) {
          return null;
        }
        Object var12 = var11.getCachedValue((byte) 30);
        if (var12 != null) {
          if (!var11.isSoftReference((byte) -90)) {
            this.field_c.addLast(var11, (byte) 25);
            var11.field_j = 0L;
          } else {
            var6Lifetime1 = new StrongCacheEntry(var12, var11.field_q);
            this.field_b.put(var6Lifetime1, 1, var11.key);
            this.field_c.addLast(var6Lifetime1, (byte) 25);
            ((WeightedCacheEntry) ((Object) var6Lifetime1)).field_j = 0L;
            var11.unlink((byte) -122);
            var11.unlinkSecondary(12);
          }
          return var12;
        }
        var11.unlink((byte) -124);
        var11.unlinkSecondary(param1 ^ 12);
        this.field_d = this.field_d + var11.field_q;
        return null;
    }

    private final void putWeighted(long param0, byte param1, int param2, Object param3) {
        WeightedCacheEntry var6 = null;
        StrongCacheEntry var6_ref = null;
        int var7 = Lexicominos.field_L ? 1 : 0;
        try {
          if (this.field_e < param2) {
            throw new IllegalStateException();
          }
          this.removeByKey(param0, 111);
          this.field_d = this.field_d - param2;
          while (this.field_d < 0) {
            var6 = (WeightedCacheEntry) (this.field_c.removeFirst((byte) 112));
            this.unlinkCacheEntryAndRestoreWeight(var6, (byte) 9);
          }
          var6_ref = new StrongCacheEntry(param3, param2);
          this.field_b.put(var6_ref, 1, param0);
          this.field_c.addLast(var6_ref, (byte) 25);
          if (param1 != 62) {
            WeightedLruCache.clearCacheSupportReferences((byte) 17);
          }
          ((WeightedCacheEntry) ((Object) var6_ref)).field_j = 0L;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "bf.G(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private final void removeByKey(long param0, int param1) {
        WeightedCacheEntry var4 = (WeightedCacheEntry) (this.field_b.get((byte) 42, param0));
        if (param1 <= 46) {
          return;
        }
        this.unlinkCacheEntryAndRestoreWeight(var4, (byte) 9);
    }

    private WeightedLruCache() throws Throwable {
        throw new Error();
    }

    public static void clearCacheSupportReferences(byte param0) {
        field_a = null;
        field_f = null;
        if (param0 > -51) {
          IndexedSprite var2 = (IndexedSprite) null;
          WeightedLruCache.copyIndexedSpriteWithPalette((int[]) null, (IndexedSprite) null, 69);
        }
    }

    private final void unlinkCacheEntryAndRestoreWeight(WeightedCacheEntry param0, byte param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 9) {
            this.field_d = 77;
          }
          if (param0 == null) {
            return;
          }
          param0.unlink((byte) -122);
          param0.unlinkSecondary(param1 + 3);
          this.field_d = this.field_d + param0.field_q;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("bf.H(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_g = -1;
        field_a = new int[16384];
        field_f = "Enter a password for this account. Try to pick a strong password that can't easily be guessed.";
    }
}
