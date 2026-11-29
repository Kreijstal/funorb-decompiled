/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScrollableMenuPane extends MenuWidget {
    MenuWidget field_Ib;
    static int[] field_Fb;
    static int[] field_Jb;
    static int field_Lb;
    static RgbSprite[] field_Hb;
    MenuWidget field_Kb;
    private AxisScrollbar field_Gb;
    private AxisScrollbar field_Mb;

    final static int handleAccountConnectionFailure(byte param0, int param1) {
        int var2;
        int var3;
        var3 = HostileSpawn.field_I ? 1 : 0;
        MenuSelectionInput.field_g = null;
        TextLayout.field_e = 0;
        PasswordValidator.field_o = null;
        var2 = RichTextLayout.field_p;
        if (param0 <= 120) {
          return -96;
        }
        RichTextLayout.field_p = CorrectedClientClock.field_a;
        if (param1 == 51) {
          EditableTextField.field_N.field_e = 2;
        } else {
          if (param1 != 50) {
            EditableTextField.field_N.field_e = 1;
          } else {
            EditableTextField.field_N.field_e = 5;
          }
        }
        CorrectedClientClock.field_a = var2;
        EditableTextField.field_N.field_k = EditableTextField.field_N.field_k + 1;
        if (2 <= EditableTextField.field_N.field_k &&
          param1 == 51) {
          return 2;
        }
        if (2 <= EditableTextField.field_N.field_k &&
          param1 == 50) {
          return 5;
        }
        if (4 <= EditableTextField.field_N.field_k) {
          return 1;
        }
        return -1;
    }

    final void updateScrollPosition(byte param0, int param1, int param2, boolean param3) {
        if (param0 >= -110) {
          return;
        }
        this.applyScrollbarInput(this.field_Kb.field_sb, this.field_Kb.field_qb, param1, (byte) 58, param2, param3);
    }

    final static BinaryBitmapFont buildBitmapFontFromDecodedSprites(int param0, byte[] param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        String var3 = null;
        Object stackIn_2_0 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            stackIn_2_0 = null;
            return (BinaryBitmapFont) (stackIn_2_0);
          }
          var2 = new BinaryBitmapFont(param1, field_Jb, LabeledWidgetContainer.field_O, TextInputField.field_X, ConfirmedEmailAvailabilityValidator.field_r, StartupResourceLoadTracker.field_e);
          PendingByteArrayRead.clearSpriteDecodeStaging(-63);
          if (param0 != -5427) {
            var3 = (String) null;
            ScrollableMenuPane.loadNamedColorBitmapFont((ResourceArchive) null, 13, (String) null, (ResourceArchive) null, (String) null);
          }
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("th.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void releaseDeclaredStaticReferences(byte param0) {
        field_Jb = null;
        field_Fb = null;
        field_Hb = null;
        if (param0 != 16) {
          ScrollableMenuPane.releaseDeclaredStaticReferences((byte) -46);
        }
    }

    final void layoutViewportAndScrollbars(int param0, int param1, byte param2) {
        int var4;
        int var5;
        int var6;
        int var7;
        int stackIn_3_0 = 0;
        int stackIn_6_0 = 0;
        var7 = HostileSpawn.field_I ? 1 : 0;
        this.field_Kb.field_qb = this.field_qb;
        this.field_Ib.field_tb = 0;
        this.field_Kb.field_sb = this.field_sb;
        this.field_Ib.field_zb = 0;
        this.field_Gb.unlink(110);
        this.field_Mb.unlink(115);
        var5 = 30 / ((param2 + 45) / 56);
        stackIn_3_0 = (this.field_Kb.field_qb >= this.field_Ib.field_qb) ? 0 : 1;
        var4 = stackIn_3_0;
        stackIn_6_0 = (this.field_Kb.field_sb >= this.field_Ib.field_sb) ? 0 : 1;
        var6 = stackIn_6_0;
        if (var4 != 0 &&
          var6 != 0) {
          this.addChild(false, this.field_Mb);
          this.addChild(false, this.field_Gb);
          this.field_Kb.field_qb = this.field_Kb.field_qb - (param1 + param0);
          this.field_Kb.field_sb = this.field_Kb.field_sb - (param1 + param0);
          this.field_Mb.setBoundsImmediately(this.field_sb - param0, this.field_qb - param0, param0, 99, 0);
          this.field_Mb.layoutScrollbar(this.field_Kb.field_qb, this.field_Ib.field_qb, -this.field_Ib.field_tb, false);
          this.field_Gb.setBoundsImmediately(0, param0, -param0 + this.field_sb, -13, this.field_qb - param0);
          this.field_Gb.layoutScrollbar(this.field_Kb.field_sb, this.field_Ib.field_sb, -this.field_Ib.field_zb, false);
        } else {
          if (var4 != 0) {
            this.addChild(false, this.field_Mb);
            this.field_Kb.field_sb = this.field_Kb.field_sb - (param0 + param1);
            this.field_Mb.setBoundsImmediately(-param0 + this.field_sb, this.field_qb, param0, 104, 0);
            this.field_Mb.layoutScrollbar(this.field_Kb.field_qb, this.field_Ib.field_qb, -this.field_Ib.field_tb, false);
          } else {
            if (var6 != 0) {
              this.addChild(false, this.field_Gb);
              this.field_Kb.field_qb = this.field_Kb.field_qb - (param0 + param1);
              this.field_Gb.setBoundsImmediately(0, param0, this.field_sb, 127, -param0 + this.field_qb);
              this.field_Gb.layoutScrollbar(this.field_Kb.field_sb, this.field_Ib.field_sb, -this.field_Ib.field_zb, false);
            }
          }
        }
    }

    ScrollableMenuPane(long param0, MenuWidget param1, MenuWidget param2, AxisScrollbar param3) {
        super(param0, (MenuWidget) null);
        try {
          this.field_Kb = new MenuWidget(0L, param2);
          this.field_Gb = new AxisScrollbar(0L, param3, true);
          this.field_Mb = new AxisScrollbar(0L, param3, false);
          this.addChild(false, this.field_Kb);
          this.addChild(false, this.field_Gb);
          this.addChild(false, this.field_Mb);
          this.field_Ib = param1;
          this.field_Kb.addChild(false, param1);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "th.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static CoverageBitmapFont loadNamedColorBitmapFont(ResourceArchive param0, int param1, String param2, ResourceArchive param3, String param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        CoverageBitmapFont stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = param0.getGroupIdByName((byte) -2, param4);
          var6 = -53 / ((param1 + 52) / 49);
          var7 = param0.getFileIdByName(var5_int, param2, -1);
          stackIn_1_0 = RichTextWidget.loadColorBitmapFontById(param3, 7844, var7, param0, var5_int);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("th.D(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final void applyScrollbarInput(int param0, int param1, int param2, byte param3, int param4, boolean param5) {
        int var8;
        var8 = HostileSpawn.field_I ? 1 : 0;
        if (this.field_Gb.pollLineTowardStart(4308)) {
          this.field_Ib.field_z = this.field_Ib.field_z + param4;
        }
        if (param3 <= 10) {
          field_Lb = 108;
        }
        if (this.field_Gb.pollLineTowardEnd(122)) {
          this.field_Ib.field_z = this.field_Ib.field_z - param4;
        }
        if (this.field_Gb.pollPageTowardStart(-1)) {
          this.field_Ib.field_z = this.field_Ib.field_z + param1;
        }
        if (this.field_Gb.pollPageTowardEnd((byte) 112)) {
          this.field_Ib.field_z = this.field_Ib.field_z - param1;
        }
        if (this.field_Mb.pollLineTowardStart(4308)) {
          this.field_Ib.field_ib = this.field_Ib.field_ib + param4;
        }
        if (this.field_Mb.pollLineTowardEnd(126)) {
          this.field_Ib.field_ib = this.field_Ib.field_ib - param4;
        }
        if (this.field_Mb.pollPageTowardStart(-1)) {
          this.field_Ib.field_ib = this.field_Ib.field_ib + param0;
        }
        if (this.field_Mb.pollPageTowardEnd((byte) 63)) {
          this.field_Ib.field_ib = this.field_Ib.field_ib - param0;
        }
        if (this.field_S) {
          if (this.field_Kb.field_sb <= this.field_Ib.field_sb) {
            this.field_Ib.field_z = this.field_Ib.field_z - param2;
          } else {
            this.field_Ib.field_ib = this.field_Ib.field_ib - param2;
          }
        }
        if (param5) {
          if (-(this.field_Ib.field_z + this.field_Ib.field_zb) < 0) {
            this.field_Ib.field_z = -this.field_Ib.field_zb;
          }
          if (-(this.field_Ib.field_ib + this.field_Ib.field_tb) < 0) {
            this.field_Ib.field_ib = -this.field_Ib.field_tb;
          }
          if (this.field_Ib.field_sb + (this.field_Ib.field_N - this.field_Kb.field_sb) < -(this.field_Ib.field_zb + this.field_Ib.field_z)) {
            this.field_Ib.field_z = -this.field_Ib.field_zb - (-this.field_Kb.field_sb + (this.field_Ib.field_N + this.field_Ib.field_sb));
          }
          if (this.field_Ib.field_X + this.field_Ib.field_qb - this.field_Kb.field_qb < -(this.field_Ib.field_ib + this.field_Ib.field_tb)) {
            this.field_Ib.field_ib = -(this.field_Ib.field_qb + this.field_Ib.field_X - this.field_Kb.field_qb) - this.field_Ib.field_tb;
          }
        } else {
          if (-this.field_Kb.field_sb + this.field_Ib.field_sb + this.field_Ib.field_N < -(this.field_Ib.field_z + this.field_Ib.field_zb)) {
            this.field_Ib.field_z = -this.field_Ib.field_zb - (this.field_Ib.field_sb - (-this.field_Ib.field_N + this.field_Kb.field_sb));
          }
          if (-(this.field_Ib.field_zb + this.field_Ib.field_z) < 0) {
            this.field_Ib.field_z = -this.field_Ib.field_zb;
          }
          if (this.field_Ib.field_X + this.field_Ib.field_qb - this.field_Kb.field_qb < -(this.field_Ib.field_ib + this.field_Ib.field_tb)) {
            this.field_Ib.field_ib = -(-this.field_Kb.field_qb + this.field_Ib.field_qb + this.field_Ib.field_X) - this.field_Ib.field_tb;
          }
          if (-(this.field_Ib.field_ib + this.field_Ib.field_tb) < 0) {
            this.field_Ib.field_ib = -this.field_Ib.field_tb;
          }
        }
        if (this.field_Gb.isThumbHeld((byte) -124)) {
          this.field_Ib.field_zb = -this.field_Gb.getVerticalScrollOffset(this.field_Ib.field_sb, param5, this.field_Kb.field_sb, 101);
          this.field_Ib.field_z = 0;
        }
        if (this.field_Mb.isThumbHeld((byte) -128)) {
          this.field_Ib.field_tb = -this.field_Mb.getHorizontalScrollOffset(this.field_Ib.field_qb, param5, 121, this.field_Kb.field_qb);
          this.field_Ib.field_ib = 0;
        }
        this.field_Gb.layoutScrollbar(this.field_Kb.field_sb, this.field_Ib.field_sb, -this.field_Ib.field_zb, false);
        this.field_Mb.layoutScrollbar(this.field_Kb.field_qb, this.field_Ib.field_qb, -this.field_Ib.field_tb, false);
    }

    static {
        field_Fb = new int[]{40, 3, 30, 0, 30, 50, 6, 50};
        field_Lb = 0;
    }
}
