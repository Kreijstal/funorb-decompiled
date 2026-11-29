/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends DequeWidgetContainer {
    boolean field_Q;
    static int field_M;
    private int field_J;
    static int field_L;
    private ModalDialogHost field_R;
    static boolean field_N;
    static ClientConnectionPhase field_T;
    static java.awt.Font field_S;
    static char[] field_K;
    static RgbSprite field_P;
    static boolean[] field_O;

    private final int getTargetAlpha(int param0) {
        if (param0 == 0) {
          return this.field_Q ? this == this.field_R.getTopOpenDialog(127) ? 256 : 0 : 0;
        }
        this.advanceDialogAnimation(-92);
        return this.field_Q ? this == this.field_R.getTopOpenDialog(127) ? 256 : 0 : 0;
    }

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(-param1 + AchievementArtwork.field_a >> 1, BufferedSocket.field_l - param2 >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_Q = false;
          this.field_R = param0;
          this.field_J = 0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "bd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    boolean snapDialogAnimation(int param0) {
        this.field_J = this.getTargetAlpha(param0);
        if (this.field_J != 0) {
          return false;
        }
        if (!this.field_Q) {
          return true;
        }
        return false;
    }

    final UiWidget getFocusedChild(int param0) {
        UiWidget var2 = null;
        UiWidget var2Lifetime1;
        if (param0 != -22426) {
          this.field_J = 100;
          var2 = super.getFocusedChild(param0 ^ 0);
          if (var2 == null) {
            return (UiWidget) (this);
          }
          return var2;
        }
        var2Lifetime1 = super.getFocusedChild(param0 ^ 0);
        if (var2Lifetime1 == null) {
          return (UiWidget) (this);
        }
        return var2Lifetime1;
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        if (this.field_J == 0) {
          return;
        }
        if (this.field_J >= 256) {
          if (0 == param1) {
            this.drawDialogBackground(this.field_m + param3, 119, param0 + this.field_o);
            super.drawWidget(param0, param1, (byte) -21, param3);
            return;
          }
          return;
        }
        if (HyperlinkPainter.field_f == null) {
          HyperlinkPainter.field_f = new RgbSprite(this.field_w, this.field_k);
          MouseInput.pushSpriteRasterTarget(HyperlinkPainter.field_f, (byte) 79);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, param2 ^ -68, 0);
          super.drawWidget(-param0 - this.field_o, param1, param2, -this.field_m - param3);
          SocketArchiveNetworkClient.popRasterState((byte) -106);
          HyperlinkPainter.field_f.drawWithOpacity(param0 + this.field_o, param3 + this.field_m, this.field_J);
          return;
        }
        if (this.field_w > HyperlinkPainter.field_f.field_y) {
          HyperlinkPainter.field_f = new RgbSprite(this.field_w, this.field_k);
          MouseInput.pushSpriteRasterTarget(HyperlinkPainter.field_f, (byte) 79);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, param2 ^ -68, 0);
          super.drawWidget(-param0 - this.field_o, param1, param2, -this.field_m - param3);
          SocketArchiveNetworkClient.popRasterState((byte) -106);
          HyperlinkPainter.field_f.drawWithOpacity(param0 + this.field_o, param3 + this.field_m, this.field_J);
          return;
        }
        if (HyperlinkPainter.field_f.field_w < this.field_k) {
          HyperlinkPainter.field_f = new RgbSprite(this.field_w, this.field_k);
          MouseInput.pushSpriteRasterTarget(HyperlinkPainter.field_f, (byte) 79);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, param2 ^ -68, 0);
          super.drawWidget(-param0 - this.field_o, param1, param2, -this.field_m - param3);
          SocketArchiveNetworkClient.popRasterState((byte) -106);
          HyperlinkPainter.field_f.drawWithOpacity(param0 + this.field_o, param3 + this.field_m, this.field_J);
          return;
        }
        MouseInput.pushSpriteRasterTarget(HyperlinkPainter.field_f, (byte) 79);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(0, param2 ^ -68, 0);
        super.drawWidget(-param0 - this.field_o, param1, param2, -this.field_m - param3);
        SocketArchiveNetworkClient.popRasterState((byte) -106);
        HyperlinkPainter.field_f.drawWithOpacity(param0 + this.field_o, param3 + this.field_m, this.field_J);
    }

    public static void releaseDeclaredStaticReferences(byte param0) {
        field_T = null;
        field_S = null;
        field_P = null;
        field_K = null;
        field_O = null;
        int var1 = -114 / ((-67 - param0) / 45);
    }

    final void setCenteredSize(int param0, int param1, int param2) {
        if (param1 == 1688990433) {
          this.setBounds(BufferedSocket.field_l - param2 >> 1, param2, -param0 + AchievementArtwork.field_a >> 1, 16535, param0);
          return;
        }
        field_K = (char[]) null;
        this.setBounds(BufferedSocket.field_l - param2 >> 1, param2, -param0 + AchievementArtwork.field_a >> 1, 16535, param0);
    }

    boolean advanceDialogAnimation(int param0) {
        int var2 = this.getTargetAlpha(0);
        int var3 = -this.field_J + var2;
        if (0 < var3) {
          this.field_J = this.field_J + (-1 + (var3 + 8)) / 8;
        }
        if (param0 != 2968) {
          return true;
        }
        if (0 > var3) {
          this.field_J = this.field_J + (var3 - 15) / 16;
        }
        if (this.field_J != 0) {
          return false;
        }
        if (var2 == 0) {
          return !this.field_Q ? true : false;
        }
        return false;
    }

    abstract void drawDialogBackground(int param0, int param1, int param2);

    static {
        field_K = new char[]{(char)95, (char)97, (char)98, (char)99, (char)100, (char)101, (char)102, (char)103, (char)104, (char)105, (char)106, (char)107, (char)108, (char)109, (char)110, (char)111, (char)112, (char)113, (char)114, (char)115, (char)116, (char)117, (char)118, (char)119, (char)120, (char)121, (char)122, (char)48, (char)49, (char)50, (char)51, (char)52, (char)53, (char)54, (char)55, (char)56, (char)57};
        field_T = new ClientConnectionPhase();
    }
}
