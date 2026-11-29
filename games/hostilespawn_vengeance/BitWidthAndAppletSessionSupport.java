/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BitWidthAndAppletSessionSupport {
    static int field_a;
    static int field_f;
    static java.lang.reflect.Method field_e;
    static String field_c;
    static RgbSprite[] field_d;
    static RgbSprite field_b;

    final static int getIntegerBitWidth(int param0, int param1) {
        int var2;
        int var2Lifetime1;
        if (0 == param1) {
          return 0;
        }
        if (0 < param1) {
          var2 = 1;
          if (65535 < param1) {
            param1 = param1 >> 16;
            var2 += 16;
          }
          if (param1 > 255) {
            param1 = param1 >> 8;
            var2 += 8;
          }
          if (param1 > 15) {
            var2 += 4;
            param1 = param1 >> 4;
          }
          if (param1 > 3) {
            param1 = param1 >> 2;
            var2 += 2;
          }
          if (param1 > 1) {
            param1 = param1 >> 1;
            var2++;
          }
          return var2;
        }
        if (param0 != 4) {
          return 63;
        }
        var2Lifetime1 = 2;
        if (param1 < -65536) {
          var2Lifetime1 += 16;
          param1 = param1 >> 16;
        }
        if (param1 < -256) {
          param1 = param1 >> 8;
          var2Lifetime1 += 8;
        }
        if (param1 < -16) {
          var2Lifetime1 += 4;
          param1 = param1 >> 4;
        }
        if (param1 < -4) {
          param1 = param1 >> 2;
          var2Lifetime1 += 2;
        }
        if (param1 < -2) {
          param1 = param1 >> 1;
          var2Lifetime1++;
        }
        return var2Lifetime1;
    }

    final static boolean isBasicAccountNameCharacter(char param0, byte param1) {
        if (Character.isISOControl(param0)) {
          return false;
        }
        if (LabeledCheckboxRenderer.isAsciiLetterOrDigit(true, param0)) {
          return true;
        }
        if (param1 != 108) {
          BitWidthAndAppletSessionSupport.getIntegerBitWidth(94, -75);
          if (45 == param0) {
            return true;
          }
          if (param0 == 160) {
            return true;
          }
          if (param0 == 32) {
            return true;
          }
          if (param0 != 95) {
            return false;
          }
          return true;
        }
        if (45 == param0) {
          return true;
        }
        if (param0 == 160) {
          return true;
        }
        if (param0 == 32) {
          return true;
        }
        if (param0 != 95) {
          return false;
        }
        return true;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -104) {
          return;
        }
        field_b = null;
        field_c = null;
        field_e = null;
        field_d = null;
    }

    final static void clearAppletSessionAndReload(java.applet.Applet param0, int param1) {
        try {
          EntityMovementAndScoreRequests.writeAppletSessionCookie("", param0, (byte) 51);
          if (param1 != 2429) {
            field_e = (java.lang.reflect.Method) null;
          }
          TormentMissionScript.reloadAppletPage((byte) -61, param0);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "aa.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_c = "Reach the lift and proceed to the next level.";
    }
}
