/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    static int field_c;
    static String field_b;
    static String field_d;
    static int field_a;

    public static void clearStaticReferences(int param0) {
        int var1 = 85 % ((9 - param0) / 37);
        field_b = null;
        field_d = null;
    }

    final static QuickChatParameterType[] getQuickChatParameterTypes(int param0) {
        if (param0 == -5596) {
          return new QuickChatParameterType[]{GradientBorderTextRenderer.field_s, AccountFormState.field_e, MineMenuRenderSupport.field_a, CanvasSupport.field_b, AlternateEncodedNameLoginCredentials.field_l, ContentTransitionDialog.field_jb, SecondaryNodeDeque.field_a, EmailLoginCredentials.field_i, LoginMethodPreference.field_a, WhirlpoolHasher.field_h, ClientNoticeAndMouseSupport.field_e, IndexedSpriteState.field_i, InteractiveLoginLauncher.field_a, MatchingFieldValidator.field_l};
        }
        field_c = -6;
        return new QuickChatParameterType[]{GradientBorderTextRenderer.field_s, AccountFormState.field_e, MineMenuRenderSupport.field_a, CanvasSupport.field_b, AlternateEncodedNameLoginCredentials.field_l, ContentTransitionDialog.field_jb, SecondaryNodeDeque.field_a, EmailLoginCredentials.field_i, LoginMethodPreference.field_a, WhirlpoolHasher.field_h, ClientNoticeAndMouseSupport.field_e, IndexedSpriteState.field_i, InteractiveLoginLauncher.field_a, MatchingFieldValidator.field_l};
    }

    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    final static void drawHorizontalThreeSlice(int param0, int param1, int param2, int param3, Sprite[] param4) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = MinerDisturbance.field_ab;
        if (param4 == null ||
          param3 <= 0) {
          return;
        }
        try {
          var5_int = param4[0].field_x;
          var6 = param4[2].field_x;
          var7 = param4[param1].field_x;
          param4[0].draw(param2, param0);
          param4[2].draw(param3 + param2 - var6, param0);
          SoftwareRasterizer.saveClip(AccountNameSuggestionSupport.field_b);
          SoftwareRasterizer.intersectClip(param2 + var5_int, param0, param2 - (-param3 + var6), param0 + param4[1].field_A);
          var8 = param2 + var5_int;
          var9 = param3 + param2 - var6;
          for (param2 = var8; var9 > param2; param2 = param2 + var7) {
            param4[1].draw(param2, param0);
          }
          SoftwareRasterizer.restoreClip(AccountNameSuggestionSupport.field_b);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "pm.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = 37;
        field_d = "Members' Expansion";
        field_b = null;
    }
}
