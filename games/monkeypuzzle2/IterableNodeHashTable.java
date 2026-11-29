/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IterableNodeHashTable implements Iterable {
    IntrusiveNode[] field_f;
    private IntrusiveNode field_a;
    static int field_e;
    int field_d;
    static String field_b;
    static int field_c;

    final static TrackerMusicModule loadTrackerMusicByName(int param0, String param1, String param2, SoundCache param3, ResourceArchive param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        TrackerMusicModule stackIn_2_0 = null;
        TrackerMusicModule stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 2570) {
            stackIn_2_0 = (TrackerMusicModule) null;
            return stackIn_2_0;
          }
          var5_int = param4.getGroupIdByName(param2, (byte) -105);
          var6 = param4.getFileIdByName(param1, var5_int, -28459);
          stackIn_4_0 = PointerAndAppletSupport.loadTrackerMusicById(param4, (byte) 115, param3, var6, var5_int);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("dc.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param4 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new NodeHashTableIterator(this));
    }

    final static void showAccountRegistrationForm(int param0) {
        ResizableModalDialog.field_F = new AccountRegistrationPanel();
        if (param0 == 0) {
          StripedProgressWidget.field_C.replaceContent((byte) 121, ResizableModalDialog.field_F);
          return;
        }
        ResourceArchive var2 = (ResourceArchive) null;
        IterableNodeHashTable.loadTrackerMusicByName(54, (String) null, (String) null, (SoundCache) null, (ResourceArchive) null);
        StripedProgressWidget.field_C.replaceContent((byte) 121, ResizableModalDialog.field_F);
    }

    private IterableNodeHashTable() throws Throwable {
        throw new Error();
    }

    final static void clearMeshFaceDepthBuckets(byte param0) {
        int[] var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var5 = GamePacketBuffer.field_l;
          var1 = var5;
          var2 = 0;
          var3 = var5.length;
          while (var2 < var3) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          if (param0 == 114) {
            return;
          }
          field_c = -18;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1_ref), "dc.E(" + param0 + ')');
        }
    }

    public static void clearIdleDisconnectMessage(int param0) {
        field_b = null;
        if (param0 < 16) {
          IterableNodeHashTable.showAccountRegistrationForm(24);
        }
    }

    final void put(long param0, boolean param1, IntrusiveNode param2) {
        IntrusiveNode var5 = null;
        try {
          if (!param1) {
            IterableNodeHashTable.showAccountRegistrationForm(27);
          }
          if (param2.next != null) {
            param2.unlink(-19822);
          }
          var5 = this.field_f[(int)(param0 & (long)(this.field_d - 1))];
          param2.next = var5.next;
          param2.previous = var5;
          param2.next.previous = param2;
          param2.previous.next = param2;
          param2.key = param0;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "dc.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final IntrusiveNode get(byte param0, long param1) {
        IntrusiveNode var4;
        IntrusiveNode var5;
        int var6;
        IntrusiveNode var5Lifetime1;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        var4 = this.field_f[(int)((long)(-1 + this.field_d) & param1)];
        if (param0 <= -70) {
          this.field_a = var4.previous;
          while (true) {
            if (this.field_a == var4) {
              this.field_a = null;
              return null;
            }
            if (~this.field_a.key != ~param1) {
              this.field_a = this.field_a.previous;
              continue;
            }
            break;
          }
          var5 = this.field_a;
          this.field_a = this.field_a.previous;
          return var5;
        }
        this.iterator();
        this.field_a = var4.previous;
        while (true) {
          if (this.field_a == var4) {
            this.field_a = null;
            return null;
          }
          if (~this.field_a.key != ~param1) {
            this.field_a = this.field_a.previous;
            continue;
          }
          break;
        }
        var5Lifetime1 = this.field_a;
        this.field_a = this.field_a.previous;
        return var5Lifetime1;
    }

    static {
        field_b = "We closed the connection because the game was left unattended for 20 minutes. Please feel free to reconnect immediately if you are there.";
        field_c = 0;
    }
}
