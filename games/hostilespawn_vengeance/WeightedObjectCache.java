/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedObjectCache {
    static RgbSprite[] field_i;
    static RgbSprite field_h;
    static int field_b;
    static int field_a;
    private IntrusiveNodeHashTable field_e;
    private int field_c;
    private int field_f;
    static int field_j;
    static String field_g;
    private DualLinkDeque field_d;

    private final void putWeighted(int param0, int param1, Object param2, long param3) {
        WeightedCacheEntry var9 = null;
        StrongReferenceCacheEntry var6 = null;
        int var7 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param1 > this.field_c) {
            throw new IllegalStateException();
          }
          this.removeByKey((byte) 122, param3);
          if (param0 >= -3) {
            CharSequence var8 = (CharSequence) null;
            WeightedObjectCache.parseSignedIntInRadix((CharSequence) null, 56, -67);
          }
          this.field_f = this.field_f - param1;
          while (this.field_f < 0) {
            var9 = (WeightedCacheEntry) (this.field_d.removeFirstSecondary(true));
            this.removeEntry(var9, (byte) -111);
          }
          var6 = new StrongReferenceCacheEntry(param2, param1);
          this.field_e.put((byte) 91, param3, var6);
          this.field_d.addLastSecondary(24, var6);
          ((WeightedCacheEntry) ((Object) var6)).field_h = 0L;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "dn.G(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void drawExpandingPaletteRings(int param0, int[] param1, int[] param2, int param3, int param4, int param5) {
        try {
          if (10 > param0) {
            SoftwareRasterizer.addRadialGlow(param3 << 4, param5 << 4, 5 + param0 * 8 << 4, (-1 + param2.length) * (-param0 + 10) / 10, param2);
          }
          SoftwareRasterizer.addRadialGlow(param3 << 4, param5 << 4, -param0 + 20 << 4, param1.length + param4, param1);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "dn.I(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_h = null;
        if (param0 != 16) {
          field_h = (RgbSprite) null;
        }
        field_g = null;
        field_i = null;
    }

    private final void removeEntry(WeightedCacheEntry param0, byte param1) {
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 != null) {
            param0.unlink(112);
            param0.unlinkSecondary(-1);
            this.field_f = this.field_f + param0.field_s;
          }
          if (param1 > -100) {
            WeightedObjectCache.drawShadedHudIcon(53, 84, 84, 69, 81);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("dn.H(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void removeByKey(byte param0, long param1) {
        if (param0 < 110) {
          return;
        }
        WeightedCacheEntry var4 = (WeightedCacheEntry) (this.field_e.get(param1, -1));
        this.removeEntry(var4, (byte) -107);
    }

    final static void drawShadedHudIcon(int param0, int param1, int param2, int param3, int param4) {
        int var7 = 0;
        int var8 = 0;
        int var6 = 0;
        int var9 = 0;
        int var10 = 0;
        RgbSprite var11 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var10 = HostileSpawn.field_I ? 1 : 0;
        try {
          var11 = ShadedMeshRenderer.field_b[param2];
          if (param1 >= -104) {
            WeightedObjectCache.drawShadedHudIcon(-84, -125, 40, 39, 44);
          }
          if (16772608 != param4) {
            var6 = 0;
            for (var7 = 0; var11.field_r > var7; var7++) {
              for (var8 = 0; var8 < var11.field_u; var8++) {
                var9 = var11.field_D[var8 + var6];
                if (0 != var9) {
                  var9 = ((var9 & 16754296) >> 16) / 4 * 262401;
                  SoftwareRasterizer.addPixel(param0 + var8, param3 + var7, var9);
                }
              }
              var6 = var6 + var11.field_u;
            }
            return;
          }
          var11.drawAdditive(param0, param3, 256);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var5), "dn.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static int parseSignedIntInRadix(CharSequence param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 106 / ((-24 - param2) / 54);
          stackIn_1_0 = RegistrationAndIntegerParsing.parseIntInRadix(param1, true, -6514, param0);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_4_0 = var3;
          stackIn_4_1 = new StringBuilder().append("dn.F(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final Object get(int param0, long param1) {
        StrongReferenceCacheEntry var6 = null;
        WeightedCacheEntry var8 = (WeightedCacheEntry) (this.field_e.get(param1, -1));
        if (var8 == null) {
          return null;
        }
        Object var5 = var8.getValue((byte) 103);
        if (param0 != 0) {
          CharSequence var7 = (CharSequence) null;
          WeightedObjectCache.parseSignedIntInRadix((CharSequence) null, -112, 19);
        }
        if (var5 == null) {
          var8.unlink(param0 ^ 117);
          var8.unlinkSecondary(-1);
          this.field_f = this.field_f + var8.field_s;
          return null;
        }
        if (!var8.isSoftReference(param0 ^ 10999)) {
          this.field_d.addLastSecondary(24, var8);
          var8.field_h = 0L;
        } else {
          var6 = new StrongReferenceCacheEntry(var5, var8.field_s);
          this.field_e.put((byte) 108, var8.field_c, var6);
          this.field_d.addLastSecondary(param0 ^ 24, var6);
          ((WeightedCacheEntry) ((Object) var6)).field_h = 0L;
          var8.unlink(115);
          var8.unlinkSecondary(-1);
        }
        return var5;
    }

    final void put(long param0, int param1, Object param2) {
        if (param1 > -49) {
          return;
        }
        try {
          this.putWeighted(-101, 1, param2, param0);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "dn.E(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private WeightedObjectCache() throws Throwable {
        throw new Error();
    }

    static {
        field_b = 0;
        field_a = -1;
        field_j = -1;
        field_g = "Find the exit and flee the base!";
    }
}
