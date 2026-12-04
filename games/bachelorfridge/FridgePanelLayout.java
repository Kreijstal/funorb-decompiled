/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgePanelLayout extends UiComponent {
    private UiComponent field_vb;

    final boolean updateAndPollPanelDismissal(boolean param0, byte param1) {
        int var3 = -74 / ((-55 - param1) / 48);
        this.updateComponentTreeInput(19842, true);
        if (FoodListSelectionState.field_c != 0) {
          if (this.field_R == 0) {
            return true;
          }
          return this.field_vb.field_R != 0 ? true : false;
        }
        if (this.field_vb.field_R == 0) {
          return false;
        }
        return true;
    }

    final static void registerSampleStreamForPlayback(int param0, PcmSampleStream param1) {
        try {
          RatedGameAndSuddenDeathLabels.registerSoundEffectStream(param1, (byte) -36);
          if (param0 != 0) {
            PcmSampleStream var3 = (PcmSampleStream) null;
            FridgePanelLayout.registerSampleStreamForPlayback(7, (PcmSampleStream) null);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ofa.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    FridgePanelLayout(UiComponent param0, UiComponent param1, UiComponent param2, UiComponent param3, UiComponent param4, UiComponent param5) {
        int var12 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        UiComponent var8 = null;
        UiComponent var9 = null;
        int var10 = 0;
        int var11 = 0;
        UiComponent var13 = null;
        UiComponent var14 = null;
        int var15 = 0;
        UiComponent var17 = null;
        int var10Lifetime1;
        try {
          var17 = new UiComponent(0L, param1, PizzaPartySpecial.field_p.toUpperCase());
          var17.field_N = 1;
          this.field_vb = new UiComponent(0L, param2);
          var8 = new UiComponent(0L, param3);
          var9 = new UiComponent(0L, param3, BacteriumVerticalSlideAnimation.field_k);
          var9.field_N = 1;
          var10 = 50;
          var11 = 0;
          for (var12 = 0; MenuSelectionState.field_d.length > var12; var12++) {
            var13 = new UiComponent(0L, param3, LoginExtraTextState.field_l[var12]);
            var14 = new UiComponent(0L, param3, MenuSelectionState.field_d[var12]);
            var15 = param3.field_jb.stringWidth(MenuSelectionState.field_d[var12]);
            if (var15 > var11) {
              var11 = var15;
            }
            var13.setBounds(15, 31407, 65, 20, var10);
            var14.setBounds(15, 31407, 640, 90, var10);
            var8.addChildComponent(-1, var13);
            var10 += 30;
            var8.addChildComponent(-1, var14);
          }
          var10 += 15;
          var17.setBounds(24, 31407, var11 + 110, 0, 0);
          this.setBounds(var17.field_p + var10, 31407, var17.field_sb, 100, 100);
          this.field_vb.setBounds(15, 31407, 15, -20 + var17.field_sb, 5);
          var8.setBounds(-var17.field_p + this.field_p, 31407, this.field_sb, 0, var17.field_p);
          var9.setBounds(15, 31407, this.field_sb, 0, 20);
          var8.field_eb = FridgePlayerProfile.createRoundedPanelBorderSprites(11579568, 3, var8.field_p, 8421504, 2105376, (byte) 17);
          var17.addChildComponent(-1, this.field_vb);
          var8.addChildComponent(-1, var9);
          this.addChildComponent(-1, var17);
          this.addChildComponent(-1, var8);
          var10Lifetime1 = 240 - (this.field_p >> 1);
          this.field_kb = 320 - (this.field_sb >> 1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_10_0 = var7;
          stackIn_10_1 = new StringBuilder().append("ofa.<init>(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param4 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param5 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    static {
    }
}
