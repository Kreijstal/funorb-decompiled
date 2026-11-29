/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class IndexedSpriteState {
    int field_k;
    static QuickChatParameterType field_i;
    int field_a;
    int field_f;
    int field_j;
    int field_b;
    static int field_l;
    static Sprite[] field_d;
    static String field_c;
    static java.awt.Frame field_h;
    static PlatformTaskDispatcher field_g;
    int field_e;

    abstract void draw(int param0, int param1);

    final static void initializeReflectionCheckQueue(int param0) {
        StatefulWidgetRenderer.field_t = new IntrusiveDeque();
        if (param0 >= -35) {
          field_l = -104;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_i = null;
        field_h = null;
        if (param0 > 7) {
          field_d = null;
          field_g = null;
          return;
        }
        field_h = (java.awt.Frame) null;
        field_d = null;
        field_g = null;
    }

    abstract void drawAlpha(int param0, int param1, int param2);

    static {
        field_l = 34;
        field_i = new QuickChatParameterType(13, 0, 1, 0);
        field_c = "New ore to mine";
    }
}
