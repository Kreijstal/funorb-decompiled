/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAndFrameSupport {
    static PcmSample field_b;
    static int[] field_c;
    static String field_d;
    static String field_a;

    final static void completeEmailAvailabilityQuery(int param0, boolean param1) {
        AccountFormAndClientSupport.field_a.completeAvailabilityCheck(param1, 64187);
        int var2 = 32 % ((param0 - 77) / 33);
    }

    public static void clearMenuAndTooltipStatics(int param0) {
        field_c = null;
        if (param0 == 0) {
          field_d = null;
          field_a = null;
          field_b = null;
          return;
        }
        AccountNameAndFrameSupport.completeEmailAvailabilityQuery(106, false);
        field_d = null;
        field_a = null;
        field_b = null;
    }

    final static void drawTintedHorizontalThreeSlice(RgbSprite[] param0, int param1, int param2, int param3, int param4, int param5) {
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        RgbSprite[] var12 = null;
        var11 = Confined.field_J ? 1 : 0;
        try {
          if (param0 != null &&
            param2 > 0) {
            var6_int = param0[0].field_t;
            var7 = param0[2].field_t;
            var8 = param0[1].field_t;
            param0[0].drawTintedGray(param4, param1, param5);
            param0[2].drawTintedGray(-var7 + param4 + param2, param1, param5);
            SoftwareRasterizer.saveClip(AgeValidator.field_l);
            if (param3 <= 43) {
              var12 = (RgbSprite[]) null;
              AccountNameAndFrameSupport.drawTintedHorizontalThreeSlice((RgbSprite[]) null, 54, 102, 49, -15, -58);
            }
            SoftwareRasterizer.intersectClip(param4 + var6_int, param1, -var7 + param2 + param4, param1 + param0[1].field_x);
            var9 = var6_int + param4;
            var10 = -var7 + (param2 + param4);
            for (param4 = var9; var10 > param4; param4 = param4 + var8) {
              param0[1].drawTintedGray(param4, param1, param5);
            }
            SoftwareRasterizer.restoreClip(AgeValidator.field_l);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("qj.D(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static String getAccountNameText(int param0) {
        if (ModalDialog.field_Q == ValidatedTextField.field_fb) {
          return EnemyFighter.field_Jb;
        }
        if (!AccountFormAndClientSupport.field_a.isAvailabilityCheckComplete(param0 + 17236)) {
          return AccountFormAndClientSupport.field_a.getEmailAddress(108);
        }
        if (param0 != 1) {
          AccountNameAndFrameSupport.clearMenuAndTooltipStatics(-6);
          if (RichTextWidget.field_S == ValidatedTextField.field_fb) {
            return AccountFormAndClientSupport.field_a.getEmailAddress(81);
          }
          return AudioAndDisplayResourceSupport.field_c;
        }
        if (RichTextWidget.field_S == ValidatedTextField.field_fb) {
          return AccountFormAndClientSupport.field_a.getEmailAddress(81);
        }
        return AudioAndDisplayResourceSupport.field_c;
    }

    static {
        field_d = "Start Game";
        field_c = new int[12];
        field_a = "<col=FFFFFF>Click and hold</col> to fire your basic energy weapon!";
    }
}
