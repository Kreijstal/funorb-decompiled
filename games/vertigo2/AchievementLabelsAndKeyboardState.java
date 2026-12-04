/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementLabelsAndKeyboardState {
    static String field_a;
    static String[] field_c;
    static int field_b;

    final static void clearKeyboardHandler(int param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (param0 <= 52) {
          AchievementLabelsAndKeyboardState.clearKeyboardHandler(94);
        }
        if (CheckboxSpriteStyle.field_a == null) {
          return;
        }
        var1 = CheckboxSpriteStyle.field_a;
        synchronized (var1) {
          CheckboxSpriteStyle.field_a = null;
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= -78) {
          return;
        }
        field_a = null;
        field_c = null;
    }

    static {
        field_a = "Achieved";
        field_b = 10;
    }
}
