/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxIconRenderer implements WidgetRenderer {
    static int field_c;
    static int field_b;
    static String field_a;

    final static void drawMenuLabelWithHighlights(int param0, int param1, int param2, String param3, int param4, int param5) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = param4 - 350;
          var7 = -param4 + (-param5 + 130);
          if (var6_int < var7) {
            var6_int = var7;
          }
          var8 = -(var6_int * 256 / 50) + 256;
          if (~var8 >= param0) {
            return;
          }
          if (var8 >= 256) {
            FriendlyFirePenalty.field_l.drawString(param3, param2, 15 + param4, param1, -1);
            return;
          }
          FriendlyFirePenalty.field_l.drawStringAlpha(param3, param2, 15 + param4, param1, -1, var8);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_11_0 = var6;
          stackIn_11_1 = new StringBuilder().append("wn.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static boolean containsPoint(int param0, int param1, int param2, int param3, byte param4, int param5, int param6) {
        if (param4 != -30) {
          field_a = (String) null;
          if (param1 < param3) {
            return false;
          }
          if (param1 >= param0 + param3) {
            return false;
          }
          if (param6 > param2) {
            return false;
          }
          if (param5 + param6 > param2) {
            return true;
          }
          return false;
        }
        if (param1 < param3) {
          return false;
        }
        if (param1 >= param0 + param3) {
          return false;
        }
        if (param6 > param2) {
          return false;
        }
        if (param5 + param6 > param2) {
          return true;
        }
        return false;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 <= 48) {
          CheckboxIconRenderer.containsPoint(-68, 71, -50, 47, (byte) 118, 122, -66);
        }
    }

    public final void paintWidget(int param0, boolean param1, int param2, UiWidget param3, boolean param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        RgbSprite var8 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            field_c = 70;
          }
          var6_int = param2 + param3.field_r;
          var7 = param3.field_j + param0;
          AchievementSubmission.drawVerticalGradientBorder((byte) -128, var6_int, var7, param3.field_f, param3.field_g);
          var8 = KeyboardFrameStateSupport.field_b[1];
          if (param3 instanceof InteractiveWidget &&
            ((InteractiveWidget) (param3)).field_A) {
            var8.drawAdditive(var6_int + 1 + (param3.field_g - var8.field_n >> 1), var7 + 1 + (param3.field_f - var8.field_o >> 1), 256);
          }
          if (!param3.isFocused(-122)) {
            return;
          }
          AgeValidator.drawClippedDottedRectangle(var6_int + 2, var7 + 2, false, param3.field_f - 4, -4 + param3.field_g);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_11_0 = var6;
          stackIn_11_1 = new StringBuilder().append("wn.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_b = 0;
        field_a = "Achieved: <%0>";
    }
}
