/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class WeightedObjectCache {
    static String field_a;
    static java.awt.Image field_i;
    static int keyQueueRead;
    private int field_g;
    private int field_b;
    private IterableNodeHashTable field_e;
    private SecondaryNodeDeque field_h;
    static String field_c;
    static String field_d;

    final static void reportClientError(Throwable param0, int param1, String param2) {
        try {
          PlatformTaskDispatcher stackIn_14_0;
          boolean stackIn_14_1;
          java.net.URL stackIn_14_2;
          java.net.URL stackIn_14_3;
          java.net.URL stackIn_14_4;
          StringBuilder stackIn_14_5;
          java.net.URL stackIn_15_2;
          java.net.URL stackIn_15_3;
          String stackIn_15_6;
          Throwable decompiledCaughtException = null;
          String var3 = null;
          Exception var3_ref = null;
          PlatformTask var4 = null;
          DataInputStream var5 = null;
          int var6 = 0;
          String var7 = null;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          var6 = TrackController.field_F ? 1 : 0;
          try {
            var3 = "";
            if (param0 != null) {
              var3 = AccountNameValidationResult.formatCompactExceptionTrace(false, param0);
            }
            if (param2 != null) {
              if (param0 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param2;
            }
            GameApplet.printClientError((byte) 53, var3);
            var7 = AchievementIconResources.replaceSubstring(var3, (byte) -82, "%3a", ":");
            var8 = AchievementIconResources.replaceSubstring(var7, (byte) -82, "%40", "@");
            var9 = AchievementIconResources.replaceSubstring(var8, (byte) -82, "%26", "&");
            var10 = AchievementIconResources.replaceSubstring(var9, (byte) -82, "%23", "#");
            if (param1 != 0) {
              return;
            }
            if (null == AppletAndFaceSortState.field_b) {
              return;
            }
            stackIn_14_0 = GameApplet.field_f;
            stackIn_14_1 = false;
            stackIn_14_2 = null;
            stackIn_14_3 = null;
            stackIn_14_4 = AppletAndFaceSortState.field_b.getCodeBase();
            stackIn_14_5 = new StringBuilder().append("clienterror.ws?c=").append(GameKeyHandler.field_a).append("&u=");
            if (null != PasswordLengthRules.field_b) {
              stackIn_15_2 = null;
              stackIn_15_3 = null;
              stackIn_15_6 = PasswordLengthRules.field_b;
            } else {
              stackIn_15_2 = null;
              stackIn_15_3 = null;
              stackIn_15_6 = "" + TextHotspotBounds.field_p;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_14_0).requestUrlStream(stackIn_14_1, new java.net.URL(stackIn_14_4, ((StringBuilder) (Object) stackIn_14_5).append(stackIn_15_6).append("&v1=").append(PlatformTaskDispatcher.field_e).append("&v2=").append(PlatformTaskDispatcher.field_g).append("&e=").append(var10).toString()));
            while (0 == var4.status) {
              MidiInstrumentNoteUsage.sleepMillis(1L, false);
            }
            if (var4.status == 1) {
              var5 = (DataInputStream) (var4.result);
              var5.read();
              var5.close();
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static MeshMaterial[] decodeLogoMaterialTable(int param0, BitPacketBuffer param1) {
        int var5 = 0;
        MeshMaterial[] stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        MeshMaterial[] var4 = null;
        MeshMaterial var6 = null;
        int var6_int = 0;
        int var7 = 0;
        var7 = TrackController.field_F ? 1 : 0;
        try {
          var2_int = param1.readBits(param0 ^ 12, 8);
          if (var2_int > 0) {
            return null;
          }
          var3 = param1.readBits(0, param0);
          var4 = new MeshMaterial[var3];
          for (var5 = 0; var3 > var5; var5++) {
            if (ValidatedTextField.readBooleanBit((byte) -68, param1)) {
              var6 = new MeshMaterial();
              param1.readBits(0, 24);
              param1.readBits(0, 24);
              var6.field_a = param1.readBits(param0 ^ 12, 24);
              param1.readBits(0, 9);
              param1.readBits(0, 12);
              param1.readBits(param0 - 12, 12);
              param1.readBits(0, 12);
              var4[var5] = var6;
            } else {
              var6_int = param1.readBits(0, PacketBuffer.signedBitLength((byte) -98, -1 + var5));
              var4[var5] = var4[var6_int];
            }
          }
          stackIn_12_0 = var4;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("hb.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final Object get(long param0, byte param1) {
        StrongObjectCacheEntry var7 = null;
        WeightedObjectCacheEntry var8 = (WeightedObjectCacheEntry) (this.field_e.get(param0, 20));
        int var5 = 79 / ((param1 + 50) / 50);
        if (var8 == null) {
          return null;
        }
        Object var6 = var8.getValue((byte) 52);
        if (var6 != null) {
          if (!var8.isSoftReference(-19429)) {
            this.field_h.addLast(var8, 8466);
            var8.field_m = 0L;
          } else {
            var7 = new StrongObjectCacheEntry(var6, var8.field_o);
            this.field_e.put(var7, var8.key, -1);
            this.field_h.addLast(var7, 8466);
            ((WeightedObjectCacheEntry) ((Object) var7)).field_m = 0L;
            var8.unlink(-57);
            var8.unlinkSecondary(0);
          }
          return var6;
        }
        var8.unlink(-110);
        var8.unlinkSecondary(0);
        this.field_g = this.field_g + var8.field_o;
        return null;
    }

    private final void removeEntry(byte param0, WeightedObjectCacheEntry param1) {
        RuntimeException var3 = null;
        String var4 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -92) {
            var4 = (String) null;
            WeightedObjectCache.reportClientError((Throwable) null, 126, (String) null);
          }
          if (param1 == null) {
            return;
          }
          param1.unlink(-113);
          param1.unlinkSecondary(0);
          this.field_g = this.field_g + param1.field_o;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("hb.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    private final void remove(long param0, int param1) {
        WeightedObjectCacheEntry var4 = (WeightedObjectCacheEntry) (this.field_e.get(param0, 20));
        if (param1 < -68) {
          this.removeEntry((byte) -108, var4);
          return;
        }
        field_c = (String) null;
        this.removeEntry((byte) -108, var4);
    }

    private final void putWeighted(int param0, int param1, long param2, Object param3) {
        WeightedObjectCacheEntry var8 = null;
        StrongObjectCacheEntry var6 = null;
        int var7 = TrackController.field_F ? 1 : 0;
        if (this.field_b < param0) {
          throw new IllegalStateException();
        }
        this.remove(param2, -89);
        this.field_g = this.field_g - param0;
        while (this.field_g < 0) {
          var8 = (WeightedObjectCacheEntry) (this.field_h.removeFirst(65));
          this.removeEntry((byte) -103, var8);
        }
        if (param1 >= -53) {
          return;
        }
        try {
          var6 = new StrongObjectCacheEntry(param3, param0);
          this.field_e.put(var6, param2, -1);
          this.field_h.addLast(var6, 8466);
          ((WeightedObjectCacheEntry) ((Object) var6)).field_m = 0L;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "hb.D(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private WeightedObjectCache() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        field_d = null;
        field_i = null;
        if (param0) {
          field_i = (java.awt.Image) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final void put(int param0, Object param1, long param2) {
        try {
          this.putWeighted(1, -84, param2, param1);
          if (param0 >= -26) {
            this.get(-15L, (byte) -124);
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "hb.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_a = "OK";
        field_d = "Type your password again to make sure it's correct";
        field_c = "Time bonus: ";
        keyQueueRead = 0;
    }
}
