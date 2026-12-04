/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TwoAxisScrollPane extends UiComponent {
    AxisScrollbar field_vb;
    static Sprite[][] field_yb;
    static String field_wb;
    private UiComponent field_xb;
    private AxisScrollbar field_zb;
    private UiComponent field_Ab;

    private TwoAxisScrollPane(long param0, UiComponent param1, UiComponent param2, AxisScrollbar param3) {
        super(param0, (UiComponent) null);
        try {
          this.field_xb = new UiComponent(0L, param2);
          this.field_vb = new AxisScrollbar(0L, param3, true);
          this.field_zb = new AxisScrollbar(0L, param3, false);
          this.addChildComponent(-1, this.field_xb);
          this.addChildComponent(-1, this.field_vb);
          this.addChildComponent(-1, this.field_zb);
          this.field_Ab = param1;
          this.field_xb.addChildComponent(-1, param1);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "wl.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private final void layoutViewportAndScrollbars(int param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        int var7;
        int stackIn_3_0 = 0;
        int stackIn_6_0 = 0;
        var7 = BachelorFridge.field_y;
        this.field_Ab.field_rb = 0;
        this.field_Ab.field_kb = 0;
        this.field_xb.field_sb = this.field_sb;
        var4 = 18 % ((78 - param2) / 48);
        this.field_xb.field_p = this.field_p;
        this.field_vb.unlink(false);
        this.field_zb.unlink(false);
        stackIn_3_0 = (this.field_Ab.field_sb <= this.field_xb.field_sb) ? 0 : 1;
        var5 = stackIn_3_0;
        stackIn_6_0 = (this.field_Ab.field_p <= this.field_xb.field_p) ? 0 : 1;
        var6 = stackIn_6_0;
        if (var5 != 0 &&
          var6 != 0) {
          this.addChildComponent(-1, this.field_zb);
          this.addChildComponent(-1, this.field_vb);
          this.field_xb.field_sb = this.field_xb.field_sb - (param1 + param0);
          this.field_xb.field_p = this.field_xb.field_p - (param1 + param0);
          this.field_zb.setBounds(param1, 31407, -param1 + this.field_sb, 0, -param1 + this.field_p);
          this.field_zb.layoutTrackForOrientation(this.field_Ab.field_sb, -this.field_Ab.field_kb, this.field_xb.field_sb, (byte) -117);
          this.field_vb.setBounds(-param1 + this.field_p, 31407, param1, -param1 + this.field_sb, 0);
          this.field_vb.layoutTrackForOrientation(this.field_Ab.field_p, -this.field_Ab.field_rb, this.field_xb.field_p, (byte) -117);
        } else {
          if (var5 == 0) {
            if (var6 != 0) {
              this.addChildComponent(-1, this.field_vb);
              this.field_xb.field_sb = this.field_xb.field_sb - (param0 + param1);
              this.field_vb.setBounds(this.field_p, 31407, param1, this.field_sb - param1, 0);
              this.field_vb.layoutTrackForOrientation(this.field_Ab.field_p, -this.field_Ab.field_rb, this.field_xb.field_p, (byte) -117);
            }
          } else {
            this.addChildComponent(-1, this.field_zb);
            this.field_xb.field_p = this.field_xb.field_p - (param0 + param1);
            this.field_zb.setBounds(param1, 31407, this.field_sb, 0, this.field_p - param1);
            this.field_zb.layoutTrackForOrientation(this.field_Ab.field_sb, -this.field_Ab.field_kb, this.field_xb.field_sb, (byte) -117);
          }
        }
    }

    TwoAxisScrollPane(String param0, UiComponent param1, UiComponent param2, AxisScrollbar param3) {
        this(NoEffectSpecialEvent.hashText31((byte) 8, (CharSequence) ((Object) param0)), param1, param2, param3);
    }

    final void layoutTwoAxisScrollPane(int param0, int param1, boolean param2, int param3, int param4, int param5, int param6) {
        this.field_p = param4;
        if (param2) {
          this.field_vb = (AxisScrollbar) null;
        }
        this.field_rb = param1;
        this.field_kb = param5;
        this.field_sb = param6;
        this.layoutViewportAndScrollbars(param0, param3, -50);
    }

    final void updateTwoAxisScrollPosition(int param0, boolean param1, int param2, int param3) {
        if (param3 <= 104) {
          this.layoutViewportAndScrollbars(-126, -34, 21);
        }
        this.applyTwoAxisScrollInput(param1, param0, this.field_xb.field_sb, param2, this.field_xb.field_p, false);
    }

    private final void applyTwoAxisScrollInput(boolean param0, int param1, int param2, int param3, int param4, boolean param5) {
        int var8;
        var8 = BachelorFridge.field_y;
        if (this.field_vb.pollBackwardArrow(25910)) {
          this.field_Ab.field_I = this.field_Ab.field_I + param3;
        }
        if (this.field_vb.pollForwardArrow(param5)) {
          this.field_Ab.field_I = this.field_Ab.field_I - param3;
        }
        if (this.field_vb.pollPageBackwardTrack(0)) {
          this.field_Ab.field_I = this.field_Ab.field_I + param2;
        }
        if (this.field_vb.pollPageForwardTrack(0)) {
          this.field_Ab.field_I = this.field_Ab.field_I - param2;
        }
        if (this.field_zb.pollBackwardArrow(25910)) {
          this.field_Ab.field_mb = this.field_Ab.field_mb + param3;
        }
        if (this.field_zb.pollForwardArrow(false)) {
          this.field_Ab.field_mb = this.field_Ab.field_mb - param3;
        }
        if (this.field_zb.pollPageBackwardTrack(0)) {
          this.field_Ab.field_mb = this.field_Ab.field_mb + param4;
        }
        if (this.field_zb.pollPageForwardTrack(0)) {
          this.field_Ab.field_mb = this.field_Ab.field_mb - param4;
        }
        if (this.field_T) {
          if (this.field_xb.field_p > this.field_Ab.field_p) {
            this.field_Ab.field_mb = this.field_Ab.field_mb - param1;
          } else {
            this.field_Ab.field_I = this.field_Ab.field_I - param1;
          }
        }
        if (!param0) {
          if (-(this.field_Ab.field_I + this.field_Ab.field_rb) > this.field_Ab.field_p + this.field_Ab.field_hb - this.field_xb.field_p) {
            this.field_Ab.field_I = -(this.field_Ab.field_hb + this.field_Ab.field_p - this.field_xb.field_p) - this.field_Ab.field_rb;
          }
          if (this.field_Ab.field_sb + this.field_Ab.field_W - this.field_xb.field_sb < -(this.field_Ab.field_kb + this.field_Ab.field_mb)) {
            this.field_Ab.field_mb = -this.field_Ab.field_kb - (-this.field_xb.field_sb + this.field_Ab.field_W + this.field_Ab.field_sb);
          }
          if (-(this.field_Ab.field_I + this.field_Ab.field_rb) < 0) {
            this.field_Ab.field_I = -this.field_Ab.field_rb;
          }
          if (-(this.field_Ab.field_kb + this.field_Ab.field_mb) < 0) {
            this.field_Ab.field_mb = -this.field_Ab.field_kb;
          }
        } else {
          if (-(this.field_Ab.field_I + this.field_Ab.field_rb) < 0) {
            this.field_Ab.field_I = -this.field_Ab.field_rb;
          }
          if (this.field_Ab.field_p + this.field_Ab.field_hb - this.field_xb.field_p < -(this.field_Ab.field_I + this.field_Ab.field_rb)) {
            this.field_Ab.field_I = -this.field_Ab.field_rb - (this.field_Ab.field_hb + (this.field_Ab.field_p - this.field_xb.field_p));
          }
          if (-(this.field_Ab.field_mb + this.field_Ab.field_kb) < 0) {
            this.field_Ab.field_mb = -this.field_Ab.field_kb;
          }
          if (-(this.field_Ab.field_mb + this.field_Ab.field_kb) > this.field_Ab.field_W + this.field_Ab.field_sb - this.field_xb.field_sb) {
            this.field_Ab.field_mb = -this.field_Ab.field_kb - (-this.field_xb.field_sb + this.field_Ab.field_W + this.field_Ab.field_sb);
          }
        }
        if (this.field_vb.isThumbHeld((byte) -122)) {
          this.field_Ab.field_rb = -this.field_vb.getVerticalContentOffset(param0, (byte) 87, this.field_xb.field_p, this.field_Ab.field_p);
          this.field_Ab.field_I = 0;
        }
        if (this.field_zb.isThumbHeld((byte) -119)) {
          this.field_Ab.field_kb = -this.field_zb.getHorizontalContentOffset(-88, param0, this.field_xb.field_sb, this.field_Ab.field_sb);
          this.field_Ab.field_mb = 0;
        }
        this.field_vb.layoutTrackForOrientation(this.field_Ab.field_p, -this.field_Ab.field_rb, this.field_xb.field_p, (byte) -117);
        this.field_zb.layoutTrackForOrientation(this.field_Ab.field_sb, -this.field_Ab.field_kb, this.field_xb.field_sb, (byte) -117);
    }

    public static void releaseStatics(int param0) {
        field_yb = (Sprite[][]) null;
        field_wb = null;
        if (param0 != 0) {
          field_yb = (Sprite[][]) null;
        }
    }

    static {
        field_wb = "Hide players in <%0>'s game";
    }
}
