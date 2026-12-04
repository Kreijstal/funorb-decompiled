/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighScoreAndQuickChatSupport {
    static IntrusiveDeque field_c;
    static int[] field_b;
    static GameConnectionStage field_a;
    static int[] field_g;
    static PcmSample field_f;
    static String field_h;
    static java.awt.Color field_e;
    static PcmSample field_d;

    final static QuickChatParameterType findQuickChatParameterType(int param0, int param1) {
        int var3 = 0;
        QuickChatParameterType[] var2;
        int var4;
        QuickChatParameterType[] var5;
        var4 = CrazyCrystals.field_B;
        var5 = PcmOutputWorker.getQuickChatParameterTypes(58);
        var2 = var5;
        if (param1 <= 117) {
          return (QuickChatParameterType) null;
        }
        for (var3 = 0; var5.length > var3; var3++) {
          if (param0 == var5[var3].field_e) {
            return var5[var3];
          }
        }
        return null;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_g = null;
        field_e = null;
        field_f = null;
        field_h = null;
        field_b = null;
        field_a = null;
        field_c = null;
        if (param0 != 0) {
          HighScoreAndQuickChatSupport.findQuickChatParameterType(-12, -56);
        }
    }

    static {
        field_c = new IntrusiveDeque();
        field_b = new int[8192];
        field_g = new int[8192];
        field_a = new GameConnectionStage();
        field_h = "Back";
        field_e = new java.awt.Color(10040319);
    }
}
