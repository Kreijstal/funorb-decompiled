/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IterableNodeHashTable implements Iterable {
    static ChatMessage[] field_d;
    static String field_g;
    private IntrusiveNode field_f;
    int field_b;
    static String[] field_a;
    IntrusiveNode[] field_e;
    static int field_c;

    final static void showLoginWithRememberedCredentials(byte param0) {
        AccountNameValidationResult.showLoginDialogWithCredentials(12, MembershipScreenshotPreview.field_c, true, DualLinkHashTable.field_a);
        ArchiveGroupLoadingStatus.field_a = true;
        if (param0 <= 62) {
          String var2 = (String) null;
          IterableNodeHashTable.replaceAllLiteral((String) null, (String) null, (String) null, -14);
        }
    }

    final static String replaceAllLiteral(String param0, String param1, String param2, int param3) {
        StringBuilder discarded$2 = null;
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        String stackIn_3_0 = null;
        String stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        StringBuilder var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        var12 = stellarshard.field_B;
        try {
          var4_int = param0.length();
          if (param3 > -41) {
            stackIn_3_0 = (String) null;
            return stackIn_3_0;
          }
          var5 = param1.length();
          var6 = param2.length();
          if (0 == var5) {
            throw new IllegalArgumentException("Key cannot have zero length");
          }
          var7 = var4_int;
          var8 = var6 - var5;
          if (var8 != 0) {
            var9_int = 0;
            while (true) {
              var9_int = param0.indexOf(param1, var9_int);
              if (var9_int < 0) {
                break;
              }
              var7 = var7 + var8;
              var9_int = var9_int + var5;
            }
          }
          var9 = new StringBuilder(var7);
          var10 = 0;
          while (true) {
            var11 = param0.indexOf(param1, var10);
            if (0 > var11) {
              discarded$2 = var9.append(param0.substring(var10));
              stackIn_17_0 = var9.toString();
              return stackIn_17_0;
            }
            discarded$0 = var9.append(param0.substring(var10, var11));
            discarded$1 = var9.append(param2);
            var10 = var11 + var5;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_20_0 = var4;
          stackIn_20_1 = new StringBuilder().append("ai.B(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void openLoginDialog(boolean param0, int param1, String param2, boolean param3) {
        try {
          AchievementNotification.resetAccountFlowState(param1 ^ 0);
          IsaacRandom.field_d.closeAllDialogs((byte) 16);
          PendingProgressQuery.field_r = new LoginPanel(FullscreenFocusCanvas.field_a, (String) null, SoundCache.field_a, param3, param0);
          AccountDialogState.field_f = new StandardContentDialog(IsaacRandom.field_d, PendingProgressQuery.field_r);
          IsaacRandom.field_d.showDialog((byte) -128, (UiWidget) (AccountDialogState.field_f));
          if (param1 != -1) {
            IterableNodeHashTable.resetStaticState(100);
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ai.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final IntrusiveNode get(long param0, int param1) {
        IntrusiveNode var4;
        IntrusiveNode var5;
        int var6;
        var6 = stellarshard.field_B;
        var4 = this.field_e[(int)((long)(param1 + this.field_b) & param0)];
        this.field_f = var4.next;
        while (true) {
          if (this.field_f == var4) {
            this.field_f = null;
            return null;
          }
          if (~this.field_f.key != ~param0) {
            this.field_f = this.field_f.next;
            continue;
          }
          break;
        }
        var5 = this.field_f;
        this.field_f = this.field_f.next;
        return var5;
    }

    final void put(byte param0, IntrusiveNode param1, long param2) {
        IntrusiveNode var5 = null;
        try {
          if (null != param1.previous) {
            param1.unlink(20);
          }
          var5 = this.field_e[(int)((long)(this.field_b - 1) & param2)];
          param1.next = var5;
          if (param0 <= 1) {
            IterableNodeHashTable.showLoginWithRememberedCredentials((byte) 37);
          }
          param1.previous = var5.previous;
          param1.previous.next = param1;
          param1.next.previous = param1;
          param1.key = param2;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ai.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new NodeHashTableIterator(this));
    }

    private IterableNodeHashTable() throws Throwable {
        throw new Error();
    }

    public static void resetStaticState(int param0) {
        field_d = null;
        field_g = null;
        field_a = null;
        if (param0 != -1) {
          field_c = -21;
        }
    }

    static {
        field_c = 100;
        field_a = new String[]{"£3.20", "€4.25", "US$ 5.00", "Can$ 4.95", "Aus$ 6.50", "Krn 29.95", "", "Rp 160", "Rng 17.95", "NZ$ 7.95", "SG$ 6.95", "Krn 44.95", "R$ 7,00"};
    }
}
