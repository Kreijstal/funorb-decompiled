/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletCookieAndAchievementAssets {
    static PcmSample[] field_b;
    static int[] field_a;
    static RgbSprite[] field_c;

    final static void writeAppletSessionCookie(java.applet.Applet param0, byte param1, String param2) {
        try {
          String var3 = null;
          String var5 = null;
          String var4 = null;
          String var5Lifetime1;
          String var5Lifetime2;
          String var5Lifetime3;
          String var5Lifetime4;
          MeshMaterial.field_c = param2;
          try {
            var3 = param0.getParameter("cookieprefix");
            var5 = var3;
            var5Lifetime1 = var3;
            var4 = param0.getParameter("cookiehost");
            var5Lifetime2 = var4;
            var5Lifetime3 = var4;
            var5Lifetime4 = var3 + "session=" + param2 + "; version=1; path=/; domain=" + var4;
            if (0 == param2.length()) {
              var5Lifetime4 = var5Lifetime4 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
            }
            JavaScriptBridge.evaluate("document.cookie=\"" + var5Lifetime4 + "\"", param0, (byte) 77);
          } catch (Throwable throwable) {
          }
          if (param1 <= 110) {
            return;
          }
          try {
            ScoreModifierTallyStep.updateBrowserNavigationLinks(1, param0);
          } catch (RuntimeException runtimeException) {
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "d.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void drawAccountDialogStack(byte param0, boolean param1) {
        LastCrystalBonus.field_g.drawAllLayers((byte) -80, 0, 0);
        int var2 = 51 % ((param0 - 10) / 47);
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        field_a = null;
        if (param0 != -8130) {
          String var2 = (String) null;
          AppletCookieAndAchievementAssets.writeAppletSessionCookie((java.applet.Applet) null, (byte) -76, (String) null);
        }
    }

    static {
        field_b = new PcmSample[7];
        field_a = new int[8192];
    }
}
