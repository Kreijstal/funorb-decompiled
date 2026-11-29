/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class DualLinkNode extends IntrusiveNode {
    static int[] field_m;
    static String field_l;
    static int field_o;
    static RgbSprite field_n;
    static String field_k;
    DualLinkNode field_i;
    static int field_p;
    long field_h;
    DualLinkNode field_j;

    final static String formatCookieExpiryDate(byte param0, long param1) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        EncodedNameCredentials.field_h.setTime(new Date(param1));
        int var3 = EncodedNameCredentials.field_h.get(7);
        int var4 = EncodedNameCredentials.field_h.get(5);
        int var5 = EncodedNameCredentials.field_h.get(2);
        if (param0 == -41) {
          var6 = EncodedNameCredentials.field_h.get(1);
          var7 = EncodedNameCredentials.field_h.get(11);
          var8 = EncodedNameCredentials.field_h.get(12);
          var9 = EncodedNameCredentials.field_h.get(13);
          return ResourceArchive.field_k[-1 + var3] + ", " + var4 / 10 + var4 % 10 + "-" + CanvasInputAndScoreSubmissionSupport.field_f[var5] + "-" + var6 + " " + var7 / 10 + var7 % 10 + ":" + var8 / 10 + var8 % 10 + ":" + var9 / 10 + var9 % 10 + " GMT";
        }
        PendingServerRequest var10 = (PendingServerRequest) null;
        DualLinkNode.writeServerRequest((PendingServerRequest) null, -84, 103);
        var6Lifetime1 = EncodedNameCredentials.field_h.get(1);
        var7Lifetime1 = EncodedNameCredentials.field_h.get(11);
        var8Lifetime1 = EncodedNameCredentials.field_h.get(12);
        var9Lifetime1 = EncodedNameCredentials.field_h.get(13);
        return ResourceArchive.field_k[-1 + var3] + ", " + var4 / 10 + var4 % 10 + "-" + CanvasInputAndScoreSubmissionSupport.field_f[var5] + "-" + var6Lifetime1 + " " + var7Lifetime1 / 10 + var7Lifetime1 % 10 + ":" + var8Lifetime1 / 10 + var8Lifetime1 % 10 + ":" + var9Lifetime1 / 10 + var9Lifetime1 % 10 + " GMT";
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    final static void writeServerRequest(PendingServerRequest param0, int param1, int param2) {
        CipherPacketBuffer var3 = null;
        try {
          var3 = AccountRequestIdentifier.field_b;
          var3.writeCipheredByte(19319, param1);
          var3.writeByte(param2 ^ 97, param0.field_m);
          if (param2 != 10) {
            field_m = (int[]) null;
          }
          var3.writeShort((byte) -120, param0.field_n);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "dk.OB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_l = null;
        field_m = null;
        if (param0 != 71) {
          return;
        }
        field_n = null;
        field_k = null;
    }

    final void unlinkSecondary(int param0) {
        if (null == this.field_i) {
          return;
        }
        this.field_i.field_j = this.field_j;
        this.field_j.field_i = this.field_i;
        if (param0 == -1) {
          this.field_i = null;
          this.field_j = null;
          return;
        }
        this.field_i = (DualLinkNode) null;
        this.field_i = null;
        this.field_j = null;
    }

    protected DualLinkNode() {
    }

    static {
        field_o = 0;
        field_k = "Email: ";
        field_m = new int[8192];
        field_l = "Go Back";
    }
}
