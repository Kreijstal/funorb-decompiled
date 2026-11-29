/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementNotification extends IntrusiveNode {
    int field_h;
    static volatile int field_j;
    static String[] field_i;

    public static void clearDeclaredStaticReferences(int param0) {
        field_i = null;
        if (param0 <= 33) {
          field_i = (String[]) null;
        }
    }

    final static void applyMouseYResetGuard(int param0) {
        if (param0 < 90) {
          field_j = -14;
        }
    }

    AchievementNotification(int param0) {
        this.field_h = param0;
    }

    final static void configureOverlayFontsAndLayout(int param0, BitmapFont param1, byte param2, BitmapFont param3) {
        try {
          WeightedReferenceCache.field_h = param0;
          PendingPayloadRequest.field_i = param3;
          GameplayPresentationSupport.field_a = param1;
          if (param2 <= 104) {
            field_i = (String[]) null;
          }
          AccountCredentialValue.setInterfaceCenter(SoftwareRasterizer.field_c / 2, SoftwareRasterizer.field_k / 2, (byte) 101);
          ImageProducerRasterBuffer.setOverlayFontMetrics(false, param3.field_L + param3.field_S, param1.field_L, param1.field_S + param1.field_L, param3.field_L);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "fj.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static int parseIntInRadix(int param0, CharSequence param1, int param2, boolean param3) {
        int var8 = 0;
        int stackIn_41_0 = 0;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param0 >= 2 &&
            36 >= param0) {
            var4_int = 0;
            if (param2 < 77) {
              field_j = 100;
            }
            var5 = 0;
            var6 = 0;
            var7 = param1.length();
            for (var8 = 0; var7 > var8; var8++) {
              boolean decompiledFrameRemainder0 = true;
              var9 = param1.charAt(var8);
              if ((var8 == 0) &&
                (45 == var9)) {
                var4_int = 1;
                decompiledFrameRemainder0 = false;
              }
              if ((decompiledFrameRemainder0) && (var8 != 0 || (var9 != 43 ||
                !param3))) {
                if (var9 >= 48 &&
                  var9 <= 57) {
                  var9 -= 48;
                } else if (var9 >= 65 &&
                  90 >= var9) {
                  var9 -= 55;
                } else if (97 <= var9 &&
                  var9 <= 122) {
                  var9 -= 87;
                } else {
                  throw new NumberFormatException();
                }
                if (var9 >= param0) {
                  throw new NumberFormatException();
                }
                if (var4_int != 0) {
                  var9 = -var9;
                }
                var10 = param0 * var6 + var9;
                if (var10 / param0 != var6) {
                  throw new NumberFormatException();
                }
                var5 = 1;
                var6 = var10;
              }
            }
            if (var5 == 0) {
              throw new NumberFormatException();
            }
            stackIn_41_0 = var6;
            return stackIn_41_0;
          }
          throw new IllegalArgumentException("" + param0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_44_0 = var4;
          stackIn_44_1 = new StringBuilder().append("fj.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static AccountCredentialValue getEmailCredential(int param0) {
        if (param0 == 36) {
          return new AccountCredentialValue(MatchingFieldValidator.getCurrentEmailIdentifier((byte) 127), BeveledTextFieldPainter.isEmailValidationPending((byte) 114));
        }
        field_i = (String[]) null;
        return new AccountCredentialValue(MatchingFieldValidator.getCurrentEmailIdentifier((byte) 127), BeveledTextFieldPainter.isEmailValidationPending((byte) 114));
    }

    static {
        field_i = new String[]{"Earth", "Earth", "Earth", "Space", "Space", "Space", "Arkab", "Arkab", "Arkab"};
        field_j = 0;
    }
}
