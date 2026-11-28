/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class AwtRasterBuffer {
    static boolean field_c;
    static int[] field_i;
    static String field_d;
    int field_b;
    int field_h;
    static volatile boolean field_f;
    static int field_a;
    java.awt.Image field_e;
    int[] field_g;

    final static void consumeQueuedFourWordResponse(byte param0) {
        AccountNameFormatter var1 = (AccountNameFormatter) (DiskArchiveRequest.field_t.beginForward((byte) -71));
        if (var1 == null) {
          ClientConnectionSupport.closeGameConnection((byte) 18);
          return;
        }
        CipherPacketBuffer var2 = TaggedServerDataRequest.field_g;
        var2.readInt(-3);
        var2.readInt(-3);
        var2.readInt(-3);
        var2.readInt(-3);
        var1.unlink(2);
        if (param0 >= 99) {
          return;
        }
        AwtRasterBuffer.clearStaticReferences(-125);
    }

    final static LoginNameValue createCurrentLoginIdentity(int param0) {
        if (param0 != 30923) {
          return (LoginNameValue) null;
        }
        String var1 = LoginHandshakeStage.getLoginTextForState((byte) -115);
        if (var1 == null) {
          return new LoginNameValue(LoginHandshakeStage.getLoginTextForState((byte) -115), ArchiveLoadStep.isDisplayNameRequestPending(255));
        }
        if (var1.indexOf('@') >= 0) {
          var1 = "";
          return new LoginNameValue(LoginHandshakeStage.getLoginTextForState((byte) -115), ArchiveLoadStep.isDisplayNameRequestPending(255));
        }
        return new LoginNameValue(LoginHandshakeStage.getLoginTextForState((byte) -115), ArchiveLoadStep.isDisplayNameRequestPending(255));
    }

    abstract void drawImage(int param0, int param1, java.awt.Graphics param2, int param3);

    final void setAsRasterTarget(int param0) {
        SoftwareRasterizer.setRasterBuffer(this.field_g, this.field_h, this.field_b);
        if (param0 != 64) {
          AwtRasterBuffer.clearStaticReferences(-45);
        }
    }

    final static boolean containsPointInRectangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        if (param2 > -42) {
          return true;
        }
        if (param5 < param1) {
          return false;
        }
        if (param5 >= param1 + param4) {
          return false;
        }
        if (param6 < param0) {
          return false;
        }
        if (param0 + param3 > param6) {
          return true;
        }
        return false;
    }

    abstract void initialize(int param0, byte param1, java.awt.Component param2, int param3);

    public static void clearStaticReferences(int param0) {
        int var1 = -119 % ((param0 + 58) / 47);
        field_d = null;
        field_i = null;
    }

    static {
        field_d = "Passwords can only contain letters and numbers";
        field_f = false;
    }
}
