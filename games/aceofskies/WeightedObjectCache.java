/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedObjectCache {
    static boolean field_f;
    static int field_a;
    private IterableNodeHashTable field_b;
    static String field_d;
    private int field_g;
    private IterableDualLinkDeque field_h;
    static int field_e;
    private int field_c;

    final static String joinTextRange(int param0, CharSequence[] param1, int param2, int param3) {
        String stackIn_32_2 = null;
        int var9 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (0 == param0) {
            String stackIn_3_0 = "";
            return stackIn_3_0;
          }
          if (param0 == 1) {
            CharSequence var10 = param1[param3];
            CharSequence var4 = var10;
            if (var4 != null) {
              String stackIn_10_0 = var10.toString();
              return stackIn_10_0;
            }
            String stackIn_8_0 = "null";
            return stackIn_8_0;
          }
          int var4_int = param3 + param0;
          int var5 = 0;
          for (int var6_int = param3; var4_int > var6_int; var6_int++) {
            CharSequence var7_ref_CharSequence = param1[var6_int];
            if (var7_ref_CharSequence == null) {
              var5 += 4;
            } else {
              var5 = var5 + var7_ref_CharSequence.length();
            }
          }
          if (param2 != 21530) {
            WeightedObjectCache.setTooltipAnchor(true, 117, 74);
          }
          StringBuilder var6 = new StringBuilder(var5);
          for (int var7 = param3; var4_int > var7; var7++) {
            CharSequence var8 = param1[var7];
            if (var8 == null) {
              StringBuilder discarded$0 = var6.append("null");
            } else {
              StringBuilder discarded$1 = var6.append(var8);
            }
          }
          String stackIn_28_0 = var6.toString();
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4_ref = decompiledCaughtException;
          RuntimeException stackIn_31_0 = var4_ref;
          StringBuilder stackIn_31_1 = new StringBuilder().append("gq.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void demoteIdleCacheEntries(byte param0, int param1) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        CacheReference var3 = (CacheReference) (this.field_h.first(-115));
        while (var3 != null) {
          if (!var3.isSoftReference(0)) {
            long fieldTemp$0 = var3.secondaryKey + 1L;
            var3.secondaryKey = var3.secondaryKey + 1L;
            if (fieldTemp$0 > (long)param1) {
              SoftCacheReference var4 = new SoftCacheReference(var3.getCachedValue((byte) 74), var3.field_p);
              this.field_b.put(-1, var4, var3.key);
              RendererSelectionState.insertNodeAfter(var4, -30575, var3);
              var3.unlink(-125);
              var3.unlinkSecondaryNode(-115);
            }
          } else if (var3.getCachedValue((byte) 74) == null) {
            var3.unlink(-128);
            var3.unlinkSecondaryNode(-126);
            this.field_g = this.field_g + var3.field_p;
          }
          var3 = (CacheReference) (this.field_h.nextForward(true));
        }
        if (param0 <= -33) {
          return;
        }
        field_a = 98;
    }

    final static void rasterizeHalfBlendedTriangle(byte param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param0 > 95) {
          if (param7 <= param3) {
            if (param3 < param5) {
              OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param2, param5, param1, 14250, param4, SoftwareRasterizer.framebuffer, param7, param3, param6);
              return;
            }
            if (param7 < param5) {
              OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param1, param3, param2, 14250, param4, SoftwareRasterizer.framebuffer, param7, param5, param6);
              return;
            }
            OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param4, param3, param2, 14250, param1, SoftwareRasterizer.framebuffer, param5, param7, param6);
            return;
          }
          if (param7 < param5) {
            OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param4, param5, param1, 14250, param2, SoftwareRasterizer.framebuffer, param3, param7, param6);
            return;
          }
          if (param3 < param5) {
            OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param1, param7, param4, 14250, param2, SoftwareRasterizer.framebuffer, param3, param5, param6);
            return;
          }
          OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param2, param7, param4, 14250, param1, SoftwareRasterizer.framebuffer, param5, param3, param6);
          return;
        }
        WeightedObjectCache.clearWeightedCacheSharedReference(-5);
        if (param7 <= param3) {
          if (param3 < param5) {
            OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param2, param5, param1, 14250, param4, SoftwareRasterizer.framebuffer, param7, param3, param6);
            return;
          }
          if (param7 < param5) {
            OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param1, param3, param2, 14250, param4, SoftwareRasterizer.framebuffer, param7, param5, param6);
            return;
          }
          OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param4, param3, param2, 14250, param1, SoftwareRasterizer.framebuffer, param5, param7, param6);
          return;
        }
        if (param7 < param5) {
          OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param4, param5, param1, 14250, param2, SoftwareRasterizer.framebuffer, param3, param7, param6);
          return;
        }
        if (param3 < param5) {
          OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param1, param7, param4, 14250, param2, SoftwareRasterizer.framebuffer, param3, param5, param6);
          return;
        }
        OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(param2, param7, param4, 14250, param1, SoftwareRasterizer.framebuffer, param5, param3, param6);
    }

    private final void removeEntryAndRestoreCapacity(int param0, CacheReference param1) {
        String stackIn_8_2 = null;
        try {
          if (param0 != 6646) {
            this.getCachedValue(125L, 122);
          }
          if (param1 == null) {
            return;
          }
          param1.unlink(-123);
          param1.unlinkSecondaryNode(-117);
          this.field_g = this.field_g + param1.field_p;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var3;
          StringBuilder stackIn_7_1 = new StringBuilder().append("gq.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final Object getCachedValue(long param0, int param1) {
        CacheReference var7 = (CacheReference) (this.field_b.get(param0, (byte) 106));
        if (var7 == null) {
          return null;
        }
        Object var5 = var7.getCachedValue((byte) 74);
        if (param1 >= -90) {
          this.field_g = 32;
          if (var5 == null) {
            var7.unlink(-124);
            var7.unlinkSecondaryNode(-114);
            this.field_g = this.field_g + var7.field_p;
            return null;
          }
          if (!var7.isSoftReference(0)) {
            this.field_h.addLast((DualLinkNode) (var7), (byte) 85);
            var7.secondaryKey = 0L;
            return var5;
          }
          StrongCacheReference var6 = new StrongCacheReference(var5, var7.field_p);
          this.field_b.put(-1, var6, var7.key);
          this.field_h.addLast((DualLinkNode) (var6), (byte) -74);
          ((CacheReference) ((Object) var6)).secondaryKey = 0L;
          var7.unlink(-128);
          var7.unlinkSecondaryNode(-119);
          return var5;
        }
        if (var5 == null) {
          var7.unlink(-124);
          var7.unlinkSecondaryNode(-114);
          this.field_g = this.field_g + var7.field_p;
          return null;
        }
        if (!var7.isSoftReference(0)) {
          this.field_h.addLast((DualLinkNode) (var7), (byte) 85);
          var7.secondaryKey = 0L;
          return var5;
        }
        StrongCacheReference var6Lifetime1 = new StrongCacheReference(var5, var7.field_p);
        this.field_b.put(-1, var6Lifetime1, var7.key);
        this.field_h.addLast((DualLinkNode) (var6Lifetime1), (byte) -74);
        ((CacheReference) ((Object) var6Lifetime1)).secondaryKey = 0L;
        var7.unlink(-128);
        var7.unlinkSecondaryNode(-119);
        return var5;
    }

    final static void setTooltipAnchor(boolean param0, int param1, int param2) {
        if (!param0) {
          WeightedObjectCache.setTooltipAnchor(false, 19, 116);
          OpenGlRectangleTexture.field_k = param1;
          RegistrationAgreementPane.field_v = param2;
          return;
        }
        OpenGlRectangleTexture.field_k = param1;
        RegistrationAgreementPane.field_v = param2;
    }

    WeightedObjectCache(int param0) {
        this(param0, param0);
    }

    final static int getGlPixelFormat(TextureComponentLayout param0, int param1) {
        String stackIn_25_2 = null;
        try {
          if (param0 == RasterStateSnapshot.field_n) {
            int stackIn_18_0 = 6407;
            return stackIn_18_0;
          }
          if (param0 == IterableNodeHashTable.field_g) {
            int stackIn_3_0 = 6408;
            return stackIn_3_0;
          }
          if (OpenGlIndexBuffer.field_o == param0) {
            int stackIn_6_0 = 6406;
            return stackIn_6_0;
          }
          if (IntrusiveNode.field_d == param0) {
            int stackIn_16_0 = 6409;
            return stackIn_16_0;
          }
          if (param0 == OpenGlMaterialEffect.field_c) {
            int stackIn_10_0 = 6410;
            return stackIn_10_0;
          }
          if (OpenGlTurbulenceVolume.field_r == param0) {
            int stackIn_14_0 = 6145;
            return stackIn_14_0;
          }
          if (param1 != -29824) {
            field_f = true;
          }
          throw new IllegalStateException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_24_0 = var2;
          StringBuilder stackIn_24_1 = new StringBuilder().append("gq.G(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    final Object nextCachedValue(int param0) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        CacheReference var2 = (CacheReference) (this.field_b.next(param0 - 6533));
        while (var2 != null) {
          Object var3 = var2.getCachedValue((byte) 74);
          if (var3 != null) {
            return var3;
          }
          CacheReference var4 = var2;
          var2 = (CacheReference) (this.field_b.next(-64));
          var4.unlink(-125);
          var4.unlinkSecondaryNode(-127);
          this.field_g = this.field_g + var4.field_p;
        }
        if (param0 != 6408) {
          field_a = 59;
          return null;
        }
        return null;
    }

    final void putUnitWeightValue(long param0, Object param1, int param2) {
        try {
          if (param2 > -30) {
            Object var6 = (Object) null;
            this.putWeightedValue(-60L, (byte) -4, -64, (Object) null);
          }
          this.putWeightedValue(param0, (byte) 71, 1, param1);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "gq.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final Object firstCachedValue(byte param0) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        CacheReference var2 = (CacheReference) (this.field_b.beginIterationAtBucket(param0 ^ -16));
        while (var2 != null) {
          Object var3 = var2.getCachedValue((byte) 74);
          if (var3 != null) {
            return var3;
          }
          CacheReference var4 = var2;
          var2 = (CacheReference) (this.field_b.next(-118));
          var4.unlink(-126);
          var4.unlinkSecondaryNode(-116);
          this.field_g = this.field_g + var4.field_p;
        }
        if (param0 != -16) {
          return (Object) null;
        }
        return null;
    }

    private final void removeCachedValue(int param0, long param1) {
        CacheReference var4 = (CacheReference) (this.field_b.get(param1, (byte) 91));
        this.removeEntryAndRestoreCapacity(6646, var4);
        if (param0 > -108) {
          WeightedObjectCache.clearWeightedCacheSharedReference(-85);
          return;
        }
    }

    public static void clearWeightedCacheSharedReference(int param0) {
        field_d = null;
        if (param0 != 6408) {
          WeightedObjectCache.rasterizeHalfBlendedTriangle((byte) 93, -113, 71, 39, 20, -85, -2, -11);
        }
    }

    private final void putWeightedValue(long param0, byte param1, int param2, Object param3) {
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param2 > this.field_c) {
            throw new IllegalStateException();
          }
          this.removeCachedValue(-111, param0);
          this.field_g = this.field_g - param2;
          while (this.field_g < 0) {
            CacheReference var9 = (CacheReference) (this.field_h.removeFirst(false));
            this.removeEntryAndRestoreCapacity(6646, var9);
          }
          StrongCacheReference var6 = new StrongCacheReference(param3, param2);
          int var7 = -16 / ((-52 - param1) / 34);
          this.field_b.put(-1, var6, param0);
          this.field_h.addLast((DualLinkNode) (var6), (byte) 64);
          ((CacheReference) ((Object) var6)).secondaryKey = 0L;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "gq.K(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private WeightedObjectCache(int param0, int param1) {
        this.field_h = new IterableDualLinkDeque();
        this.field_g = param0;
        this.field_c = param0;
        int var3 = 1;
        while (true) {
          if (param0 <= var3 + var3) {
            this.field_b = new IterableNodeHashTable(var3);
            return;
          }
          if (param1 > var3) {
            var3 = var3 + var3;
            continue;
          }
          break;
        }
        this.field_b = new IterableNodeHashTable(var3);
        return;
    }

    static {
        field_d = "Warning: if you quit, you will lose any game you are in the middle of!";
        field_e = 0;
    }
}
