/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DropTargetWidgetContainer extends WidgetWrapper {
    static GameAppletShell field_C;
    static String field_D;
    static int[][] field_F;
    static int field_E;

    final static void initializeStartupLogoAnimation(int param0, PcmStreamMixer param1, ResourceArchive param2, boolean param3) {
        try {
          CreatureHitFlashAnimation.field_l = param0 * RemoveDefeatedCreatureEffect.getTargetFrameRate(0) / 1000;
          PizzaArenaTheme.preloadJagexLogoAudio(param2, 64);
          FullscreenFocusCanvas.loadClientLogoModel(param2, 112);
          MembershipBenefitsArchiveState.loadStartupFinalFrameSlices(param2, param3);
          MonochromeRowCache.initializeLogoRasterization(-95);
          NoisePermutationCacheEntry.buildStartupLogoGlowSprite(65536);
          WhirlpoolDigest.field_d = 0 - CreatureHitFlashAnimation.field_l;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "re.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 >= -121) {
          field_C = (GameAppletShell) null;
          field_D = null;
          field_F = (int[][]) null;
          return;
        }
        field_D = null;
        field_F = (int[][]) null;
    }

    final void pointerReleased(int param0, int param1, byte param2, UiWidget param3, int param4, int param5) {
        DraggableWidgetContainer var7 = null;
        try {
          super.pointerReleased(param0, param1, param2, param3, param4, param5);
          var7 = WrappedAngleInterpolator.field_b;
          if (var7 != null) {
            if (!this.containsPointer(param4, param1, 0, param0, param5)) {
              return;
            }
            if (this.listener instanceof WidgetDropListener) {
              ((WidgetDropListener) (this.listener)).widgetDropped(this, var7, (byte) -128);
              WrappedAngleInterpolator.field_b = null;
              return;
            }
            if (var7.listener instanceof WidgetDropListener) {
              ((WidgetDropListener) (var7.listener)).widgetDropped(this, var7, (byte) -34);
              WrappedAngleInterpolator.field_b = null;
              return;
            }
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "re.H(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    private DropTargetWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetListener param5, UiWidget param6) {
        super(param0, param1, param2, param3, param4, param5);
        try {
          this.child = param6;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "re.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean contactSortsAfter(int param0, SocialContactListRow param1, SocialContactListRow param2) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = BachelorFridge.field_y;
        try {
          var3_int = -param1.field_wb + param2.field_wb;
          if (StandardContentDialog.field_gb != param2.field_vb) {
            if (null == param2.field_vb) {
              var3_int += 200;
            }
          } else {
            var3_int -= 200;
          }
          if (StandardContentDialog.field_gb == param1.field_vb) {
            var3_int += 200;
          } else {
            if (param1.field_vb == null) {
              var3_int -= 200;
            }
          }
          if (param0 != 29706) {
            field_D = (String) null;
          }
          return !(var3_int <= 0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_19_0 = var3;
          stackIn_19_1 = new StringBuilder().append("re.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    static {
        field_C = null;
        field_D = null;
    }
}
