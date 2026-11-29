/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpriteGeometry extends DualLinkNode {
    int field_z;
    static String field_C;
    static int field_s;
    static RgbSprite[] field_x;
    int field_w;
    int field_u;
    int field_A;
    static String field_t;
    int field_r;
    int field_y;
    static IndexedSprite field_v;
    static RgbSprite field_B;
    static RgbSprite field_q;

    final static String getAccountLoginIdentifier(int param0) {
        if (DropTargetWidgetContainer.field_I == LinkTextWidgetRenderer.field_b) {
          return GameMenuInputDispatcher.field_e;
        }
        if (LinkTextWidgetRenderer.field_b == StartupProgressAndStatusResources.field_f) {
          return EncodedNameCredentials.field_g;
        }
        if (param0 != 750938499) {
          field_x = (RgbSprite[]) null;
          if (KerrusDebriefAndSceneryResources.field_a.isComplete((byte) -70)) {
            return LabeledCheckboxRenderer.field_e;
          }
          return EncodedNameCredentials.field_g;
        }
        if (KerrusDebriefAndSceneryResources.field_a.isComplete((byte) -70)) {
          return LabeledCheckboxRenderer.field_e;
        }
        return EncodedNameCredentials.field_g;
    }

    final static void clearSharedKeyboardHandler(byte param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (param0 > -93) {
          return;
        }
        if (null == ByteStorage.field_c) {
          return;
        }
        var1 = ByteStorage.field_c;
        synchronized (var1) {
          ByteStorage.field_c = null;
        }
    }

    private final void drawRotatedAroundCenterFixedPoint(int param0, int param1, int param2, boolean param3, int param4) {
        int var7 = 0;
        int var6 = this.field_u << 3;
        param0 = (var6 & 15) + (param0 << 4);
        if (!param3) {
          var7 = this.field_r << 3;
          param2 = (param2 << 4) + (15 & var7);
          this.drawRotatedAboutNearest(var6, var7, param0, param2, param1, param4);
          return;
        }
    }

    public static void clearSpriteGeometryStatics(boolean param0) {
        field_t = null;
        if (param0) {
          field_x = null;
          field_q = null;
          field_B = null;
          field_v = null;
          field_C = null;
          return;
        }
        SpriteGeometry.clearSharedKeyboardHandler((byte) -25);
        field_x = null;
        field_q = null;
        field_B = null;
        field_v = null;
        field_C = null;
    }

    final void drawRotatedAroundCenterSubpixel(double param0, double param1, boolean param2, double param3, int param4) {
        this.drawRotatedAboutNearest(this.field_u << 3, this.field_r << 3, (int)Math.floor(0.5 + param1 * 16.0), (int)Math.floor(0.5 + param0 * 16.0), (int)Math.floor(0.5 + param3 * 256.0), param4 << 5);
        if (param2) {
          SpriteGeometry.clearSharedKeyboardHandler((byte) -94);
        }
    }

    final void drawRotatedAroundCenter(boolean param0, int param1, int param2, int param3, int param4) {
        this.drawRotatedAroundCenterFixedPoint(param3, param2 << 8, param4, false, param1 << 5);
        if (!param0) {
          field_v = (IndexedSprite) null;
        }
    }

    abstract void drawRotatedAboutNearest(int param0, int param1, int param2, int param3, int param4, int param5);

    SpriteGeometry() {
    }

    static {
        field_C = "Cancel";
        field_t = "???";
    }
}
