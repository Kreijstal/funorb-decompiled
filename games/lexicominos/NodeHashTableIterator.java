/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class NodeHashTableIterator implements Iterator {
    private IntrusiveNode nextNode;
    static String field_d;
    private IterableNodeHashTable table;
    private IntrusiveNode lastReturned;
    private int nextBucketIndex;

    private final void reset(byte param0) {
        this.lastReturned = null;
        this.nextBucketIndex = 1;
        this.nextNode = this.table.buckets[0].next;
        if (param0 < 61) {
          NodeHashTableIterator.calculateAndApplyTileDropOffsets((char[][]) null, -45, (int[][]) null);
        }
    }

    final static void calculateAndApplyTileDropOffsets(char[][] param0, int param1, int[][] param2) {
        TileDropComponent var11 = null;
        IntrusiveDeque var4 = null;
        TileDropComponent[] var5 = null;
        int var6 = 0;
        TileDropComponent var7 = null;
        IntrusiveDeque var8 = null;
        TileFallConstraint var9 = null;
        int var10 = Lexicominos.field_L ? 1 : 0;
        try {
          var11 = new TileDropComponent();
          var4 = TileDropGraphBuilder.buildTileFallConstraintGraph(param0, 0, var11);
          var5 = ArchiveLoadStep.initializeTileDropHeap(param1, var4);
          var11.field_q = 0;
          for (var6 = var5.length; var6 > 0; var6--) {
            var7 = var5[0];
            var7.removeFromPriorityHeap(param1 ^ -3, var5);
            var8 = var7.field_k;
            var9 = (TileFallConstraint) (var8.beginForward(true));
            while (var9 != null) {
              if (!(var9.field_k.field_q <= var7.field_q + var9.field_i)) {
                var9.field_k.field_q = var9.field_i + var7.field_q;
                var9.field_k.siftUpByFallDistance(120, var5);
              }
              var9 = (TileFallConstraint) (var8.nextForward(param1 + 2));
            }
          }
          WordBoard.applyTileDropOffsets(var4, param0, param2, 11882);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "vk.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          field_d = (String) null;
        }
    }

    public final boolean hasNext() {
        int fieldTemp$0 = 0;
        int var2;
        var2 = Lexicominos.field_L ? 1 : 0;
        if (this.nextNode != this.table.buckets[this.nextBucketIndex - 1]) {
          return true;
        }
        while (true) {
          if (this.nextBucketIndex >= this.table.bucketCount) {
            return false;
          }
          fieldTemp$0 = this.nextBucketIndex;
          this.nextBucketIndex = this.nextBucketIndex + 1;
          if (this.table.buckets[fieldTemp$0].next == this.table.buckets[-1 + this.nextBucketIndex]) {
            this.nextNode = this.table.buckets[this.nextBucketIndex - 1];
            continue;
          }
          break;
        }
        this.nextNode = this.table.buckets[-1 + this.nextBucketIndex].next;
        return true;
    }

    final static void prepareStartupLogoAnimation(ResourceArchive param0, int param1, PcmStreamMixer param2, int param3) {
        try {
          EmailValidationError.field_c = ValidatedTextField.getConfiguredTickRate(-124) * param3 / 1000;
          SpriteGeometry.loadStartupLogoJingle(param1 ^ param1, param0);
          ClientRuntimeException.loadStartupLogoMeshesAndMaterials(0, param0);
          WordTileAnimation.loadStartupLogoFinalFrameSlices(false, param0);
          MusicPatchNode.initializeLogoSpecularTable(-110);
          ClientStateMarker.prepareStartupLogoGlow(19681);
          PendingIntArrayQuery.field_k = 0 - EmailValidationError.field_c;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "vk.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public final Object next() {
        int fieldTemp$0 = 0;
        IntrusiveNode var1;
        int var2;
        var2 = Lexicominos.field_L ? 1 : 0;
        if (this.nextNode != this.table.buckets[this.nextBucketIndex - 1]) {
          var1 = this.nextNode;
          this.nextNode = var1.next;
          this.lastReturned = var1;
          return var1;
        }
        do {
          if (this.table.bucketCount <= this.nextBucketIndex) {
            return null;
          }
          fieldTemp$0 = this.nextBucketIndex;
          this.nextBucketIndex = this.nextBucketIndex + 1;
          var1 = this.table.buckets[fieldTemp$0].next;
        } while (this.table.buckets[this.nextBucketIndex - 1] == var1);
        this.lastReturned = var1;
        this.nextNode = var1.next;
        return var1;
    }

    final static byte[] readPackedByteArray(int param0, BitPacketBuffer param1, int param2, byte[] param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        byte[] stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = Lexicominos.field_L ? 1 : 0;
        try {
          var4_int = param1.readBits(param2, 26527);
          if (param0 == var4_int) {
            return null;
          }
          if (param3 == null ||
            param3.length != var4_int) {
            param3 = new byte[var4_int];
          }
          var5 = param1.readBits(3, 26527);
          var6 = (byte)param1.readBits(8, 26527);
          if (var5 > 0) {
            for (var7 = 0; var7 < var4_int; var7++) {
              param3[var7] = (byte)(param1.readBits(var5, ClientStateMarker.bitwiseXor(param0, 26527)) + var6);
            }
          } else {
            for (var7 = 0; var4_int > var7; var7++) {
              param3[var7] = (byte)var6;
            }
          }
          stackIn_16_0 = (byte[]) (param3);
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_19_0 = var4;
          stackIn_19_1 = new StringBuilder().append("vk.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final static void handleLoginCapabilityReset(byte param0) {
        RasterState.field_k = false;
        IntroAnimationDecoder.field_a.readUnsignedByte(true);
        int var1 = -124 % ((param0 - 77) / 38);
    }

    public final void remove() {
        if (this.lastReturned == null) {
          throw new IllegalStateException();
        }
        this.lastReturned.unlink((byte) -126);
        this.lastReturned = null;
    }

    NodeHashTableIterator(IterableNodeHashTable param0) {
        this.lastReturned = null;
        try {
          this.table = param0;
          this.reset((byte) 108);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "vk.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearIteratorSupportString(int param0) {
        field_d = null;
        if (param0 != -30230) {
          NodeHashTableIterator.handleLoginCapabilityReset((byte) -80);
        }
    }

    static {
        field_d = "Close";
    }
}
