/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequest extends DualLinkNode {
    volatile boolean field_A;
    boolean field_x;
    static EmailValidationError field_w;
    boolean field_C;
    static QuickChatParameterType field_u;
    static int field_v;
    static String field_y;
    static String field_s;
    static int[] field_p;
    static boolean field_r;
    static String field_t;
    static AdminCheatOverlay[] field_B;
    static QuickChatParameterType field_z;
    static String field_q;

    public static void clearClientUiAndSpriteStatics(boolean param0) {
        field_t = null;
        field_s = null;
        field_z = null;
        if (param0) {
          field_w = null;
          field_u = null;
          field_B = null;
          field_p = null;
          field_y = null;
          field_q = null;
          return;
        }
        ArchiveRequest.releasePointerInputLock((byte) -6);
        field_w = null;
        field_u = null;
        field_B = null;
        field_p = null;
        field_y = null;
        field_q = null;
    }

    abstract byte[] getData(boolean param0);

    abstract int getProgressPercent(int param0);

    final static void releasePointerInputLock(byte param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (null == ClientSharedState.mouseHandler) {
          if (param0 >= 81) {
            return;
          }
          field_y = (String) null;
          return;
        }
        var1 = ClientSharedState.mouseHandler;
        synchronized (var1) {
          ClientSharedState.mouseHandler = null;
        }
        if (param0 < 81) {
          field_y = (String) null;
        }
    }

    ArchiveRequest() {
        this.field_A = true;
    }

    static {
        field_w = new EmailValidationError();
        field_y = "As you are under 13, we won't save your email address on our systems. Your email address will still be used to log in, but you won't recieve any emails from Jagex. For more information, please check the relevant parts of our <%0><hotspot=0>Terms and Conditions</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
        field_s = "OBJECTIVE FAILED";
        field_t = "Undo troop placement";
        field_u = new QuickChatParameterType(4, 1, 1, 1);
        field_B = new AdminCheatOverlay[]{new AdminCheatOverlay(0), new AdminCheatOverlay(1), new AdminCheatOverlay(2), new AdminCheatOverlay(3), new AdminCheatOverlay(4), new AdminCheatOverlay(5), new AdminCheatOverlay(6), new AdminCheatOverlay(7), new AdminCheatOverlay(8)};
        field_z = new QuickChatParameterType(1, 2, 2, 0);
        field_q = "Reload ";
    }
}
