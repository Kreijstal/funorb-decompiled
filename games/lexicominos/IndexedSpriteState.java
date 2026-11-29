/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

abstract class IndexedSpriteState {
    int field_c;
    int field_f;
    int field_e;
    int field_b;
    int field_g;
    int field_h;
    static Random field_a;
    static QuickChatParameterType field_d;

    final static void openLoginPanelWithMode(byte param0, boolean param1) {
        AppletCanvasSupport.showLoginPanel(param1, false, 37);
        int var2 = -28 / ((-10 - param0) / 47);
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        if (param0 != 70) {
          field_d = (QuickChatParameterType) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static String formatCookieExpiryDate(long param0, byte param1) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        LogoRotationTransform.field_b.setTime(new Date(param0));
        int var3 = LogoRotationTransform.field_b.get(7);
        int var4 = LogoRotationTransform.field_b.get(5);
        if (param1 == 28) {
          var5 = LogoRotationTransform.field_b.get(2);
          var6 = LogoRotationTransform.field_b.get(1);
          var7 = LogoRotationTransform.field_b.get(11);
          var8 = LogoRotationTransform.field_b.get(12);
          var9 = LogoRotationTransform.field_b.get(13);
          return PendingControlRequest.field_i[var3 - 1] + ", " + var4 / 10 + var4 % 10 + "-" + IntroAnimationDecoder.field_c[var5] + "-" + var6 + " " + var7 / 10 + var7 % 10 + ":" + var8 / 10 + var8 % 10 + ":" + var9 / 10 + var9 % 10 + " GMT";
        }
        IndexedSpriteState.openLoginPanelWithMode((byte) 75, false);
        var5Lifetime1 = LogoRotationTransform.field_b.get(2);
        var6Lifetime1 = LogoRotationTransform.field_b.get(1);
        var7Lifetime1 = LogoRotationTransform.field_b.get(11);
        var8Lifetime1 = LogoRotationTransform.field_b.get(12);
        var9Lifetime1 = LogoRotationTransform.field_b.get(13);
        return PendingControlRequest.field_i[var3 - 1] + ", " + var4 / 10 + var4 % 10 + "-" + IntroAnimationDecoder.field_c[var5Lifetime1] + "-" + var6Lifetime1 + " " + var7Lifetime1 / 10 + var7Lifetime1 % 10 + ":" + var8Lifetime1 / 10 + var8Lifetime1 % 10 + ":" + var9Lifetime1 / 10 + var9Lifetime1 % 10 + " GMT";
    }

    abstract void drawWithOpacity(int param0, int param1, int param2);

    abstract void draw(int param0, int param1);

    static {
        field_a = new Random();
        field_d = new QuickChatParameterType(1, 2, 2, 0);
    }
}
