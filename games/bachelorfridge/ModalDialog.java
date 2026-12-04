/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends WidgetContainer {
    private int field_E;
    boolean field_C;
    private ModalDialogHost field_G;
    static String field_D;
    static UiComponent field_F;

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(-param1 + InvincibleAnimation.field_v >> 1, SequentialTileHighlight.field_k - param2 >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_G = param0;
          this.field_E = 0;
          this.field_C = false;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void setCenteredSize(int param0, int param1, int param2) {
        if (param0 < -9) {
          this.setBounds(-param2 + InvincibleAnimation.field_v >> 1, param1, (byte) 59, param2, SequentialTileHighlight.field_k - param1 >> 1);
          return;
        }
        this.field_C = true;
        this.setBounds(-param2 + InvincibleAnimation.field_v >> 1, param1, (byte) 59, param2, SequentialTileHighlight.field_k - param1 >> 1);
    }

    boolean snapDialogAnimation(int param0) {
        this.field_E = this.getTargetAlpha(79);
        if (param0 >= -59) {
          return true;
        }
        if (this.field_E != 0) {
          return false;
        }
        if (!this.field_C) {
          return true;
        }
        return false;
    }

    private final int getTargetAlpha(int param0) {
        int var2 = -53 / ((param0 + 8) / 44);
        return this.field_C ? this != this.field_G.getTopOpenDialog(0) ? 0 : 256 : 0;
    }

    boolean advanceDialogAnimation(int param0) {
        if (param0 > -32) {
          return true;
        }
        int var2 = this.getTargetAlpha(80);
        int var3 = -this.field_E + var2;
        if (var3 > 0) {
          this.field_E = this.field_E + (-1 + (8 + var3)) / 8;
        }
        if (var3 < 0) {
          this.field_E = this.field_E + (-15 + var3) / 16;
          if (this.field_E != 0) {
            return false;
          }
          if (var2 == 0) {
            return !this.field_C ? true : false;
          }
          return false;
        }
        if (this.field_E != 0) {
          return false;
        }
        if (var2 == 0) {
          return !this.field_C ? true : false;
        }
        return false;
    }

    final void draw(byte param0, int param1, int param2, int param3) {
        int var5 = 0;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        if (this.field_E == 0) {
          return;
        }
        if (this.field_E >= 256) {
          if (param2 == 0) {
            this.drawDialogBackground(this.y + param1, (byte) 89, param3 + this.x);
            super.draw((byte) -85, param1, param2, param3);
            return;
          }
          return;
        }
        if (null == CrossedSineBandsOperator.field_u) {
          CrossedSineBandsOperator.field_u = new Sprite(this.width, this.height);
          ScoringTileFlash.pushSpriteRasterTarget(0, CrossedSineBandsOperator.field_u);
          SoftwareRasterizer.clear();
          var5 = 42 % ((-20 - param0) / 54);
          this.drawDialogBackground(0, (byte) -109, 0);
          super.draw((byte) 43, -this.y - param1, param2, -param3 - this.x);
          StartupArchiveState.restoreRasterState(110);
          CrossedSineBandsOperator.field_u.drawWithOpacity(param3 + this.x, param1 + this.y, this.field_E);
          return;
        }
        if (this.width > CrossedSineBandsOperator.field_u.field_q) {
          CrossedSineBandsOperator.field_u = new Sprite(this.width, this.height);
          ScoringTileFlash.pushSpriteRasterTarget(0, CrossedSineBandsOperator.field_u);
          SoftwareRasterizer.clear();
          var5Lifetime1 = 42 % ((-20 - param0) / 54);
          this.drawDialogBackground(0, (byte) -109, 0);
          super.draw((byte) 43, -this.y - param1, param2, -param3 - this.x);
          StartupArchiveState.restoreRasterState(110);
          CrossedSineBandsOperator.field_u.drawWithOpacity(param3 + this.x, param1 + this.y, this.field_E);
          return;
        }
        if (this.height > CrossedSineBandsOperator.field_u.field_p) {
          CrossedSineBandsOperator.field_u = new Sprite(this.width, this.height);
          ScoringTileFlash.pushSpriteRasterTarget(0, CrossedSineBandsOperator.field_u);
          SoftwareRasterizer.clear();
          var5Lifetime2 = 42 % ((-20 - param0) / 54);
          this.drawDialogBackground(0, (byte) -109, 0);
          super.draw((byte) 43, -this.y - param1, param2, -param3 - this.x);
          StartupArchiveState.restoreRasterState(110);
          CrossedSineBandsOperator.field_u.drawWithOpacity(param3 + this.x, param1 + this.y, this.field_E);
          return;
        }
        ScoringTileFlash.pushSpriteRasterTarget(0, CrossedSineBandsOperator.field_u);
        SoftwareRasterizer.clear();
        var5Lifetime3 = 42 % ((-20 - param0) / 54);
        this.drawDialogBackground(0, (byte) -109, 0);
        super.draw((byte) 43, -this.y - param1, param2, -param3 - this.x);
        StartupArchiveState.restoreRasterState(110);
        CrossedSineBandsOperator.field_u.drawWithOpacity(param3 + this.x, param1 + this.y, this.field_E);
    }

    final static void appendLobbyChatEntry(String param0, int param1, int param2, String param3, String param4, int param5) {
        LobbyChatEntry var6 = null;
        try {
          var6 = new LobbyChatEntry(param5, param0, param1, param3, param4);
          CranberrySpecial.appendChatHistory((byte) 105, var6);
          int var7 = -6 / ((70 - param2) / 45);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vf.EA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_D = null;
        int var1 = -123 / ((-26 - param0) / 40);
        field_F = null;
    }

    final UiWidget getFocusedChild(int param0) {
        UiWidget var2 = null;
        UiWidget var2Lifetime1;
        if (param0 > -26) {
          this.draw((byte) 36, -117, 49, -84);
          var2 = super.getFocusedChild(-116);
          if (var2 == null) {
            return (UiWidget) (this);
          }
          return var2;
        }
        var2Lifetime1 = super.getFocusedChild(-116);
        if (var2Lifetime1 == null) {
          return (UiWidget) (this);
        }
        return var2Lifetime1;
    }

    abstract void drawDialogBackground(int param0, byte param1, int param2);

    static {
        field_D = "Status effect <%0>";
    }
}
