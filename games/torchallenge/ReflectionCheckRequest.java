/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReflectionCheckRequest extends IntrusiveNode {
    PlatformTask[] field_q;
    static String field_z;
    int[] field_o;
    int field_p;
    byte[][][] field_s;
    PlatformTask[] field_j;
    static int[] field_n;
    static String field_v;
    int field_l;
    static String field_y;
    int[] field_u;
    static String field_r;
    int[] field_t;
    static String field_i;
    static int[][][] field_k;
    static boolean field_x;
    static int field_w;
    static boolean field_m;

    public static void clearStaticReferences(int param0) {
        field_r = null;
        field_n = null;
        field_k = (int[][][]) null;
        field_z = null;
        if (param0 == -16742) {
          field_y = null;
          field_i = null;
          field_v = null;
          return;
        }
        ReflectionCheckRequest.clearStaticReferences(-119);
        field_y = null;
        field_i = null;
        field_v = null;
    }

    final static void showLoginProgressDialog(byte param0, String param1, boolean param2) {
        try {
          HighscoreQuery.field_C = param2;
          ClientClockAndInterfaceSupport.field_e = true;
          IntrusiveNode.field_c = new ProgressMessageDialog(LoginCredentials.field_b, MusicPatchNode.field_H, param1, SavedGameLoadRequest.field_m, HighscoreQuery.field_C);
          LoginCredentials.field_b.showDialog((byte) 73, (UiComponent) (IntrusiveNode.field_c));
          if (param0 != -116) {
            field_y = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "gh.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    ReflectionCheckRequest() {
    }

    static {
        field_z = "Open in popup window";
        field_v = "FULL ACCESS";
        field_y = "Seal";
        field_r = "You have <%0> unread messages!";
        field_n = new int[]{300, 300, 300, 425, 300};
        field_x = false;
        field_i = "Help posts: ON";
        field_k = new int[][][]{new int[][]{new int[]{0, 0}}, new int[][]{new int[]{0, 0}}, new int[][]{new int[]{0, 0}}, new int[][]{new int[]{0, 0}, new int[]{229, 82}}, new int[][]{new int[]{0, 0}}};
        field_m = false;
    }
}
