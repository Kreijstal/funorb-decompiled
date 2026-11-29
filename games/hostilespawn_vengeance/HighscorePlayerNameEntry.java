/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscorePlayerNameEntry {
    static RgbSprite field_e;
    boolean field_b;
    static String field_a;
    String field_d;
    String field_f;
    static String field_c;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != 24074) {
          HighscorePlayerNameEntry.clearStaticReferences(-33);
          field_e = null;
          field_a = null;
          return;
        }
        field_e = null;
        field_a = null;
    }

    final static void drawEffectSprite(WorldObject param0, int param1, byte param2, int param3) {
        try {
          int var4_int = -72 % ((param2 + 34) / 41);
          AccountNameNormalizationSupport.field_d.drawRotatedAroundCenter(true, 128, (int)param0.field_c + 128, param1, param3);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "wi.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_a = "Destroy the reactor and escape on your shuttle.";
    }
}
