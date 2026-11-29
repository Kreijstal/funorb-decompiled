/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedLruCache {
    static int field_c;
    private SecondaryNodeDeque field_f;
    private int field_g;
    private IterableNodeHashTable field_b;
    private int field_a;
    static String field_e;
    static PcmStreamMixer field_d;

    private final void removeByKey(byte param0, long param1) {
        CacheEntry var4 = (CacheEntry) (this.field_b.get(-1, param1));
        if (param0 >= -34) {
          return;
        }
        this.unlinkEntry(0, var4);
    }

    private final void putWeighted(Object param0, int param1, int param2, long param3) {
        CacheEntry var6 = null;
        StrongCacheEntry var6_ref = null;
        int var7 = Transmogrify.field_A ? 1 : 0;
        try {
          if (param1 > this.field_g) {
            throw new IllegalStateException();
          }
          this.removeByKey((byte) -116, param3);
          this.field_a = this.field_a - param1;
          while (this.field_a < 0) {
            var6 = (CacheEntry) (this.field_f.removeFirst(false));
            this.unlinkEntry(0, var6);
          }
          var6_ref = new StrongCacheEntry(param0, param1);
          if (param2 >= -73) {
            this.field_a = 94;
          }
          this.field_b.put(var6_ref, (byte) 63, param3);
          this.field_f.addLast(false, var6_ref);
          ((CacheEntry) ((Object) var6_ref)).field_j = 0L;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "lf.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        if (param0 <= 27) {
          WeightedLruCache.shutdownGameClient(true);
          field_d = null;
          return;
        }
        field_d = null;
    }

    final void put(Object param0, int param1, long param2) {
        if (param1 != -22137) {
          return;
        }
        try {
          this.putWeighted(param0, 1, param1 ^ 22019, param2);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "lf.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void shutdownGameClient(boolean param0) {
        GzipDecompressor.restoreWindowedDisplay(5);
        if (null != AchievementNotice.field_k) {
          AchievementNotice.detachCanvasInputListeners(AchievementNotice.field_k, (byte) 118);
          RichTextLayout.releaseKeyboardHandler(false);
          ClientClockAndArchiveSupport.releaseMouseHandler(false);
          TextLayoutAndTileSupport.closeUpdateServiceAndCacheFiles((byte) 99);
          if (TileLayoutAndRequestSupport.canSendGameServiceRequests((byte) 69)) {
            LoginPanel.field_D.writeCipheredByte(!param0 ? true : false, 1);
            GamePacketSupport.flushGamePacketBuffer(0, -377);
          }
          NamedSpriteLoader.closeGameConnection(1);
          if (param0) {
            return;
          }
          WeightedLruCache.increaseSoundEffectVolume((byte) 48);
          return;
        }
        RichTextLayout.releaseKeyboardHandler(false);
        ClientClockAndArchiveSupport.releaseMouseHandler(false);
        TextLayoutAndTileSupport.closeUpdateServiceAndCacheFiles((byte) 99);
        if (TileLayoutAndRequestSupport.canSendGameServiceRequests((byte) 69)) {
          LoginPanel.field_D.writeCipheredByte(!param0 ? true : false, 1);
          GamePacketSupport.flushGamePacketBuffer(0, -377);
        }
        NamedSpriteLoader.closeGameConnection(1);
        if (param0) {
          return;
        }
        WeightedLruCache.increaseSoundEffectVolume((byte) 48);
    }

    private WeightedLruCache() throws Throwable {
        throw new Error();
    }

    final Object get(int param0, long param1) {
        StrongCacheEntry var6;
        byte[] var7;
        CacheEntry var9;
        Object var10;
        CacheEntry var11;
        Object var12;
        StrongCacheEntry var6Lifetime1;
        if (param0 == 17699) {
          var11 = (CacheEntry) (this.field_b.get(-1, param1));
          if (var11 == null) {
            return null;
          }
          var12 = var11.getValue((byte) -82);
          if (var12 == null) {
            var11.unlink(5);
            var11.unlinkSecondary((byte) -121);
            this.field_a = this.field_a + var11.field_o;
            return null;
          }
          if (var11.isSoftReference(8)) {
            var6 = new StrongCacheEntry(var12, var11.field_o);
            this.field_b.put(var6, (byte) 93, var11.key);
            this.field_f.addLast(false, var6);
            ((CacheEntry) ((Object) var6)).field_j = 0L;
            var11.unlink(param0 - 17694);
            var11.unlinkSecondary((byte) -69);
          } else {
            this.field_f.addLast(false, var11);
            var11.field_j = 0L;
          }
          return var12;
        }
        var7 = (byte[]) null;
        WeightedLruCache.storeBytes((byte) 50, false, (byte[]) null);
        var9 = (CacheEntry) (this.field_b.get(-1, param1));
        if (var9 == null) {
          return null;
        }
        var10 = var9.getValue((byte) -82);
        if (var10 == null) {
          var9.unlink(5);
          var9.unlinkSecondary((byte) -121);
          this.field_a = this.field_a + var9.field_o;
          return null;
        }
        if (var9.isSoftReference(8)) {
          var6Lifetime1 = new StrongCacheEntry(var10, var9.field_o);
          this.field_b.put(var6Lifetime1, (byte) 93, var9.key);
          this.field_f.addLast(false, var6Lifetime1);
          ((CacheEntry) ((Object) var6Lifetime1)).field_j = 0L;
          var9.unlink(param0 - 17694);
          var9.unlinkSecondary((byte) -69);
        } else {
          this.field_f.addLast(false, var9);
          var9.field_j = 0L;
        }
        return var10;
    }

    private final void unlinkEntry(int param0, CacheEntry param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != null) {
            param1.unlink(param0 + 5);
            param1.unlinkSecondary((byte) -119);
            this.field_a = this.field_a + param1.field_o;
          }
          if (param0 == 0) {
            return;
          }
          this.putWeighted((Object) null, 86, 46, -115L);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("lf.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static void increaseSoundEffectVolume(byte param0) {
        int var1 = 0;
        int var1Lifetime1;
        int var1Lifetime2;
        if (MusicPatchNode.field_g >= 224) {
          SocketConnector.setSoundEffectVolume(256, 9956);
          var1 = 4 / ((param0 - 58) / 47);
          return;
        }
        var1Lifetime1 = MusicPatchNode.field_g % 32;
        SocketConnector.setSoundEffectVolume(MusicPatchNode.field_g + (32 - var1Lifetime1), 9956);
        var1Lifetime2 = 4 / ((param0 - 58) / 47);
    }

    final static Object storeBytes(byte param0, boolean param1, byte[] param2) {
        DirectByteStorage var3 = null;
        RuntimeException var3_ref = null;
        DirectByteStorage stackIn_6_0 = null;
        byte[] stackIn_11_0 = null;
        byte[] stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == null) {
            return null;
          }
          if (param2.length > 136) {
            var3 = new DirectByteStorage();
            ((ByteStorage) ((Object) var3)).setBytes(param2, (byte) -128);
            stackIn_6_0 = var3;
            return stackIn_6_0;
          }
          if (param0 != -43) {
            field_c = 124;
          }
          if (!param1) {
            stackIn_13_0 = (byte[]) (param2);
            return stackIn_13_0;
          }
          stackIn_11_0 = AchievementUnlockEvent.copyBytes((byte) -29, param2);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("lf.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
        field_e = "Name is available";
    }
}
