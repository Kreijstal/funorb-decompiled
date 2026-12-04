/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextLineMetrics {
    static String[] field_e;
    int field_f;
    int field_d;
    static BirthDateChatEnableForm field_a;
    int[] field_c;
    static LevelSimulation field_b;

    final int getRightX(int param0) {
        Sprite var3;
        int stackIn_7_0 = 0;
        if (param0 != 6586) {
          var3 = (Sprite) null;
          TextLineMetrics.bindSpriteAsRasterTarget((Sprite) null, (byte) 110);
        }
        if (this.field_c != null &&
          this.field_c.length != 0) {
          stackIn_7_0 = this.field_c[-1 + this.field_c.length];
        } else {
          stackIn_7_0 = 0;
        }
        return stackIn_7_0;
    }

    final int findNearestCharacterIndex(int param0, boolean param1) {
        int var3 = 0;
        int var4;
        var4 = Vertigo2.field_L ? 1 : 0;
        if (null == this.field_c) {
          return 0;
        }
        if (0 == this.field_c.length) {
          return 0;
        }
        if (param1) {
          this.field_f = 59;
        }
        for (var3 = 1; var3 < this.field_c.length; var3++) {
          if (this.field_c[var3] + this.field_c[var3 - 1] >> 1 > param0) {
            return -1 + var3;
          }
        }
        return this.field_c.length - 1;
    }

    public static void clearTextLayoutResources(boolean param0) {
        field_b = null;
        field_e = null;
        field_a = null;
        if (param0) {
          Sprite var2 = (Sprite) null;
          TextLineMetrics.bindSpriteAsRasterTarget((Sprite) null, (byte) -50);
        }
    }

    TextLineMetrics(int param0, int param1, int param2) {
        this.field_f = param0;
        this.field_d = param1;
        this.field_c = new int[param2 + 1];
    }

    final static void bindSpriteAsRasterTarget(Sprite param0, byte param1) {
        if (param1 != -94) {
          return;
        }
        try {
          DelegatingCanvas.pushRasterState((byte) -110);
          SoftwareRasterizer.setRasterBuffer(param0.field_F, param0.field_x, param0.field_B);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "lq.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_e = new String[]{"Showing by rating", "Showing by win percentage"};
        field_b = null;
    }
}
