/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PrivateMessagePreviewExplanation {
    static String field_a;

    final static void attachCanvasInputListeners(java.awt.Canvas param0, byte param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          CreatureEvent.attachKeyboardListeners(-104, (java.awt.Component) ((Object) param0));
          HailAnimation.attachMouseListeners(-30229, (java.awt.Component) ((Object) param0));
          if (null != ByteArrayPoolSupport.field_c) {
            ByteArrayPoolSupport.field_c.attach((java.awt.Component) ((Object) param0), (byte) -126);
          }
          if (param1 > 51) {
            return;
          }
          field_a = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("nl.B(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    PrivateMessagePreviewExplanation(FridgeScreen param0) {
    }

    public static void releaseStatics(int param0) {
        field_a = null;
        if (param0 >= -80) {
          field_a = (String) null;
        }
    }

    final static void showClientProgressOverlay(float param0, String param1, boolean param2, int param3) {
        if (param3 >= -9) {
          return;
        }
        try {
          if (null == FridgeViewProgressState.field_d) {
            FridgeViewProgressState.field_d = new ProgressDialog(DirectionalCreatureSpriteReveal.field_m, AnimationNode.field_i);
            DirectionalCreatureSpriteReveal.field_m.showDialog((UiWidget) (FridgeViewProgressState.field_d), (byte) 124);
          }
          FridgeViewProgressState.field_d.setProgress(50, param2, param0, param1);
          SoftwareRasterizer.clear();
          BattleVictoryWarningAndAssets.drawModalDialogLayers((byte) 53, true);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "nl.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_a = "This private message is prefixed with \"<col=9090FF>To <%1>:</col>\" on your screen.<br>On <%1>'s screen, it will be prefixed with \"<col=FF6060>From <%0>:</col>\", which is<br>a different length and may leave less room for the message itself.<br><br>This shading covers the area which is not available on <%1>'s screen.<br>Provided your message fits to the left of the shaded area,<br><%1> should be able to see it in full.<br><br>(Note: this may be inaccurate if <%1> is playing in a different<br>language from you.)";
    }
}
