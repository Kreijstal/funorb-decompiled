/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeaponAndMusicMenuLabels {
    static String field_b;
    static String field_a;

    final static void clearSessionCookieAndReload(int param0, java.applet.Applet param1) {
        try {
          MusicPatchEnvelope.writeAppletSessionCookie(param1, "", -3603);
          AccountResponseAndMenuMessages.reloadAppletPage(param1, 63);
          if (param0 != -1) {
            field_b = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "gd.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        int var1 = -25 / ((24 - param0) / 60);
        field_b = null;
    }

    final static void drawClippedSpriteGlow(int param0, Sprite param1, int param2, byte param3, int param4, int param5, int param6, int param7, int param8) {
        int var9_int = param0 + (param1.field_s + param6 - param4);
        int var10 = param1.field_s + param0 + param6 + param2;
        int var11 = param1.field_n + param5 + (param1.field_t >> 1);
        SoftwareRasterizer.intersectClip(var9_int, 0, var10, param7 + var11);
        param1.drawAdditive(param0 - 1, -1 + param5, param8);
        param1.drawAdditive(-1 + param0, 1 + param5, param8);
        SoftwareRasterizer.restoreClip(DialogMessagePane.field_D);
        SoftwareRasterizer.intersectClip(1 + var9_int, 0, 1 + var10, param7 + var11);
        param1.drawAdditive(param0 + 1, param5 - 1, param8);
        param1.drawAdditive(param0 + 1, param5 + 1, param8);
        if (param3 != 118) {
          return;
        }
        try {
          SoftwareRasterizer.restoreClip(DialogMessagePane.field_D);
          var10 = param0 + (param1.field_s + (param1.field_p - param6)) - param4;
          var9_int = -param2 + (-param6 + param0) + param1.field_s + param1.field_p;
          SoftwareRasterizer.intersectClip(var9_int, var11 - param7, var10, 480);
          param1.drawAdditive(param0 - 1, -1 + param5, param8);
          param1.drawAdditive(param0 - 1, param5 + 1, param8);
          SoftwareRasterizer.restoreClip(DialogMessagePane.field_D);
          SoftwareRasterizer.intersectClip(var9_int + 1, var11 - param7, var10 + 1, 480);
          param1.drawAdditive(param0 + 1, param5 - 1, param8);
          param1.drawAdditive(1 + param0, param5 + 1, param8);
          SoftwareRasterizer.restoreClip(DialogMessagePane.field_D);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "gd.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    static {
        field_b = "Weapon for next level:";
        field_a = "Music: ";
    }
}
