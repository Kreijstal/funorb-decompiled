/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementUnlockNotice extends IntrusiveNode {
    static long field_f;
    int field_g;

    final static void detachCanvasInputListeners(java.awt.Canvas param0, boolean param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          DisplayMode.detachKeyboardListeners(param1, (java.awt.Component) ((Object) param0));
          MouseInput.detachMouseListeners((java.awt.Component) ((Object) param0), (byte) -64);
          if (param1) {
            AchievementUnlockNotice.popRasterTarget(1);
          }
          if (null == ContentTransitionDialog.field_eb) {
            return;
          }
          ContentTransitionDialog.field_eb.detach((java.awt.Component) ((Object) param0), true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("wf.C(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    AchievementUnlockNotice(int param0) {
        this.field_g = param0;
    }

    final static boolean shouldValidateCurrentLoginIdentifier(int param0) {
        if (param0 == -15200) {
          return AlphaWidgetContainer.field_x == MenuScreen.field_a ? true : false;
        }
        field_f = -51L;
        return AlphaWidgetContainer.field_x == MenuScreen.field_a ? true : false;
    }

    final static void popRasterTarget(int param0) {
        ScoreSubmissionAndVictoryText var1 = (ScoreSubmissionAndVictoryText) (HighscoreAndBackdropResources.field_a.removeLast(46));
        if (var1 == null) {
          throw new IllegalStateException();
        }
        if (param0 < -54) {
          SoftwareRasterizer.setRasterBuffer(var1.field_m, var1.field_o, var1.field_g);
          SoftwareRasterizer.setClip(var1.field_f, var1.field_k, var1.field_n, var1.field_i);
          var1.field_m = null;
          ReflectionCheckRequest.field_h.addLast(120, var1);
          return;
        }
        field_f = -72L;
        SoftwareRasterizer.setRasterBuffer(var1.field_m, var1.field_o, var1.field_g);
        SoftwareRasterizer.setClip(var1.field_f, var1.field_k, var1.field_n, var1.field_i);
        var1.field_m = null;
        ReflectionCheckRequest.field_h.addLast(120, var1);
    }

    static {
    }
}
