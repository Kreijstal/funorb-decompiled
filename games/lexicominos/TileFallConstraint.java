/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TileFallConstraint extends IntrusiveNode {
    int field_i;
    static String field_l;
    static volatile long field_j;
    static int field_m;
    TileDropComponent field_k;
    static BinaryBitmapFont field_h;

    final static void finishOfflineStartup(int param0) {
        if (!MeshDepthBuckets.field_d) {
          throw new IllegalStateException();
        }
        if (param0 == 14891) {
          AccountCreationResultPanel.field_tb = true;
          IndexedSpriteState.openLoginPanelWithMode((byte) -69, true);
          IntrusiveDequeCursor.field_g = 0;
          return;
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 110 % ((40 - param0) / 55);
        field_l = null;
        field_h = null;
    }

    TileFallConstraint(int param0, TileDropComponent param1) {
        try {
          this.field_i = param0;
          this.field_k = param1;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "mk.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_l = "Type your email address again to make sure it's correct";
        field_j = 0L;
    }
}
