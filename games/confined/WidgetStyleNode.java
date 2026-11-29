/*
 * Decompiled by CFR-JS 0.4.0.
 */
class WidgetStyleNode extends DualLinkNode {
    static String field_s;
    static RgbSprite[] field_u;
    static int field_t;

    public static void clearDeclaredStaticReferences(int param0) {
        int var1 = -3 / ((param0 + 31) / 56);
        field_s = null;
        field_u = null;
    }

    WidgetStyleNode() {
    }

    final static void configureOverlayFontMetrics(int param0, int param1, int param2, int param3, int param4) {
        BeamSoundSource.field_z = param2;
        BasicMine.field_Z = param1;
        if (param4 != 243) {
          return;
        }
        ProgressMessageDialog.field_Ab = param3;
        ChargeCannonProjectile.field_bb = param0;
    }

    static {
        field_s = "You can steer in all four directions using the <col=FFFFFF>arrow keys</col>.";
    }
}
