/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class NodeHashTableIterator implements Iterator {
    static int field_e;
    static Sprite field_a;
    private IterableNodeHashTable table;
    private IntrusiveNode lastReturned;
    private int nextBucketIndex;
    private IntrusiveNode nextNode;

    public final boolean hasNext() {
        IntrusiveNode[] fieldTemp$0 = null;
        int fieldTemp$1 = 0;
        int var2;
        var2 = MinerDisturbance.field_ab;
        if (this.table.buckets[this.nextBucketIndex - 1] != this.nextNode) {
          return true;
        }
        while (true) {
          if (this.nextBucketIndex >= this.table.bucketCount) {
            return false;
          }
          fieldTemp$0 = this.table.buckets;
          fieldTemp$1 = this.nextBucketIndex;
          this.nextBucketIndex = this.nextBucketIndex + 1;
          if (fieldTemp$0[fieldTemp$1].field_f == this.table.buckets[-1 + this.nextBucketIndex]) {
            this.nextNode = this.table.buckets[-1 + this.nextBucketIndex];
            continue;
          }
          break;
        }
        this.nextNode = this.table.buckets[this.nextBucketIndex - 1].field_f;
        return true;
    }

    final static void serviceAudioOutputs(int param0) {
        SoundEffectPlayback var1 = null;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        SoundEffectPlayback var1Lifetime1;
        var2 = MinerDisturbance.field_ab;
        try {
          RankingQuery.field_o.serviceOutput();
          GamePacketInput.field_b.serviceOutput();
          SoundEffectPlayback.field_s = SoundEffectPlayback.field_s - 1;
          if (SoundEffectPlayback.field_s == 0) {
            SoundEffectPlayback.field_s = 200;
            var1 = (SoundEffectPlayback) (ArchiveLoadRequirement.field_b.beginForward(114));
            while (var1 != null) {
              if (!var1.field_p.isLinked(121)) {
                var1.unlink(param0 + 6163);
              }
              var1 = (SoundEffectPlayback) (ArchiveLoadRequirement.field_b.nextForward((byte) 56));
            }
            if (null != GameAppletShell.field_c) {
              var1Lifetime1 = (SoundEffectPlayback) (GameAppletShell.field_c.beginForward(114));
              while (var1Lifetime1 != null) {
                if (!var1Lifetime1.field_p.isLinked(122)) {
                  var1Lifetime1.unlink(34);
                }
                var1Lifetime1 = (SoundEffectPlayback) (GameAppletShell.field_c.nextForward((byte) 56));
              }
            }
          }
          if (param0 != -6129) {
            return;
          }
          if (null != MineMusicAndScoreState.field_a) {
            if (MineMusicAndScoreState.field_a.isMidiReady((byte) -114)) {
              return;
            }
            ActiveDialogState.field_b = null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1_ref), "gb.D(" + param0 + ')');
        }
    }

    public static void clearMinePhysicsText(int param0) {
        field_a = null;
        if (param0 <= -77) {
          return;
        }
        NodeHashTableIterator.serviceAudioOutputs(92);
    }

    public final Object next() {
        IntrusiveNode[] fieldTemp$0 = null;
        int fieldTemp$1 = 0;
        IntrusiveNode var1;
        int var2;
        var2 = MinerDisturbance.field_ab;
        if (this.nextNode != this.table.buckets[this.nextBucketIndex - 1]) {
          var1 = this.nextNode;
          this.lastReturned = var1;
          this.nextNode = var1.field_f;
          return var1;
        }
        do {
          if (this.table.bucketCount <= this.nextBucketIndex) {
            return null;
          }
          fieldTemp$0 = this.table.buckets;
          fieldTemp$1 = this.nextBucketIndex;
          this.nextBucketIndex = this.nextBucketIndex + 1;
          var1 = fieldTemp$0[fieldTemp$1].field_f;
        } while (this.table.buckets[this.nextBucketIndex - 1] == var1);
        this.nextNode = var1.field_f;
        this.lastReturned = var1;
        return var1;
    }

    private final void reset(int param0) {
        this.lastReturned = null;
        if (param0 > 113) {
          this.nextNode = this.table.buckets[0].field_f;
          this.nextBucketIndex = 1;
          return;
        }
        this.lastReturned = (IntrusiveNode) null;
        this.nextNode = this.table.buckets[0].field_f;
        this.nextBucketIndex = 1;
    }

    final static void beginLoginWithRetainedText(int param0, String param1) {
        ByteArrayPoolSupport.setOptionalLoginText(-18473, param1);
        if (param0 > -110) {
          return;
        }
        try {
          DirectByteStorage.showLoginProgressDialog(false, LoginAndMineState.field_a, 0);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "gb.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    NodeHashTableIterator(IterableNodeHashTable param0) {
        this.lastReturned = null;
        try {
          this.table = param0;
          this.reset(123);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "gb.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void remove() {
        if (null == this.lastReturned) {
          throw new IllegalStateException();
        }
        this.lastReturned.unlink(34);
        this.lastReturned = null;
    }

    static {
        field_e = 0;
    }
}
