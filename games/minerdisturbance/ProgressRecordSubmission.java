/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressRecordSubmission extends IntrusiveNode {
    int field_w;
    int field_o;
    static String[][] field_t;
    static long field_v;
    int field_p;
    static Sprite field_s;
    static boolean field_n;
    int field_u;
    int field_q;
    int field_r;

    final static boolean isOutsideMineRun(int param0) {
        if (param0 == -31391) {
          return ViewportSizingController.field_h != 15 ? true : false;
        }
        field_t = (String[][]) null;
        return ViewportSizingController.field_h != 15 ? true : false;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_t = (String[][]) null;
        field_s = null;
        int var1 = 47 / ((63 - param0) / 55);
    }

    final static void processAccountDialogInput(int param0, byte param1) {
        RadialSelectorWidget.pollAccountDialogInputResult(-27911);
        if (param1 != -109) {
          field_t = (String[][]) null;
        }
    }

    private ProgressRecordSubmission() throws Throwable {
        throw new Error();
    }

    static {
        field_t = new String[][]{new String[]{"Use the <img=15> and <img=14> arrow keys to move around. Sometimes you may want to drop into a narrow shaft - press <img=16> to do so. To jump, press the <img=17> arrow. In deep water, you can use the same controls to swim about."}};
        field_n = false;
    }
}
