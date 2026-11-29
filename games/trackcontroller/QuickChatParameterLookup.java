/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatParameterLookup {
    static int field_a;
    static String[] field_b;

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          return;
        }
        field_b = null;
    }

    final static void checkQuickChatInitializationGuard(int param0) {
        if (param0 == 9888) {
          return;
        }
        QuickChatParameterLookup.findQuickChatParameterType(99, (byte) 15);
    }

    final static QuickChatParameterType findQuickChatParameterType(int param0, byte param1) {
        QuickChatParameterType[] var2;
        int var3;
        int var4;
        QuickChatParameterType[] var5;
        var4 = TrackController.field_F ? 1 : 0;
        var5 = TextHotspotBounds.getQuickChatParameterTypes(0);
        var2 = var5;
        var3 = 0;
        if (param1 != 25) {
          return (QuickChatParameterType) null;
        }
        while (var5.length > var3) {
          if (param0 == var5[var3].field_c) {
            return var5[var3];
          }
          var3++;
        }
        return null;
    }

    static {
        field_b = new String[]{null, "To store your progress, you<nbsp>must", "To store your score, you<nbsp>must", "To store your score and progress, you<nbsp>must", "To store your achievements, you<nbsp>must", "To store your achievements and progress, you<nbsp>must", "To store your achievements and score, you<nbsp>must", "To store your achievements, score and progress, you<nbsp>must"};
    }
}
