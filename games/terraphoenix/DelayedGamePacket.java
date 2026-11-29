/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedGamePacket extends IntrusiveNode {
    static BitmapFont field_l;
    int field_n;
    static String field_m;
    static String field_j;
    static String field_h;
    static ChatMessage[] field_i;
    long field_o;
    byte[] field_k;

    final static boolean isGameSessionConnected(byte param0) {
        if (param0 < 26) {
          field_j = (String) null;
          if (null == AccountConnectionState.field_e) {
            return false;
          }
          if (GameScoreAndAchievements.field_a == EquipmentCatalog.field_g) {
            return true;
          }
          return false;
        }
        if (null == AccountConnectionState.field_e) {
          return false;
        }
        if (GameScoreAndAchievements.field_a == EquipmentCatalog.field_g) {
          return true;
        }
        return false;
    }

    public static void clearStaticReferences(int param0) {
        field_j = null;
        field_i = null;
        field_h = null;
        if (param0 != 7876) {
          return;
        }
        field_m = null;
        field_l = null;
    }

    DelayedGamePacket(long param0, int param1, byte[] param2) {
        try {
          this.field_o = param0;
          this.field_k = param2;
          this.field_n = param1;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ra.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_h = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
        field_j = "Achievements";
    }
}
