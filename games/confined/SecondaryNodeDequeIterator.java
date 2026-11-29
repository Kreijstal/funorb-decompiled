/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDequeIterator implements Iterator {
    static String field_a;
    private DualLinkNode nextNode;
    private DualLinkNode lastReturned;
    private IntrusiveDeque deque;
    static String field_e;

    final static byte[] decompressArchiveContainer(int param0, byte[] param1) {
        byte[] stackIn_7_0 = null;
        byte[] stackIn_21_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        Throwable decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        byte[] var6_ref_byte__ = null;
        byte[] var7 = null;
        Object var8 = null;
        PacketBuffer var10 = null;
        byte[] var11 = null;
        byte[] var12 = null;
        byte[] var13 = null;
        byte[] var14 = null;
        try {
          var10 = new PacketBuffer(param1);
          var3 = 94 % ((53 - param0) / 46);
          var4 = var10.readUnsignedByte(32);
          var5 = var10.readInt((byte) 46);
          if (var5 >= 0 && (MouseIdleAndGameOverState.field_a == 0 ||
            !(var5 > MouseIdleAndGameOverState.field_a))) {
            if (var4 == 0) {
              var13 = new byte[var5];
              var11 = var13;
              var6_ref_byte__ = var11;
              var10.readBytes(0, (byte) 122, var5, var13);
              stackIn_7_0 = var6_ref_byte__;
              return stackIn_7_0;
            }
            var6 = var10.readInt((byte) 51);
            if (var6 >= 0 && (MouseIdleAndGameOverState.field_a == 0 ||
              !(MouseIdleAndGameOverState.field_a < var6))) {
              var14 = new byte[var6];
              var12 = var14;
              var7 = var12;
              if (var4 != 1) {
                var8 = RankingAndClientResources.field_d;
                synchronized (var8) {
                  RankingAndClientResources.field_d.decompress(false, var14, var10);
                }
              } else {
                Bzip2Decompressor.decompress(var14, var6, param1, var5, 9);
              }
              stackIn_21_0 = var7;
              return stackIn_21_0;
            }
            throw new RuntimeException();
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("tm.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    public final Object next() {
        Object var1 = this.nextNode;
        if (var1 != this.deque.sentinel) {
          this.nextNode = ((DualLinkNode) (var1)).field_o;
        } else {
          this.nextNode = null;
          var1 = null;
        }
        this.lastReturned = (DualLinkNode) (var1);
        return var1;
    }

    final static RememberedLoginMethod readRememberedLoginMethod(java.applet.Applet param0, int param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        RememberedLoginMethod[] var3 = null;
        int var4 = 0;
        RememberedLoginMethod var5 = null;
        int var6 = 0;
        RememberedLoginMethod stackIn_3_0 = null;
        RememberedLoginMethod stackIn_9_0 = null;
        RememberedLoginMethod stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Confined.field_J ? 1 : 0;
        try {
          var2 = PendingAccountFormState.getCookieValue("jagex-last-login-method", (byte) 79, param0);
          if (var2 == null) {
            stackIn_3_0 = ArchiveProvider.field_f;
            return stackIn_3_0;
          }
          var3 = TextHotspotBounds.listLoginMethodPreferences(68);
          var4 = 0;
          if (param1 > -3) {
            field_e = (String) null;
          }
          while (true) {
            if (var4 >= var3.length) {
              stackIn_12_0 = ArchiveProvider.field_f;
              return stackIn_12_0;
            }
            var5 = var3[var4];
            if (!var5.matchesLoginMethodToken(var2, -5851)) {
              var4++;
              continue;
            }
            break;
          }
          stackIn_9_0 = var5;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_15_0 = var2_ref;
          stackIn_15_1 = new StringBuilder().append("tm.D(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void remove() {
        if (this.lastReturned == null) {
          throw new IllegalStateException();
        }
        this.lastReturned.unlinkSecondary(true);
        this.lastReturned = null;
    }

    final static void decodePackedChatFilterSettings(int param0, int param1) {
        WidgetStyleNode.field_t = param1 >> 4 & 3;
        LoginFactoryAndRuntimeSupport.field_m = (12 & param1) >> 2;
        if (param0 > -121) {
          field_e = (String) null;
        }
        if (!(WidgetStyleNode.field_t <= 2)) {
          WidgetStyleNode.field_t = 2;
        }
        if (2 < LoginFactoryAndRuntimeSupport.field_m) {
          LoginFactoryAndRuntimeSupport.field_m = 2;
        }
        SecondaryNodeDeque.field_c = 3 & param1;
        if (!(SecondaryNodeDeque.field_c <= 2)) {
          SecondaryNodeDeque.field_c = 2;
        }
    }

    public final boolean hasNext() {
        return this.deque.sentinel != this.nextNode;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        int var1 = -25 / ((param0 - 10) / 55);
        field_e = null;
    }

    SecondaryNodeDequeIterator(IntrusiveDeque param0) {
        this.lastReturned = null;
        try {
          this.deque = param0;
          this.lastReturned = null;
          this.nextNode = this.deque.sentinel.field_o;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "tm.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = "Press <%0> to fire homing missiles";
        field_a = "Try again";
    }
}
