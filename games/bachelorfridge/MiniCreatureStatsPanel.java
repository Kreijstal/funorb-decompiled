/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MiniCreatureStatsPanel {
    private int field_e;
    float field_i;
    float field_a;
    static String field_j;
    boolean field_d;
    static int field_f;
    int field_g;
    static Sprite field_h;
    FridgeCreature field_c;
    private int field_b;

    public static void releaseStatics(int param0) {
        field_h = null;
        if (param0 != 0) {
          return;
        }
        field_j = null;
    }

    final void advanceCreaturePreviewSlide(byte param0) {
        if (this.field_d) {
          this.field_a = this.field_a + ((float)this.field_e - this.field_a) * 0.1599999964237213f;
          this.field_i = this.field_i + 0.1599999964237213f * ((float)this.field_b - this.field_i);
        }
        if (!this.isWithinTwoPixels(this.field_i, (float)this.field_b, (byte) 110)) {
          this.field_c.field_v.advanceAnimation(param0 ^ 118);
          if (param0 == 125) {
            return;
          }
          this.field_b = -90;
          return;
        }
        if (!this.isWithinTwoPixels(this.field_a, (float)this.field_e, (byte) 113)) {
          this.field_c.field_v.advanceAnimation(param0 ^ 118);
          if (param0 == 125) {
            return;
          }
          this.field_b = -90;
          return;
        }
        this.field_d = false;
        this.field_c.field_v.advanceAnimation(param0 ^ 118);
        if (param0 == 125) {
          return;
        }
        this.field_b = -90;
    }

    private final boolean isWithinTwoPixels(float param0, float param1, byte param2) {
        if (param2 >= 88) {
          return 2.0f > Math.abs(-param1 + param0) ? true : false;
        }
        this.drawSlidingCreaturePreview(101);
        return 2.0f > Math.abs(-param1 + param0) ? true : false;
    }

    final void drawSlidingCreaturePreview(int param0) {
        boolean discarded$0 = false;
        this.field_c.field_v.drawCreature(false, false, 1600, 1600, 0, param0 ^ 17574, 256, -50 + (int)this.field_i, (int)this.field_a - 50);
        if (param0 != -17613) {
          discarded$0 = this.isWithinTwoPixels(0.9681364297866821f, -0.7274816632270813f, (byte) -55);
        }
    }

    final static void sendPlayerReport(int param0, byte param1, String param2, int param3, boolean param4, long param5) {
        int var7_int = 0;
        try {
          StandardContentDialog.field_fb.writeCipheredByte(param0, (byte) 110);
          StandardContentDialog.field_fb.position = StandardContentDialog.field_fb.position + 1;
          if (param1 != 75) {
            field_j = (String) null;
          }
          var7_int = StandardContentDialog.field_fb.position;
          StandardContentDialog.field_fb.writeLong(1686281208, param5);
          StandardContentDialog.field_fb.writeString((byte) -50, param2);
          StandardContentDialog.field_fb.writeByte(param3, 0);
          StandardContentDialog.field_fb.writeByte(!param4 ? 0 : 1, param1 - 75);
          StandardContentDialog.field_fb.writeLengthByte((byte) -127, StandardContentDialog.field_fb.position - var7_int);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ula.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    MiniCreatureStatsPanel(int param0, int param1, FridgeCreature param2, int param3, int param4) {
        try {
          this.field_c = param2;
          this.field_b = param0;
          this.field_e = param1;
          this.field_a = (float)param1;
          this.field_g = param3;
          this.field_i = (float)param0;
          this.field_c.field_v.setCreatureAnimationState((byte) 46, this.field_c.field_g.field_o.field_b, 3);
          RasterBuffer.playBattleSound(5, 7758);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ula.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static boolean isAsciiDigit(char param0, int param1) {
        if (param1 != 48) {
          return true;
        }
        if (48 > param0) {
          return false;
        }
        if (57 < param0) {
          return false;
        }
        return true;
    }

    static {
        field_j = "Meat";
    }
}
