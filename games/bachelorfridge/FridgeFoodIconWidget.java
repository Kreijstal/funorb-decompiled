/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeFoodIconWidget extends UiComponent {
    static String field_vb;
    CreatureStatusEffectEntry field_zb;
    static Sprite field_yb;
    int field_wb;
    static String field_xb;

    final static EmailValidationError validateEmailLocalPart(String param0, int param1) {
        EmailValidationError stackIn_4_0 = null;
        EmailValidationError stackIn_7_0 = null;
        EmailValidationError stackIn_13_0 = null;
        int stackIn_22_0 = 0;
        EmailValidationError stackIn_27_0 = null;
        EmailValidationError stackIn_42_0 = null;
        EmailValidationError stackIn_46_0 = null;
        RuntimeException stackIn_52_0 = null;
        StringBuilder stackIn_52_1 = null;
        String stackIn_53_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        var6 = BachelorFridge.field_y;
        try {
          var2_int = param0.length();
          if (var2_int == 0) {
            stackIn_4_0 = BacteriumTimedPoseAnimation.field_j;
            return stackIn_4_0;
          }
          if (var2_int > 64) {
            stackIn_7_0 = ConfirmEmailLabelState.field_c;
            return stackIn_7_0;
          }
          if (param0.charAt(0) == 34) {
            if (param0.charAt(var2_int - 1) != 34) {
              stackIn_13_0 = CreatureViewerTutorialLesson.field_m;
              return stackIn_13_0;
            }
            var3 = 0;
            for (var4 = 1; var4 < var2_int - 1; var4++) {
              var5 = param0.charAt(var4);
              if (var5 == 92) {
                stackIn_22_0 = (var3 != 0) ? 0 : 1;
                var3 = stackIn_22_0;
              } else {
                if (var5 == 34 &&
                  var3 == 0) {
                  stackIn_27_0 = CreatureViewerTutorialLesson.field_m;
                  return stackIn_27_0;
                }
                var3 = 0;
              }
            }
            return null;
          }
          var3Lifetime1 = 0;
          if (param1 != -15679) {
            FridgeFoodIconWidget.releaseStatics(47);
          }
          for (var4Lifetime1 = 0; var4Lifetime1 < var2_int; var4Lifetime1++) {
            boolean decompiledFrameRemainder0 = true;
            var5Lifetime1 = param0.charAt(var4Lifetime1);
            if (var5Lifetime1 == 46) {
              if (var4Lifetime1 != 0 &&
                var4Lifetime1 != var2_int - 1 &&
                var3Lifetime1 == 0) {
                var3Lifetime1 = 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                stackIn_42_0 = CreatureViewerTutorialLesson.field_m;
                return stackIn_42_0;
              }
            }
            if (decompiledFrameRemainder0) {
              if (-1 == CreaturePoseAnimation.field_l.indexOf(var5Lifetime1)) {
                stackIn_46_0 = CreatureViewerTutorialLesson.field_m;
                return stackIn_46_0;
              }
              var3Lifetime1 = 0;
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_52_0 = var2;
          stackIn_52_1 = new StringBuilder().append("ona.B(");
          if (param0 == null) {
            stackIn_53_2 = "null";
          } else {
            stackIn_53_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_52_0), ((StringBuilder) (Object) stackIn_52_1).append(stackIn_53_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean isPowerOfTwoOrZero(int param0, int param1) {
        if (param1 != 34) {
          FridgeFoodIconWidget.releaseStatics(87);
        }
        return param0 == (-param0 & param0) ? true : false;
    }

    public static void releaseStatics(int param0) {
        field_xb = null;
        field_vb = null;
        field_yb = null;
        if (param0 != 1) {
          FridgeFoodIconWidget.releaseStatics(26);
        }
    }

    FridgeFoodIconWidget(int param0, Sprite param1, CreatureStatusEffectEntry param2) {
        try {
          this.field_p = 39;
          this.field_v = param1;
          this.field_wb = param0;
          this.field_sb = 39;
          if (QuickChatCategoryArchive.field_b.children != null) {
            this.field_kb = QuickChatCategoryArchive.field_b.children.countWithOffset(0) % 4 * 39;
            this.field_rb = 39 * (QuickChatCategoryArchive.field_b.children.countWithOffset(0) / 4);
          }
          this.field_zb = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ona.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_vb = "Please send me news and updates (I can unsubscribe at any time)";
        field_xb = "Cooldown <%0> turns";
    }
}
