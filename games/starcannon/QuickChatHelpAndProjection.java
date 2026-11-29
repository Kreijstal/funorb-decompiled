/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatHelpAndProjection {
    static int field_c;
    static PlatformTask field_e;
    int field_j;
    static BitmapFont field_d;
    String field_k;
    static String[] field_f;
    static boolean field_i;
    ResourceArchive field_b;
    String field_g;
    static PcmSampleStream field_a;
    String field_h;

    public static void clearStaticReferences(int param0) {
        if (param0 < -76) {
          field_d = null;
          field_e = null;
          field_a = null;
          field_f = null;
          return;
        }
        field_d = (BitmapFont) null;
        field_d = null;
        field_e = null;
        field_a = null;
        field_f = null;
    }

    final static int[] createPitchYawTransform(int param0, byte param1, int param2) {
        int var3 = TextFieldValidator.sampleFixedPointSine(param2, (byte) -57);
        int var4 = ResourceArchive.cosineFixed16(param2, 123);
        int var5 = TextFieldValidator.sampleFixedPointSine(param0, (byte) -78);
        int var6 = ResourceArchive.cosineFixed16(param0, 127);
        int var7 = (int)((long)var5 * (long)var3 >> 16);
        int var8 = (int)((long)var3 * (long)var6 >> 16);
        int var9 = (int)((long)var4 * (long)var5 >> 16);
        int var11 = 62 % ((-44 - param1) / 36);
        int var10 = (int)((long)var6 * (long)var4 >> 16);
        return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
    }

    private QuickChatHelpAndProjection() throws Throwable {
        throw new Error();
    }

    static {
        field_f = new String[]{"Move back to the previous menu level.", "Return to the top level of the menu.", "Auto-respond to the last thing in your chat window.", "Open the Quick Chat menu.", "Repeat the last thing you said.", "Close the Quick Chat menu."};
        field_c = 0;
    }
}
