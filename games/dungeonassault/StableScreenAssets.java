/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StableScreenAssets {
    static RgbSprite[] field_d;
    static String field_c;
    static int field_b;
    static int field_f;
    static String[] field_i;
    static RememberedLoginMethod field_j;
    static String field_a;
    static String field_k;
    static IntrusiveDeque field_h;
    static String[] field_g;
    static String[] field_e;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_k = null;
        field_j = null;
        field_c = null;
        field_d = null;
        field_a = null;
        field_i = null;
        field_h = null;
        field_g = null;
        if (param0 <= 41) {
          field_h = (IntrusiveDeque) null;
        }
    }

    static {
        field_z = "rl.A(";
        field_f = 0;
        field_b = field_f;
        field_i = new String[]{"Monster", "<%highlight>You have encountered a Monster in this room!</col> <%monsters>, such as <%lastroom>, will usually have high <%attack> and <%defence>."};
        field_a = "My Stable";
        field_c = "Select an adjacent room to scout";
        field_k = "Loading sound effects";
        field_j = new RememberedLoginMethod("");
        field_g = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
        field_h = new IntrusiveDeque();
        field_e = new String[]{null, "Your goal when attacking a dungeon is to reach the hoard room, and steal as much gold as you can without waking the rival dragon."};
    }
}
