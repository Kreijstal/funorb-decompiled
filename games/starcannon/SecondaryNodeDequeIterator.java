/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDequeIterator implements Iterator {
    private DualLinkNode field_f;
    private static long[] field_d;
    private DualLinkNode field_i;
    static String field_g;
    static int field_j;
    static int field_h;
    static int field_b;
    static String field_a;
    private SecondaryNodeDeque field_e;
    static int[] field_c;

    final static void transitionToLeaderboardLoginStage(int param0) {
        int var1;
        var1 = -85 / ((54 - param0) / 61);
        if (LoginScreenState.field_a == 10 ||
          !PacketBuffer.alwaysTrue((byte) -72)) {
          NodeHashTableIterator.beginLeaderboardLogin(81);
          LoginScreenState.field_a = 11;
        }
        CommonUiAndMeshRenderingSupport.field_a = true;
    }

    final static void showAccountActionsPanel(int param0) {
        CachedArchiveSource.field_h.replaceContent(20317, new GuestPlayConfirmationForm());
        if (param0 != 11) {
          ResourceArchive var2 = (ResourceArchive) null;
          SecondaryNodeDequeIterator.loadNamedSpriteFrames((String) null, 17, (String) null, (ResourceArchive) null);
        }
    }

    final static Sprite[] loadNamedSpriteFrames(String param0, int param1, String param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        Sprite[] stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = -25 % ((27 - param1) / 58);
          var4_int = param3.getGroupIdByName(param2, false);
          var5 = param3.getFileIdByName(param0, true, var4_int);
          stackIn_1_0 = ProxyAuthenticationRequiredException.loadRgbSpriteFrames(var5, var4_int, (byte) -77, param3);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_4_0 = var4;
          stackIn_4_1 = new StringBuilder().append("ob.A(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public final void remove() {
        if (null == this.field_f) {
          throw new IllegalStateException();
        }
        this.field_f.unlinkSecondary(-6242);
        this.field_f = null;
    }

    public final boolean hasNext() {
        return this.field_e.sentinel != this.field_i;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_g = null;
        field_c = null;
        field_a = null;
        if (param0 != -18147) {
          SecondaryNodeDequeIterator.transitionToLeaderboardLoginStage(102);
        }
    }

    final static String getAccountIdentifierWithFallback(int param0) {
        String var1 = "";
        if (null != EmailValidationAndDialogState.field_c) {
          var1 = EmailValidationAndDialogState.field_c.getAccountIdentifier(190);
        }
        if (param0 < 93) {
          field_a = (String) null;
        }
        if (var1.length() == 0) {
          var1 = BoundedRandomAccessFile.getAccountDisplayName(true);
        }
        if (0 == var1.length()) {
          var1 = QuickChatDefinitionCache.field_c;
        }
        return var1;
    }

    public final Object next() {
        Object var1 = this.field_i;
        if (var1 != this.field_e.sentinel) {
          this.field_i = ((DualLinkNode) (var1)).secondaryNext;
        } else {
          this.field_i = null;
          var1 = null;
        }
        this.field_f = (DualLinkNode) (var1);
        return var1;
    }

    SecondaryNodeDequeIterator(SecondaryNodeDeque param0) {
        this.field_f = null;
        try {
          this.field_e = param0;
          this.field_f = null;
          this.field_i = this.field_e.sentinel.secondaryNext;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ob.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        int var2 = 0;
        int var3 = 0;
        long var0;
        field_d = new long[256];
        for (var2 = 0; var2 < 256; var2++) {
          var0 = (long)var2;
          for (var3 = 0; var3 < 8; var3++) {
            if ((1L & var0) != 1L) {
              var0 = var0 >>> 1;
            } else {
              var0 = var0 >>> 1 ^ -3932672073523589310L;
            }
          }
          field_d[var2] = var0;
        }
        field_a = "Type your age in years";
        field_c = new int[8192];
        field_g = "CRC mismatch - unable to get a valid download. Please check any firewall/antivirus/filtering software.";
    }
}
