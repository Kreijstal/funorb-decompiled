/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextureDrawingPrimitive {
    static String field_d;
    int field_a;
    static int field_e;
    static Sprite[][] field_c;
    static int field_b;
    int field_g;
    int field_f;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 > -87) {
          return;
        }
        field_c = (Sprite[][]) null;
    }

    final static boolean isAccountNameSeparator(char param0, int param1) {
        if (param1 != -96) {
          field_e = -12;
          if (param0 == 160) {
            return true;
          }
          if (32 == param0) {
            return true;
          }
          if (param0 == 95) {
            return true;
          }
          if (param0 != 45) {
            return false;
          }
          return true;
        }
        if (param0 == 160) {
          return true;
        }
        if (32 == param0) {
          return true;
        }
        if (param0 == 95) {
          return true;
        }
        if (param0 != 45) {
          return false;
        }
        return true;
    }

    abstract void drawScaledOutline(int param0, int param1, int param2);

    final static int getKeyboardIdleTicks(byte param0) {
        if (param0 != 29) {
          return -36;
        }
        return HighscoreAndChatSupport.field_a;
    }

    abstract void drawScaledFillAndOutline(int param0, byte param1, int param2);

    final static void drawRoundedGameDialogFrame(int param0, int param1, int param2, int param3, int param4) {
        Sprite var6 = new Sprite(param3, param4);
        var6.bindAsRenderTarget();
        SoftwareRasterizer.fillRoundedRectangle(0, 0, param3, param4, 12, 5921370);
        if (param0 > 57) {
          SoftwareRasterizer.fillRoundedRectangle(4, 4, -8 + param3, param4 - 8, 8, 0);
          TextLayout.field_g.setAsRasterTarget(-127);
          SoftwareRasterizer.setClip(param1, param2, param1 + param3, param2 + 40);
          SoftwareRasterizer.fillRoundedRectangleAlpha(param1, param2, param3, param4, 12, 2048068, 150);
          SoftwareRasterizer.setClip(param1, 40 + param2, param3 + param1, param2 + param4);
          SoftwareRasterizer.fillRoundedRectangleAlpha(param1, param2, param3, param4, 12, 0, 150);
          SoftwareRasterizer.setClip(0, 0, 640, 480);
          var6.draw(param1, param2);
          return;
        }
        TextureDrawingPrimitive.drawRoundedGameDialogFrame(1, 91, 33, -110, -47);
        SoftwareRasterizer.fillRoundedRectangle(4, 4, -8 + param3, param4 - 8, 8, 0);
        TextLayout.field_g.setAsRasterTarget(-127);
        SoftwareRasterizer.setClip(param1, param2, param1 + param3, param2 + 40);
        SoftwareRasterizer.fillRoundedRectangleAlpha(param1, param2, param3, param4, 12, 2048068, 150);
        SoftwareRasterizer.setClip(param1, 40 + param2, param3 + param1, param2 + param4);
        SoftwareRasterizer.fillRoundedRectangleAlpha(param1, param2, param3, param4, 12, 0, 150);
        SoftwareRasterizer.setClip(0, 0, 640, 480);
        var6.draw(param1, param2);
    }

    TextureDrawingPrimitive(int param0, int param1, int param2) {
        this.field_g = param0;
        this.field_f = param2;
        this.field_a = param1;
    }

    abstract void drawScaledFill(int param0, byte param1, int param2);

    static {
        field_d = "Please enter your date of birth to enable chat:";
        field_b = 0;
    }
}
