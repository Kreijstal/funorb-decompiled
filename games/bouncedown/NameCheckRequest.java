/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameCheckRequest {
    private boolean field_f;
    private String field_a;
    private boolean field_h;
    static QuickChatCommandType field_c;
    static String field_e;
    static int[] field_i;
    static byte[][] field_b;
    static String field_d;
    static int[] field_g;

    final boolean getResult(int param0) {
        if (param0 < 37) {
          return false;
        }
        return this.field_f;
    }

    final void complete(boolean param0, byte param1) {
        this.field_h = true;
        this.field_f = param0 ? true : false;
        int var3 = -101 / ((2 - param1) / 36);
    }

    final String getName(byte param0) {
        if (param0 > -30) {
          return (String) null;
        }
        return this.field_a;
    }

    final boolean isComplete(int param0) {
        if (param0 != 1000) {
          return false;
        }
        return this.field_h;
    }

    final static void writeAchievementSubmission(AchievementSubmission param0, int param1, int param2) {
        CipherPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = ReflectionCheck.field_p;
          var5.writeCipheredByte(true, param1);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(1, (byte) 107);
          var5.writeByte(param0.field_g, (byte) 54);
          var5.writeByte(param0.field_i, (byte) 48);
          if (param2 != -22762) {
            NameCheckRequest.clearStaticReferences((byte) 16);
          }
          var5.writeInt(param0.field_h, (byte) 101);
          var5.writeInt(param0.field_k, (byte) 97);
          var5.writeInt(param0.field_j, (byte) 124);
          var5.writeInt(param0.field_o, (byte) 106);
          var5.appendCrc32(var4, param2 ^ 22761);
          var5.backpatchByteLength(-var4 + var5.position, true);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "qh.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_i = null;
        field_g = null;
        if (param0 == -101) {
          field_b = (byte[][]) null;
          field_d = null;
          field_e = null;
          field_c = null;
          return;
        }
        NameCheckRequest.clearStaticReferences((byte) 75);
        field_b = (byte[][]) null;
        field_d = null;
        field_e = null;
        field_c = null;
    }

    NameCheckRequest(String param0) {
        this.field_f = false;
        this.field_h = false;
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "qh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = new QuickChatCommandType(1, 2, 2, 0);
        field_b = new byte[1000][];
        field_g = new int[12];
        field_d = "Passwords must be between 5 and 20 letters and numbers";
    }
}
