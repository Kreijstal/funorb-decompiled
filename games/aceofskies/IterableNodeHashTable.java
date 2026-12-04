/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class IterableNodeHashTable implements Iterable {
    static TextureComponentLayout field_g;
    private int nextBucketIndex;
    int bucketCount;
    private IntrusiveNode iterationCursor;
    private IntrusiveNode lookupCursor;
    IntrusiveNode[] buckets;
    static QuickChatParameterType field_b;

    final IntrusiveNode get(long param0, byte param1) {
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        IntrusiveNode var4 = this.buckets[(int)((long)(this.bucketCount - 1) & param0)];
        this.lookupCursor = var4.next;
        while (this.lookupCursor != var4) {
          if (this.lookupCursor.key == param0) {
            IntrusiveNode var5 = this.lookupCursor;
            this.lookupCursor = this.lookupCursor.next;
            return var5;
          }
          this.lookupCursor = this.lookupCursor.next;
        }
        this.lookupCursor = null;
        if (param1 > 87) {
          return null;
        }
        this.bucketCount = -4;
        return null;
    }

    final static double distanceSquaredBetweenPoints(Vector2 param0, boolean param1, Vector2 param2) {
        String stackIn_8_2 = null;
        String stackIn_11_2 = null;
        try {
          if (param1) {
            double stackIn_2_0 = 0.9309241594003604;
            return stackIn_2_0;
          }
          double var3_double = -param0.x + param2.x;
          double var5 = -param0.y + param2.y;
          double stackIn_4_0 = var3_double * var3_double + var5 * var5;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var3;
          StringBuilder stackIn_7_1 = new StringBuilder().append("lc.A(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          StringBuilder stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_g = null;
        if (!param0) {
          IterableNodeHashTable.clearStaticReferences(false);
        }
        field_b = null;
    }

    final static LoginIdentifierKind readRememberedLoginMethod(int param0, java.applet.Applet param1) {
        String stackIn_19_2 = null;
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          String var2 = MenuTransitionAndNameHash.getCookieValue(param1, "jagex-last-login-method", (byte) -18);
          if (var2 == null) {
            LoginIdentifierKind stackIn_3_0 = NetworkGameClient.field_t;
            return stackIn_3_0;
          }
          LoginIdentifierKind[] var3 = OpenGlFoamWaterReflectionEffect.getSupportedLoginIdentifierKinds((byte) 106);
          if (param0 != 17123) {
            LoginIdentifierKind stackIn_6_0 = (LoginIdentifierKind) null;
            return stackIn_6_0;
          }
          for (int var4 = 0; var4 < var3.length; var4++) {
            LoginIdentifierKind var5 = var3[var4];
            if (var5.matchesLoginIdentifierToken(param0 ^ 17127, var2)) {
              LoginIdentifierKind stackIn_12_0 = var5;
              return stackIn_12_0;
            }
          }
          LoginIdentifierKind stackIn_15_0 = NetworkGameClient.field_t;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2_ref = decompiledCaughtException;
          RuntimeException stackIn_18_0 = var2_ref;
          StringBuilder stackIn_18_1 = new StringBuilder().append("lc.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final IntrusiveNode beginIterationAtBucket(int param0) {
        this.nextBucketIndex = param0;
        return this.next(-71);
    }

    final static ResourceArchive openIndexedResourceArchive(boolean param0, boolean param1, boolean param2, byte param3, int param4, int param5) {
        try {
          Object var6 = null;
          try {
            var6 = null;
            Object var7 = null;
            if (OpenGlNormalMapGenerator.field_d.field_n != null) {
              FramebufferEffect.field_e = new BufferedRandomAccessFile(OpenGlNormalMapGenerator.field_d.field_n, 5200, 0);
              OpenGlNormalMapGenerator.field_d.field_n = null;
              var6 = new SectorCacheStore(255, FramebufferEffect.field_e, new BufferedRandomAccessFile(OpenGlNormalMapGenerator.field_d.field_a, 12000, 0), 2097152);
            }
            if (param3 != -65) {
              ResourceArchive stackIn_4_0 = (ResourceArchive) null;
              return stackIn_4_0;
            }
            if (FramebufferEffect.field_e != null) {
              if (WhirlpoolHasher.field_i == null) {
                WhirlpoolHasher.field_i = new BufferedRandomAccessFile[OpenGlNormalMapGenerator.field_d.field_r.length];
              }
              if (WhirlpoolHasher.field_i[param5] == null) {
                WhirlpoolHasher.field_i[param5] = new BufferedRandomAccessFile(OpenGlNormalMapGenerator.field_d.field_r[param5], 12000, 0);
                OpenGlNormalMapGenerator.field_d.field_r[param5] = null;
              }
              var7 = new SectorCacheStore(param5, FramebufferEffect.field_e, WhirlpoolHasher.field_i[param5], 2097152);
            }
            CachedArchiveProvider var8 = OpenGlClientVertexSource.field_c.getOrCreateArchiveSource((byte) -122, (SectorCacheStore) (var6), (SectorCacheStore) (var7), param2, param5);
            if (param1) {
              var8.prefetchAllGroups(param3 + 63);
            }
            ResourceArchive stackIn_15_0 = new ResourceArchive(var8, param0, param4);
            return stackIn_15_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            Throwable decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (IOException) (Object) decompiledCaughtException;
            throw new RuntimeException(((IOException) (var6)).toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new NodeHashTableIterator(this));
    }

    final IntrusiveNode next(int param0) {
        IntrusiveNode var3;
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (this.nextBucketIndex > 0 &&
          this.iterationCursor != this.buckets[this.nextBucketIndex - 1]) {
          IntrusiveNode var2_ref_wf = this.iterationCursor;
          this.iterationCursor = var2_ref_wf.next;
          return var2_ref_wf;
        }
        int var2 = 35 / ((param0 - 55) / 60);
        do {
          if (this.nextBucketIndex >= this.bucketCount) {
            return null;
          }
          int fieldTemp$0 = this.nextBucketIndex;
          this.nextBucketIndex = this.nextBucketIndex + 1;
          var3 = this.buckets[fieldTemp$0].next;
        } while (var3 == this.buckets[-1 + this.nextBucketIndex]);
        this.iterationCursor = var3.next;
        return var3;
    }

    final void put(int param0, IntrusiveNode param1, long param2) {
        try {
          if (param1.previous != null) {
            param1.unlink(-125);
          }
          IntrusiveNode var5 = this.buckets[(int)(param2 & (long)(param0 + this.bucketCount))];
          param1.next = var5;
          param1.previous = var5.previous;
          param1.previous.next = param1;
          param1.next.previous = param1;
          param1.key = param2;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "lc.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    IterableNodeHashTable(int param0) {
        this.nextBucketIndex = 0;
        this.buckets = new IntrusiveNode[param0];
        this.bucketCount = param0;
        for (int var2 = 0; param0 > var2; var2++) {
          IntrusiveNode dupTemp$0 = new IntrusiveNode();
          IntrusiveNode var3 = dupTemp$0;
          this.buckets[var2] = dupTemp$0;
          var3.next = var3;
          var3.previous = var3;
        }
    }

    static {
        field_g = new TextureComponentLayout(4);
        field_b = new QuickChatParameterType(14, 0, 4, 1);
    }
}
