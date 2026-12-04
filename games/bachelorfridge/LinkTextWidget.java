/*
 * Decompiled by CFR-JS 0.4.0.
 */
class LinkTextWidget extends InteractiveWidget {
    static int[][] field_A;
    static String field_H;
    static BinaryBitmapFont field_D;
    private IntrusiveDeque field_G;
    static UiComponent field_F;
    private TextLinkRegion field_E;
    private String[] field_I;

    final void setBounds(int param0, int param1, byte param2, int param3, int param4) {
        try {
          super.setBounds(param0, param1, param2, param3, param4);
          this.rebuildHotspotBounds(21646);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "aha.P(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void activateFromInput(int param0, int param1, boolean param2, int param3) {
        RuntimeException runtimeException = null;
        int var5_int = 0;
        int var6 = 0;
        TextLinkRegion var7 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          super.activateFromInput(param0, param1, param2, param3);
          var5_int = -this.x + param0;
          if (param2) {
            field_D = (BinaryBitmapFont) null;
          }
          var6 = param3 - this.y;
          var7 = this.findHotspotAt(var6, 35, var5_int);
          if (null != var7 &&
            this.listener != null) {
            ((TextHotspotListener) ((Object) this.listener)).onTextHotspotActivated(var7.field_g, this, param1, (byte) 90);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "aha.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    LinkTextWidget(String param0, WidgetRenderer param1) {
        super(param0, (WidgetListener) null);
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_E = null;
        try {
          this.renderer = param1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("aha.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void loadGameInterfaceText(byte param0, ResourceArchive param1) {
        class GameTextLoader {
            RuntimeException stackIn_2085_0;
            StringBuilder stackIn_2085_1;
            String stackIn_2086_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            byte param0;
            ResourceArchive param1;
            boolean finished;
            GameTextLoader(byte initialParam0, ResourceArchive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2085_0 = null;
                this.stackIn_2085_1 = null;
                this.stackIn_2086_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadAchievementsInstructionsAndTurnLabels() throws java.lang.RuntimeException {
                IsaacRandom.field_g = param1;
                var2 = BuffVendorAnimation.readNamedClientTextResource("text_game_name", (byte) 105);
                if (var2 != null) {
                  EdgeDetectOperator.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("text_benefits,0", (byte) 124);
                if (null != var2) {
                  FridgeRoutePlanner.field_n[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("text_benefits,1", (byte) 85);
                if (var2 != null) {
                  FridgeRoutePlanner.field_n[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("text_benefits,2", (byte) 121);
                if (var2 != null) {
                  FridgeRoutePlanner.field_n[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,0", (byte) 82);
                if (var2 != null) {
                  EventEffect.field_g[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,1", (byte) 73);
                if (null != var2) {
                  EventEffect.field_g[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,2", (byte) 123);
                if (null != var2) {
                  EventEffect.field_g[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,3", (byte) 93);
                if (null != var2) {
                  EventEffect.field_g[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,4", (byte) 92);
                if (null != var2) {
                  EventEffect.field_g[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,5", (byte) 114);
                if (var2 != null) {
                  EventEffect.field_g[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,6", (byte) 81);
                if (var2 != null) {
                  EventEffect.field_g[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,7", (byte) 104);
                if (var2 != null) {
                  EventEffect.field_g[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,8", (byte) 103);
                if (null != var2) {
                  EventEffect.field_g[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,9", (byte) 116);
                if (null != var2) {
                  EventEffect.field_g[9] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,10", (byte) 88);
                if (null != var2) {
                  EventEffect.field_g[10] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,11", (byte) 125);
                if (var2 != null) {
                  EventEffect.field_g[11] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,12", (byte) 116);
                if (var2 != null) {
                  EventEffect.field_g[12] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,13", (byte) 113);
                if (null != var2) {
                  EventEffect.field_g[13] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,14", (byte) 125);
                if (var2 != null) {
                  EventEffect.field_g[14] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,15", (byte) 78);
                if (var2 != null) {
                  EventEffect.field_g[15] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,16", (byte) 108);
                if (var2 != null) {
                  EventEffect.field_g[16] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,17", (byte) 112);
                if (var2 != null) {
                  EventEffect.field_g[17] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,18", (byte) 71);
                if (null != var2) {
                  EventEffect.field_g[18] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,19", (byte) 90);
                if (null != var2) {
                  EventEffect.field_g[19] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,20", (byte) 90);
                if (var2 != null) {
                  EventEffect.field_g[20] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,21", (byte) 92);
                if (var2 != null) {
                  EventEffect.field_g[21] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,22", (byte) 98);
                if (var2 != null) {
                  EventEffect.field_g[22] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,23", (byte) 127);
                if (var2 != null) {
                  EventEffect.field_g[23] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,24", (byte) 72);
                if (null != var2) {
                  EventEffect.field_g[24] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,25", (byte) 84);
                if (var2 != null) {
                  EventEffect.field_g[25] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,26", (byte) 93);
                if (var2 != null) {
                  EventEffect.field_g[26] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,27", (byte) 119);
                if (null != var2) {
                  EventEffect.field_g[27] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,28", (byte) 74);
                if (var2 != null) {
                  EventEffect.field_g[28] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,29", (byte) 126);
                if (null != var2) {
                  EventEffect.field_g[29] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,30", (byte) 84);
                if (var2 != null) {
                  EventEffect.field_g[30] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,31", (byte) 109);
                if (null != var2) {
                  EventEffect.field_g[31] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,32", (byte) 89);
                if (null != var2) {
                  EventEffect.field_g[32] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,33", (byte) 88);
                if (var2 != null) {
                  EventEffect.field_g[33] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,34", (byte) 96);
                if (var2 != null) {
                  EventEffect.field_g[34] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,35", (byte) 93);
                if (null != var2) {
                  EventEffect.field_g[35] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,36", (byte) 70);
                if (null != var2) {
                  EventEffect.field_g[36] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,37", (byte) 101);
                if (null != var2) {
                  EventEffect.field_g[37] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,38", (byte) 104);
                if (null != var2) {
                  EventEffect.field_g[38] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,39", (byte) 88);
                if (var2 != null) {
                  EventEffect.field_g[39] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,40", (byte) 99);
                if (null != var2) {
                  EventEffect.field_g[40] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,41", (byte) 95);
                if (null != var2) {
                  EventEffect.field_g[41] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,42", (byte) 88);
                if (var2 != null) {
                  EventEffect.field_g[42] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,43", (byte) 85);
                if (var2 != null) {
                  EventEffect.field_g[43] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,44", (byte) 86);
                if (null != var2) {
                  EventEffect.field_g[44] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,45", (byte) 108);
                if (var2 != null) {
                  EventEffect.field_g[45] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,46", (byte) 70);
                if (null != var2) {
                  EventEffect.field_g[46] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,47", (byte) 78);
                if (null != var2) {
                  EventEffect.field_g[47] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,48", (byte) 84);
                if (null != var2) {
                  EventEffect.field_g[48] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_names,49", (byte) 100);
                if (null != var2) {
                  EventEffect.field_g[49] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,0", (byte) 113);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,1", (byte) 109);
                if (null != var2) {
                  DiveBomberAnimation.field_y[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,2", (byte) 105);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,3", (byte) 100);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,4", (byte) 121);
                if (null != var2) {
                  DiveBomberAnimation.field_y[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,5", (byte) 97);
                if (null != var2) {
                  DiveBomberAnimation.field_y[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,6", (byte) 97);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,7", (byte) 99);
                if (null != var2) {
                  DiveBomberAnimation.field_y[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,8", (byte) 94);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,9", (byte) 111);
                if (null != var2) {
                  DiveBomberAnimation.field_y[9] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,10", (byte) 107);
                if (null != var2) {
                  DiveBomberAnimation.field_y[10] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,11", (byte) 111);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[11] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,12", (byte) 126);
                if (null != var2) {
                  DiveBomberAnimation.field_y[12] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,13", (byte) 110);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[13] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,14", (byte) 127);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[14] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,15", (byte) 72);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[15] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,16", (byte) 110);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[16] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,17", (byte) 124);
                if (null != var2) {
                  DiveBomberAnimation.field_y[17] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,18", (byte) 74);
                if (null != var2) {
                  DiveBomberAnimation.field_y[18] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,19", (byte) 106);
                if (null != var2) {
                  DiveBomberAnimation.field_y[19] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,20", (byte) 92);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[20] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,21", (byte) 117);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[21] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,22", (byte) 104);
                if (null != var2) {
                  DiveBomberAnimation.field_y[22] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,23", (byte) 102);
                if (null != var2) {
                  DiveBomberAnimation.field_y[23] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,24", (byte) 93);
                if (null != var2) {
                  DiveBomberAnimation.field_y[24] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,25", (byte) 118);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[25] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,26", (byte) 100);
                if (null != var2) {
                  DiveBomberAnimation.field_y[26] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,27", (byte) 72);
                if (null != var2) {
                  DiveBomberAnimation.field_y[27] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,28", (byte) 82);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[28] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,29", (byte) 71);
                if (null != var2) {
                  DiveBomberAnimation.field_y[29] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,30", (byte) 72);
                if (null != var2) {
                  DiveBomberAnimation.field_y[30] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,31", (byte) 74);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[31] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,32", (byte) 90);
                if (null != var2) {
                  DiveBomberAnimation.field_y[32] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,33", (byte) 72);
                if (null != var2) {
                  DiveBomberAnimation.field_y[33] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,34", (byte) 115);
                if (null != var2) {
                  DiveBomberAnimation.field_y[34] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,35", (byte) 87);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[35] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,36", (byte) 106);
                if (null != var2) {
                  DiveBomberAnimation.field_y[36] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,37", (byte) 73);
                if (null != var2) {
                  DiveBomberAnimation.field_y[37] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,38", (byte) 71);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[38] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,39", (byte) 74);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[39] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,40", (byte) 93);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[40] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,41", (byte) 83);
                if (null != var2) {
                  DiveBomberAnimation.field_y[41] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,42", (byte) 99);
                if (null != var2) {
                  DiveBomberAnimation.field_y[42] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,43", (byte) 82);
                if (null != var2) {
                  DiveBomberAnimation.field_y[43] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,44", (byte) 93);
                if (null != var2) {
                  DiveBomberAnimation.field_y[44] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,45", (byte) 105);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[45] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,46", (byte) 79);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[46] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,47", (byte) 73);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[47] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,48", (byte) 109);
                if (null != var2) {
                  DiveBomberAnimation.field_y[48] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("achievement_criteria,49", (byte) 86);
                if (var2 != null) {
                  DiveBomberAnimation.field_y[49] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptlabels,0", (byte) 113);
                if (var2 != null) {
                  FrameAndConfirmButtonPainter.field_b[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptlabels,1", (byte) 123);
                if (var2 != null) {
                  FrameAndConfirmButtonPainter.field_b[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptlabels,2", (byte) 98);
                if (var2 != null) {
                  FrameAndConfirmButtonPainter.field_b[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptlabels,3", (byte) 111);
                if (var2 != null) {
                  FrameAndConfirmButtonPainter.field_b[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptlabels,4", (byte) 90);
                if (null != var2) {
                  FrameAndConfirmButtonPainter.field_b[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,0,0", (byte) 107);
                if (null != var2) {
                  CreatureSpriteRenderer.field_y[0][0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,0,1", (byte) 127);
                if (null != var2) {
                  CreatureSpriteRenderer.field_y[0][1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,0,2", (byte) 96);
                if (var2 != null) {
                  CreatureSpriteRenderer.field_y[0][2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,0,3", (byte) 85);
                if (var2 != null) {
                  CreatureSpriteRenderer.field_y[0][3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,0,4", (byte) 91);
                if (null != var2) {
                  CreatureSpriteRenderer.field_y[0][4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,1,0", (byte) 93);
                if (var2 != null) {
                  CreatureSpriteRenderer.field_y[1][0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,1,1", (byte) 72);
                if (null != var2) {
                  CreatureSpriteRenderer.field_y[1][1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,1,2", (byte) 88);
                if (var2 != null) {
                  CreatureSpriteRenderer.field_y[1][2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,2,0", (byte) 88);
                if (null != var2) {
                  CreatureSpriteRenderer.field_y[2][0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,2,1", (byte) 125);
                if (null != var2) {
                  CreatureSpriteRenderer.field_y[2][1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,2,2", (byte) 110);
                if (var2 != null) {
                  CreatureSpriteRenderer.field_y[2][2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,2,3", (byte) 90);
                if (var2 != null) {
                  CreatureSpriteRenderer.field_y[2][3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,3,0", (byte) 87);
                if (var2 != null) {
                  CreatureSpriteRenderer.field_y[3][0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,3,1", (byte) 125);
                if (null != var2) {
                  CreatureSpriteRenderer.field_y[3][1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,3,2", (byte) 114);
                if (var2 != null) {
                  CreatureSpriteRenderer.field_y[3][2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,4,0", (byte) 115);
                if (null != var2) {
                  CreatureSpriteRenderer.field_y[4][0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,4,1", (byte) 107);
                if (var2 != null) {
                  CreatureSpriteRenderer.field_y[4][1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,4,2", (byte) 92);
                if (null != var2) {
                  CreatureSpriteRenderer.field_y[4][2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gameoptnames,4,3", (byte) 112);
                if (var2 != null) {
                  CreatureSpriteRenderer.field_y[4][3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("keycode_up", (byte) 89);
                if (var2 != null) {
                  SlowAllEvent.field_r = var2[0] & 255;
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("keycode_left", (byte) 117);
                if (null != var2) {
                  AccountDialogAndTextJoinState.field_a = 255 & var2[0];
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("keycode_down", (byte) 81);
                if (var2 != null) {
                  RageTileReactionAnimation.field_g = 255 & var2[0];
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("keycode_right", (byte) 125);
                if (null != var2) {
                  MartyrEvent.field_s = 255 & var2[0];
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_welcome,0", (byte) 106);
                if (var2 != null) {
                  EventAnimation.field_j[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_welcome,1", (byte) 92);
                if (var2 != null) {
                  EventAnimation.field_j[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_welcome,2", (byte) 70);
                if (null != var2) {
                  EventAnimation.field_j[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_welcome,3", (byte) 122);
                if (var2 != null) {
                  EventAnimation.field_j[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_welcome,4", (byte) 101);
                if (null != var2) {
                  EventAnimation.field_j[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_welcome,5", (byte) 114);
                if (var2 != null) {
                  EventAnimation.field_j[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_welcome,6", (byte) 90);
                if (null != var2) {
                  EventAnimation.field_j[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_welcome,7", (byte) 71);
                if (null != var2) {
                  EventAnimation.field_j[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_welcome,8", (byte) 102);
                if (var2 != null) {
                  EventAnimation.field_j[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_alive,0", (byte) 84);
                if (null != var2) {
                  EventAnimation.field_s[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_alive,1", (byte) 75);
                if (var2 != null) {
                  EventAnimation.field_s[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_alive,2", (byte) 110);
                if (var2 != null) {
                  EventAnimation.field_s[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_alive,3", (byte) 89);
                if (var2 != null) {
                  EventAnimation.field_s[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_alive,4", (byte) 119);
                if (var2 != null) {
                  EventAnimation.field_s[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_alive,5", (byte) 113);
                if (var2 != null) {
                  EventAnimation.field_s[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_alive,6", (byte) 126);
                if (null != var2) {
                  EventAnimation.field_s[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_alive,7", (byte) 80);
                if (var2 != null) {
                  EventAnimation.field_s[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_skills,0", (byte) 104);
                if (var2 != null) {
                  EventAnimation.field_k[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_skills,1", (byte) 81);
                if (var2 != null) {
                  EventAnimation.field_k[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_skills,2", (byte) 103);
                if (null != var2) {
                  EventAnimation.field_k[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_skills,3", (byte) 123);
                if (null != var2) {
                  EventAnimation.field_k[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_battles,0", (byte) 86);
                if (null != var2) {
                  EventAnimation.field_o[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_battles,1", (byte) 106);
                if (null != var2) {
                  EventAnimation.field_o[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_battles,2", (byte) 81);
                if (var2 != null) {
                  EventAnimation.field_o[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_battles,3", (byte) 96);
                if (var2 != null) {
                  EventAnimation.field_o[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_battles,4", (byte) 71);
                if (null != var2) {
                  EventAnimation.field_o[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_battles,5", (byte) 88);
                if (null != var2) {
                  EventAnimation.field_o[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_battles,6", (byte) 119);
                if (var2 != null) {
                  EventAnimation.field_o[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_terrain,0", (byte) 113);
                if (null != var2) {
                  EventAnimation.field_t[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_terrain,1", (byte) 120);
                if (var2 != null) {
                  EventAnimation.field_t[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_terrain,2", (byte) 115);
                if (null != var2) {
                  EventAnimation.field_t[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_terrain,3", (byte) 106);
                if (var2 != null) {
                  EventAnimation.field_t[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_terrain,4", (byte) 99);
                if (null != var2) {
                  EventAnimation.field_t[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_terrain,5", (byte) 93);
                if (null != var2) {
                  EventAnimation.field_t[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_terrain,6", (byte) 115);
                if (var2 != null) {
                  EventAnimation.field_t[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_terrain,7", (byte) 127);
                if (null != var2) {
                  EventAnimation.field_t[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_terrain,8", (byte) 96);
                if (null != var2) {
                  EventAnimation.field_t[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_terrain,9", (byte) 107);
                if (null != var2) {
                  EventAnimation.field_t[9] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_rewards,0", (byte) 89);
                if (var2 != null) {
                  EventAnimation.field_u[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_rewards,1", (byte) 113);
                if (var2 != null) {
                  EventAnimation.field_u[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_rewards,2", (byte) 111);
                if (var2 != null) {
                  EventAnimation.field_u[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("instructions_page_rewards,3", (byte) 110);
                if (var2 != null) {
                  EventAnimation.field_u[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gamemode_names,0", (byte) 105);
                if (var2 != null) {
                  ClampOperator.field_o[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gamemode_names,1", (byte) 121);
                if (var2 != null) {
                  ClampOperator.field_o[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("gamemode_names,2", (byte) 76);
                if (null != var2) {
                  ClampOperator.field_o[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("open_fridge", (byte) 90);
                if (var2 != null) {
                  ActiveBattleScreenState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("rating_byrating_short", (byte) 115);
                if (var2 != null) {
                  WidgetTheme.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("rating_bywin_short", (byte) 78);
                if (var2 != null) {
                  ResetSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("all", (byte) 115);
                if (null != var2) {
                  TextureSampleOperator.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("bakery", (byte) 102);
                if (null != var2) {
                  MandelbrotOperator.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("meat", (byte) 80);
                if (null != var2) {
                  MiniCreatureStatsPanel.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("fish", (byte) 116);
                if (null != var2) {
                  FridgeFoodInstructionText.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("dairy", (byte) 101);
                if (var2 != null) {
                  MusicVolumeAndLocalizedStartupState.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("fruitnveg", (byte) 116);
                if (null != var2) {
                  FlyEvent.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("drinks", (byte) 85);
                if (null != var2) {
                  MandelbrotOperator.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("readymeal", (byte) 96);
                if (var2 != null) {
                  LoadingBackdropAndFoodLabels.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("misc", (byte) 94);
                if (var2 != null) {
                  DirectionalBattleParticle.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("options", (byte) 92);
                if (null != var2) {
                  BitPacketBuffer.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("price", (byte) 81);
                if (var2 != null) {
                  TimedAreaAttackAnimation.field_u = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("shop_back", (byte) 113);
                if (var2 != null) {
                  SetBoardTileTimers.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("total_cost", (byte) 122);
                if (var2 != null) {
                  AgeValidator.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("wallet", (byte) 122);
                if (var2 != null) {
                  GameMenuScreen.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("add_to_cart", (byte) 117);
                if (var2 != null) {
                  BacteriumVerticalSlideAnimation.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("confirm", (byte) 81);
                if (null != var2) {
                  MembershipBenefitsAssets.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("moves_set", (byte) 122);
                if (null != var2) {
                  DelegatingCanvas.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("actions", (byte) 111);
                if (var2 != null) {
                  MovementAnimation.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("exit_stats", (byte) 82);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("stats", (byte) 126);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("start", (byte) 83);
                if (null != var2) {
                  VoronoiNoiseOperator.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("wait", (byte) 88);
                if (var2 != null) {
                  FridgeGridCell.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("select_creatures", (byte) 73);
                if (null != var2) {
                  InsanoSauceSpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("selected", (byte) 76);
                if (null != var2) {
                  MartyrEvent.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("selected_val", (byte) 127);
                if (var2 != null) {
                  BacteriumBubbleAnimation.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("right_click_to_view_stats", (byte) 83);
                if (null != var2) {
                  MembershipBenefitsPriceSpriteState.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("end_turn", (byte) 125);
                if (var2 != null) {
                  NetworkGameClient.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("flag_captured", (byte) 88);
            }
            void loadBattlePhasesMovesAndStatusEffects() throws java.lang.RuntimeException {
                if (var2 != null) {
                  FlyCaptureAnimation.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("move_phase", (byte) 95);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("attack_phase", (byte) 122);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("phases,0", (byte) 122);
                if (null != var2) {
                  BattleCameraPanAnimation.field_l[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("phases,1", (byte) 75);
                if (var2 != null) {
                  BattleCameraPanAnimation.field_l[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("phase", (byte) 87);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("warning_win", (byte) 118);
                if (null != var2) {
                  BattleVictoryWarningAndAssets.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("warning_you_win", (byte) 75);
                if (null != var2) {
                  ByteStorage.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("view_stats", (byte) 80);
                if (var2 != null) {
                  CreatureMovementDefinition.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("cancel", (byte) 116);
                if (null != var2) {
                  BananarangSpecial.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("cooldown", (byte) 120);
                if (null != var2) {
                  FridgeFoodIconWidget.field_xb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("cooldown_ready", (byte) 111);
                if (null != var2) {
                  CreatureReadyMessageState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("on_cooldown", (byte) 80);
                if (var2 != null) {
                  QuickChatLobbyMessages.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("cant_use", (byte) 71);
                if (var2 != null) {
                  FullHealEvent.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("spectate_waiting_for_teamselect", (byte) 107);
                if (var2 != null) {
                  BagAndTileDropSprites.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("fly_immunity", (byte) 70);
                if (var2 != null) {
                  ClamsAnimation.field_A = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("xturnsremaining", (byte) 88);
                if (null != var2) {
                  TimedAreaAttackAnimation.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("xunreadmessages", (byte) 76);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("has_offered_draw", (byte) 120);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("has_withdrawn_draw", (byte) 90);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("spectating", (byte) 98);
                if (null != var2) {
                  BufferedSocket.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("turn", (byte) 95);
                if (var2 != null) {
                  FishRainSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("suddendeath", (byte) 90);
                if (var2 != null) {
                  RatedGameAndSuddenDeathLabels.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("you", (byte) 94);
                if (var2 != null) {
                  CreatureRemovalConfirmationDialog.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("you_win", (byte) 110);
                if (var2 != null) {
                  BasicMoveDefinition.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("x_wins", (byte) 109);
                if (null != var2) {
                  MeshFaceNormal.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_drawn", (byte) 79);
                if (null != var2) {
                  LobbyChatHistoryState.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("chat", (byte) 70);
                if (var2 != null) {
                  ArenaTheme.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("resigned", (byte) 105);
                if (null != var2) {
                  ZombiesAnimation.field_w = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("out", (byte) 103);
                if (var2 != null) {
                  HomingMissilePhase.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("offered_draw", (byte) 76);
                if (null != var2) {
                  DisableSpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("resisted", (byte) 84);
                if (null != var2) {
                  RestoreBaseTileFlags.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("failed", (byte) 90);
                if (null != var2) {
                  PerlinNoiseOperator.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("no_target", (byte) 97);
                if (var2 != null) {
                  ShuffleSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("disarmed", (byte) 73);
                if (null != var2) {
                  BattleSoundAndDisarmState.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("ignored", (byte) 120);
                if (var2 != null) {
                  NetworkArchiveRequest.field_w = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("target_blocked", (byte) 98);
                if (var2 != null) {
                  MoveCreatureEffect.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("refreshed", (byte) 78);
                if (null != var2) {
                  LobbyChatHistoryState.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("cleared", (byte) 110);
                if (null != var2) {
                  CreaturePartAnimationSequence.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("postwin_columns,0", (byte) 84);
                if (var2 != null) {
                  BattleStatisticsColumnLabels.field_a[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("postwin_columns,1", (byte) 72);
                if (var2 != null) {
                  BattleStatisticsColumnLabels.field_a[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("postwin_columns,2", (byte) 125);
                if (var2 != null) {
                  BattleStatisticsColumnLabels.field_a[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("postwin_columns,3", (byte) 104);
                if (null != var2) {
                  BattleStatisticsColumnLabels.field_a[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("postwin_columns,4", (byte) 87);
                if (null != var2) {
                  BattleStatisticsColumnLabels.field_a[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("postwin_columns,5", (byte) 117);
                if (null != var2) {
                  BattleStatisticsColumnLabels.field_a[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("postwin_columns,6", (byte) 101);
                if (var2 != null) {
                  BattleStatisticsColumnLabels.field_a[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("HP", (byte) 85);
                if (null != var2) {
                  HazmatAnimation.field_w = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("SPEED", (byte) 113);
                if (null != var2) {
                  SetTileTerrainEffect.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("ATTACK", (byte) 107);
                if (var2 != null) {
                  ArchiveNetworkClient.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("SPATTACK", (byte) 76);
                if (null != var2) {
                  CreatureBounceAnimation.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("WAITING_FOR_SAVEGAME", (byte) 98);
                if (var2 != null) {
                  AlphaWidgetContainer.field_E = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TURNS_AVAILABLE", (byte) 82);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("SKIP_TURN", (byte) 101);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("SHOPS", (byte) 85);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("CURRENT_MONEY", (byte) 123);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("BASKET", (byte) 107);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("COST", (byte) 71);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("BUY", (byte) 86);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("ADD_TO_BASKET", (byte) 95);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("REMOVE_ITEM", (byte) 121);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("EXIT", (byte) 71);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("OK", (byte) 80);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("UPGRADE_FRIDGE", (byte) 120);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("SCORE", (byte) 116);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("FIGHT_WAIT", (byte) 98);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("are_you_sure", (byte) 122);
                if (null != var2) {
                  CreatureReferenceAndRemovalState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("your_x_will_be_lost", (byte) 88);
                if (var2 != null) {
                  MultiplayerAccessMessages.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("delete", (byte) 87);
                if (null != var2) {
                  OneSpecial.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("members_only", (byte) 83);
                if (var2 != null) {
                  ActiveBattleScreenState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("you_cant_delete", (byte) 74);
                if (var2 != null) {
                  FishRainEvent.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("need_at_least_four", (byte) 83);
                if (null != var2) {
                  StartupUiAndReportTextState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("ERROR_NOT_ENOUGH_MONEY", (byte) 117);
                if (null != var2) {
                  GasCloudSpecial.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("error_wrong_moves", (byte) 83);
                if (var2 != null) {
                  EquipmentRequirementAndFriendIndexState.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("error_cannot_enter_arena_justplay", (byte) 99);
                if (var2 != null) {
                  DamageEffect.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("error_cannot_enter_arena_nocreatures", (byte) 79);
                if (var2 != null) {
                  BacteriumBubbleAnimation.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("must_be_rated", (byte) 95);
                if (null != var2) {
                  LobbyChatHistoryState.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("FOOD_CATEGORIES,0", (byte) 80);
                if (var2 != null) {
                  EmailValidationError.field_b[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("FOOD_CATEGORIES,1", (byte) 78);
                if (var2 != null) {
                  EmailValidationError.field_b[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("FOOD_CATEGORIES,2", (byte) 114);
                if (null != var2) {
                  EmailValidationError.field_b[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("FOOD_CATEGORIES,3", (byte) 88);
                if (null != var2) {
                  EmailValidationError.field_b[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("FOOD_CATEGORIES,4", (byte) 104);
                if (var2 != null) {
                  EmailValidationError.field_b[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("FOOD_CATEGORIES,5", (byte) 93);
                if (null != var2) {
                  EmailValidationError.field_b[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("FOOD_CATEGORIES,6", (byte) 115);
                if (var2 != null) {
                  EmailValidationError.field_b[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("FOOD_CATEGORIES,7", (byte) 95);
                if (var2 != null) {
                  EmailValidationError.field_b[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("MOVEMENT_TYPES,0", (byte) 121);
                if (null != var2) {
                  MoveEventAnimation.field_A[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("MOVEMENT_TYPES,1", (byte) 87);
                if (null != var2) {
                  MoveEventAnimation.field_A[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("MOVEMENT_TYPES,2", (byte) 120);
                if (null != var2) {
                  MoveEventAnimation.field_A[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,0", (byte) 107);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,1", (byte) 86);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,2", (byte) 115);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,3", (byte) 72);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,4", (byte) 78);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,5", (byte) 77);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,6", (byte) 75);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,7", (byte) 83);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,8", (byte) 123);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,9", (byte) 97);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[9] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,10", (byte) 77);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[10] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,11", (byte) 93);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[11] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,12", (byte) 88);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[12] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,13", (byte) 123);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[13] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,14", (byte) 98);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[14] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,15", (byte) 117);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[15] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,16", (byte) 105);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[16] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,17", (byte) 102);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[17] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,18", (byte) 106);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[18] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,19", (byte) 94);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[19] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,20", (byte) 87);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[20] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,21", (byte) 71);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[21] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,22", (byte) 72);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[22] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,23", (byte) 116);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[23] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,24", (byte) 96);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[24] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,25", (byte) 75);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[25] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,26", (byte) 79);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[26] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,27", (byte) 95);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[27] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,28", (byte) 120);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[28] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,29", (byte) 79);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[29] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,30", (byte) 89);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[30] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,31", (byte) 120);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[31] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,32", (byte) 122);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[32] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,33", (byte) 80);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[33] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,34", (byte) 71);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[34] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,35", (byte) 110);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[35] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,36", (byte) 117);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[36] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,37", (byte) 109);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[37] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,38", (byte) 114);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[38] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,39", (byte) 125);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[39] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,40", (byte) 74);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[40] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,41", (byte) 107);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[41] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,42", (byte) 123);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[42] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,43", (byte) 89);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[43] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,44", (byte) 79);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[44] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,45", (byte) 92);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[45] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,46", (byte) 91);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[46] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,47", (byte) 79);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[47] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,48", (byte) 102);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[48] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,49", (byte) 88);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[49] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,50", (byte) 77);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[50] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,51", (byte) 115);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[51] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,52", (byte) 87);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[52] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,53", (byte) 103);
                if (null != var2) {
                  CreatureStatusEffectEntry.field_g[53] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_TEXT,54", (byte) 95);
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_g[54] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("raised", (byte) 94);
                if (null != var2) {
                  QueuedByteAndShortPacket.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,0", (byte) 95);
                if (null != var2) {
                  HoveringStatusVisual.field_k[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,1", (byte) 80);
                if (null != var2) {
                  HoveringStatusVisual.field_k[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,2", (byte) 111);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,3", (byte) 96);
                if (null != var2) {
                  HoveringStatusVisual.field_k[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,4", (byte) 121);
                if (null != var2) {
                  HoveringStatusVisual.field_k[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,5", (byte) 107);
                if (null != var2) {
                  HoveringStatusVisual.field_k[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,6", (byte) 78);
                if (null != var2) {
                  HoveringStatusVisual.field_k[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,7", (byte) 87);
                if (null != var2) {
                  HoveringStatusVisual.field_k[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,8", (byte) 93);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,9", (byte) 102);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[9] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                if (param0 < 15) {
                  LinkTextWidget.loadGameInterfaceText((byte) 51, (ResourceArchive) null);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,10", (byte) 82);
                if (null != var2) {
                  HoveringStatusVisual.field_k[10] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,11", (byte) 77);
                if (null != var2) {
                  HoveringStatusVisual.field_k[11] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,12", (byte) 75);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[12] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,13", (byte) 122);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[13] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,14", (byte) 119);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[14] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,15", (byte) 83);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[15] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,16", (byte) 114);
                if (null != var2) {
                  HoveringStatusVisual.field_k[16] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,17", (byte) 127);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[17] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,18", (byte) 74);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[18] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,19", (byte) 123);
                if (null != var2) {
                  HoveringStatusVisual.field_k[19] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,20", (byte) 108);
                if (null != var2) {
                  HoveringStatusVisual.field_k[20] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,21", (byte) 95);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[21] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,22", (byte) 91);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[22] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,23", (byte) 102);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[23] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,24", (byte) 122);
                if (null != var2) {
                  HoveringStatusVisual.field_k[24] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,25", (byte) 82);
                if (null != var2) {
                  HoveringStatusVisual.field_k[25] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,26", (byte) 83);
                if (null != var2) {
                  HoveringStatusVisual.field_k[26] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,27", (byte) 74);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[27] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,28", (byte) 98);
                if (null != var2) {
                  HoveringStatusVisual.field_k[28] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,29", (byte) 127);
                if (null != var2) {
                  HoveringStatusVisual.field_k[29] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,30", (byte) 115);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[30] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,31", (byte) 83);
                if (null != var2) {
                  HoveringStatusVisual.field_k[31] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,32", (byte) 117);
                if (null != var2) {
                  HoveringStatusVisual.field_k[32] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,33", (byte) 91);
                if (null != var2) {
                  HoveringStatusVisual.field_k[33] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,34", (byte) 106);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[34] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,35", (byte) 104);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[35] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,36", (byte) 85);
                if (null != var2) {
                  HoveringStatusVisual.field_k[36] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,37", (byte) 76);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[37] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,38", (byte) 93);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[38] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,39", (byte) 88);
                if (null != var2) {
                  HoveringStatusVisual.field_k[39] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,40", (byte) 95);
                if (null != var2) {
                  HoveringStatusVisual.field_k[40] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,41", (byte) 73);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[41] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,42", (byte) 78);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[42] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,43", (byte) 107);
                if (null != var2) {
                  HoveringStatusVisual.field_k[43] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,44", (byte) 106);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[44] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,45", (byte) 125);
                if (null != var2) {
                  HoveringStatusVisual.field_k[45] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,46", (byte) 103);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[46] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,47", (byte) 110);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[47] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,48", (byte) 110);
                if (null != var2) {
                  HoveringStatusVisual.field_k[48] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,49", (byte) 85);
                if (null != var2) {
                  HoveringStatusVisual.field_k[49] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,50", (byte) 109);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[50] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,51", (byte) 75);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[51] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,52", (byte) 100);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[52] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,53", (byte) 98);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[53] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECTS_DESC,54", (byte) 93);
                if (var2 != null) {
                  HoveringStatusVisual.field_k[54] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,0", (byte) 108);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,1", (byte) 95);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,2", (byte) 75);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,3", (byte) 84);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,4", (byte) 71);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,5", (byte) 115);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,6", (byte) 117);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,7", (byte) 72);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,8", (byte) 123);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,9", (byte) 107);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[9] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,10", (byte) 105);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[10] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,11", (byte) 108);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[11] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,12", (byte) 121);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[12] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,13", (byte) 74);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[13] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,14", (byte) 72);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[14] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,15", (byte) 70);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[15] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,16", (byte) 92);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[16] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,17", (byte) 112);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[17] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
            }
            void loadTileDescriptionsTutorialAndRewards() throws java.lang.RuntimeException {
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,18", (byte) 110);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[18] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,19", (byte) 122);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[19] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,20", (byte) 126);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[20] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,21", (byte) 80);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[21] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,22", (byte) 85);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[22] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,23", (byte) 93);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[23] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,24", (byte) 86);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[24] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,25", (byte) 105);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[25] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,26", (byte) 72);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[26] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,27", (byte) 81);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[27] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,28", (byte) 103);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[28] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,29", (byte) 125);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[29] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,30", (byte) 101);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[30] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,31", (byte) 106);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[31] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,32", (byte) 93);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[32] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,33", (byte) 82);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[33] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,34", (byte) 99);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[34] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,35", (byte) 70);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[35] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,36", (byte) 88);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[36] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,37", (byte) 88);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[37] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,38", (byte) 98);
                if (var2 != null) {
                  ReportRulesAndMenuArtworkState.field_r[38] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_NAMES,39", (byte) 82);
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_r[39] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,0", (byte) 125);
                if (var2 != null) {
                  MoveDefinition.field_d[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,1", (byte) 119);
                if (var2 != null) {
                  MoveDefinition.field_d[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,2", (byte) 115);
                if (null != var2) {
                  MoveDefinition.field_d[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,3", (byte) 80);
                if (null != var2) {
                  MoveDefinition.field_d[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,4", (byte) 109);
                if (var2 != null) {
                  MoveDefinition.field_d[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,5", (byte) 100);
                if (null != var2) {
                  MoveDefinition.field_d[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,6", (byte) 84);
                if (var2 != null) {
                  MoveDefinition.field_d[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,7", (byte) 80);
                if (var2 != null) {
                  MoveDefinition.field_d[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,8", (byte) 110);
                if (var2 != null) {
                  MoveDefinition.field_d[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,9", (byte) 72);
                if (var2 != null) {
                  MoveDefinition.field_d[9] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,10", (byte) 86);
                if (null != var2) {
                  MoveDefinition.field_d[10] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,11", (byte) 85);
                if (null != var2) {
                  MoveDefinition.field_d[11] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,12", (byte) 82);
                if (var2 != null) {
                  MoveDefinition.field_d[12] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,13", (byte) 84);
                if (null != var2) {
                  MoveDefinition.field_d[13] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,14", (byte) 121);
                if (var2 != null) {
                  MoveDefinition.field_d[14] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,15", (byte) 118);
                if (null != var2) {
                  MoveDefinition.field_d[15] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,16", (byte) 98);
                if (null != var2) {
                  MoveDefinition.field_d[16] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,17", (byte) 74);
                if (var2 != null) {
                  MoveDefinition.field_d[17] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,18", (byte) 106);
                if (var2 != null) {
                  MoveDefinition.field_d[18] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,19", (byte) 74);
                if (null != var2) {
                  MoveDefinition.field_d[19] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,20", (byte) 88);
                if (var2 != null) {
                  MoveDefinition.field_d[20] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,21", (byte) 107);
                if (var2 != null) {
                  MoveDefinition.field_d[21] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,22", (byte) 124);
                if (var2 != null) {
                  MoveDefinition.field_d[22] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,23", (byte) 126);
                if (var2 != null) {
                  MoveDefinition.field_d[23] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,24", (byte) 103);
                if (var2 != null) {
                  MoveDefinition.field_d[24] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,25", (byte) 90);
                if (var2 != null) {
                  MoveDefinition.field_d[25] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,26", (byte) 113);
                if (var2 != null) {
                  MoveDefinition.field_d[26] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,27", (byte) 84);
                if (var2 != null) {
                  MoveDefinition.field_d[27] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,28", (byte) 90);
                if (var2 != null) {
                  MoveDefinition.field_d[28] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,29", (byte) 75);
                if (var2 != null) {
                  MoveDefinition.field_d[29] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,30", (byte) 126);
                if (null != var2) {
                  MoveDefinition.field_d[30] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,31", (byte) 79);
                if (null != var2) {
                  MoveDefinition.field_d[31] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,32", (byte) 101);
                if (null != var2) {
                  MoveDefinition.field_d[32] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,33", (byte) 85);
                if (null != var2) {
                  MoveDefinition.field_d[33] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,34", (byte) 106);
                if (var2 != null) {
                  MoveDefinition.field_d[34] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,35", (byte) 109);
                if (null != var2) {
                  MoveDefinition.field_d[35] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,36", (byte) 104);
                if (null != var2) {
                  MoveDefinition.field_d[36] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,37", (byte) 76);
                if (null != var2) {
                  MoveDefinition.field_d[37] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,38", (byte) 98);
                if (var2 != null) {
                  MoveDefinition.field_d[38] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TILE_DESCS,39", (byte) 79);
                if (null != var2) {
                  MoveDefinition.field_d[39] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_CLICK_TO_CONTINUE", (byte) 101);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_WELCOME_HELP", (byte) 95);
                if (null != var2) {
                  GameMenuScreen.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_FRIDGE_WELCOME", (byte) 90);
                if (var2 != null) {
                  LineNoiseOperator.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_OBJECTS_HELP", (byte) 74);
                if (null != var2) {
                  BoardChange.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_SHOPPING_LIST", (byte) 71);
                if (null != var2) {
                  PasswordValidator.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_SHOPPING_BAG", (byte) 88);
                if (null != var2) {
                  WeaveOperator.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_MAGNIFIER", (byte) 80);
                if (var2 != null) {
                  WeaveOperator.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_BIN", (byte) 126);
                if (null != var2) {
                  WidgetTheme.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_FREEZER", (byte) 114);
                if (var2 != null) {
                  MatchStatisticsAccumulator.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_ARENA", (byte) 86);
                if (var2 != null) {
                  TeleportSpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_FOOD_HELP", (byte) 93);
                if (null != var2) {
                  AttackUpAllAnimation.field_w = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_FOOD_START", (byte) 79);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_FOOD_DECOMPOSE", (byte) 118);
                if (var2 != null) {
                  QuickChatAndRetryState.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_FIRST_CREATURE", (byte) 81);
                if (var2 != null) {
                  WhirlpoolDigest.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_SHOPPING_HELP", (byte) 98);
                if (var2 != null) {
                  FullHealAnimation.field_w = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_FILL_SHOPPING_BAG", (byte) 114);
                if (var2 != null) {
                  MusicPatchEnvelope.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_OPEN_BAG", (byte) 108);
                if (null != var2) {
                  ConsumeCreatureRemainsEffect.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_OPEN_BAG2", (byte) 109);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_CLOSE_BAG", (byte) 120);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_EAT_HELP", (byte) 109);
                if (var2 != null) {
                  PizzaArenaTheme.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_EAT_FOOD", (byte) 70);
                if (var2 != null) {
                  FridgeFoodInstructionText.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_DROP_FOOD", (byte) 116);
                if (null != var2) {
                  HomingMissileSpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_FREEZER_HELP", (byte) 82);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_OPEN_FREEZER", (byte) 79);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_CLOSE_FREEZER", (byte) 91);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_ENTER_ARENA", (byte) 92);
                if (null != var2) {
                  FoodItemPacketAndAudioSupport.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_CREATUREVIEWER_HELP", (byte) 72);
                if (var2 != null) {
                  AdvanceTimedTileStage.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_OPEN_CREATUREVIEWER", (byte) 109);
                if (null != var2) {
                  MoveInfoPanel.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_EQUIP_ACTION", (byte) 71);
                if (null != var2) {
                  CachedArchiveSource.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_CONFIRM_ACTIONS", (byte) 120);
                if (null != var2) {
                  FridgePlayerProfile.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_ARENA_HELP", (byte) 123);
                if (null != var2) {
                  LeaderboardAndTutorialState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_ARENA_WELCOME", (byte) 112);
                if (var2 != null) {
                  DamagePopupAnimation.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_TEAM_SELECT", (byte) 111);
                if (null != var2) {
                  EmailFormatValidator.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_ARENA_BASICS_HELP", (byte) 118);
                if (var2 != null) {
                  RadialSelectorPainter.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_CAMERA", (byte) 75);
                if (null != var2) {
                  StampedeSpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_SELECT_CREATURE", (byte) 84);
                if (var2 != null) {
                  FlySpecial.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_ARENA_COMBAT_HELP", (byte) 126);
                if (null != var2) {
                  FoodBasketIconWidget.field_xb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_ACTIONS", (byte) 77);
                if (null != var2) {
                  CreaturePoseInterpolator.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_MOVEMENT", (byte) 119);
                if (null != var2) {
                  AccountNameValidation.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_SIMULTANEOUS_TURNS", (byte) 90);
                if (var2 != null) {
                  WhirlpoolDigest.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_HIT_OK", (byte) 112);
                if (null != var2) {
                  CreatureActionPanelState.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_ATTACKS", (byte) 98);
                if (var2 != null) {
                  FridgeFoodListTile.field_zb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_KILL_EM_ALL", (byte) 103);
                if (var2 != null) {
                  MartyrAnimation.field_v = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_ARENA_OBJECTS_HELP", (byte) 105);
                if (null != var2) {
                  FishRainSpecial.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_POWERUPS", (byte) 112);
                if (null != var2) {
                  AttackUpAllEvent.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_PITS", (byte) 109);
                if (var2 != null) {
                  PitHazardTutorialState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_BLOCKS", (byte) 111);
                if (null != var2) {
                  QuickChatLobbyMessages.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_WIN_HELP", (byte) 104);
                if (var2 != null) {
                  FoodCategoryAndSoundBarAssets.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_WINSCREEN", (byte) 91);
                if (null != var2) {
                  BananarangEvent.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_SHOP_HELP", (byte) 107);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_ENTER_SHOP", (byte) 77);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_SHOP_WELCOME", (byte) 96);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_CATEGORY_TABS", (byte) 106);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_ADD_TO_BASKET", (byte) 70);
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("TUT_BUY", (byte) 84);
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("DAMAGE_LABEL", (byte) 117);
                if (var2 != null) {
                  DamageAmountLabelState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("STATUS_EFFECT_LABEL", (byte) 123);
                if (var2 != null) {
                  ModalDialog.field_D = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,0", (byte) 122);
                if (null != var2) {
                  BoardChange.field_k[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,1", (byte) 84);
                if (var2 != null) {
                  BoardChange.field_k[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,2", (byte) 95);
                if (var2 != null) {
                  BoardChange.field_k[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,3", (byte) 96);
                if (var2 != null) {
                  BoardChange.field_k[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,4", (byte) 116);
                if (null != var2) {
                  BoardChange.field_k[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,5", (byte) 70);
                if (null != var2) {
                  BoardChange.field_k[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,6", (byte) 74);
                if (var2 != null) {
                  BoardChange.field_k[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,7", (byte) 117);
                if (null != var2) {
                  BoardChange.field_k[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,8", (byte) 104);
                if (var2 != null) {
                  BoardChange.field_k[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,9", (byte) 89);
                if (var2 != null) {
                  BoardChange.field_k[9] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,10", (byte) 89);
                if (null != var2) {
                  BoardChange.field_k[10] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,11", (byte) 121);
                if (var2 != null) {
                  BoardChange.field_k[11] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,12", (byte) 71);
                if (null != var2) {
                  BoardChange.field_k[12] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,13", (byte) 97);
                if (var2 != null) {
                  BoardChange.field_k[13] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,14", (byte) 107);
                if (var2 != null) {
                  BoardChange.field_k[14] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,15", (byte) 104);
                if (null != var2) {
                  BoardChange.field_k[15] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,16", (byte) 89);
                if (null != var2) {
                  BoardChange.field_k[16] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,17", (byte) 107);
                if (var2 != null) {
                  BoardChange.field_k[17] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,18", (byte) 80);
                if (null != var2) {
                  BoardChange.field_k[18] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,19", (byte) 114);
                if (null != var2) {
                  BoardChange.field_k[19] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,20", (byte) 112);
                if (null != var2) {
                  BoardChange.field_k[20] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,21", (byte) 110);
                if (var2 != null) {
                  BoardChange.field_k[21] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,22", (byte) 91);
                if (null != var2) {
                  BoardChange.field_k[22] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,23", (byte) 94);
                if (var2 != null) {
                  BoardChange.field_k[23] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,24", (byte) 116);
                if (null != var2) {
                  BoardChange.field_k[24] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,25", (byte) 99);
                if (null != var2) {
                  BoardChange.field_k[25] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,26", (byte) 76);
                if (null != var2) {
                  BoardChange.field_k[26] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,27", (byte) 113);
                if (var2 != null) {
                  BoardChange.field_k[27] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,28", (byte) 73);
                if (var2 != null) {
                  BoardChange.field_k[28] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,29", (byte) 81);
                if (null != var2) {
                  BoardChange.field_k[29] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrases,30", (byte) 110);
                if (null != var2) {
                  BoardChange.field_k[30] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,0", (byte) 81);
                if (null != var2) {
                  LobbyConnectionMessages.field_o[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,1", (byte) 84);
                if (null != var2) {
                  LobbyConnectionMessages.field_o[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,2", (byte) 89);
                if (var2 != null) {
                  LobbyConnectionMessages.field_o[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,3", (byte) 101);
                if (null != var2) {
                  LobbyConnectionMessages.field_o[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,4", (byte) 106);
                if (var2 != null) {
                  LobbyConnectionMessages.field_o[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,5", (byte) 125);
                if (var2 != null) {
                  LobbyConnectionMessages.field_o[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,6", (byte) 108);
                if (null != var2) {
                  LobbyConnectionMessages.field_o[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,7", (byte) 85);
                if (null != var2) {
                  LobbyConnectionMessages.field_o[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,8", (byte) 119);
                if (var2 != null) {
                  LobbyConnectionMessages.field_o[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,9", (byte) 93);
                if (var2 != null) {
                  LobbyConnectionMessages.field_o[9] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,10", (byte) 73);
                if (var2 != null) {
                  LobbyConnectionMessages.field_o[10] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,11", (byte) 73);
                if (var2 != null) {
                  LobbyConnectionMessages.field_o[11] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,12", (byte) 115);
                if (var2 != null) {
                  LobbyConnectionMessages.field_o[12] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,13", (byte) 102);
                if (null != var2) {
                  LobbyConnectionMessages.field_o[13] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,14", (byte) 111);
                if (null != var2) {
                  LobbyConnectionMessages.field_o[14] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,15", (byte) 113);
                if (null != var2) {
                  LobbyConnectionMessages.field_o[15] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,16", (byte) 124);
                if (null != var2) {
                  LobbyConnectionMessages.field_o[16] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("game_finale_reward_names,17", (byte) 89);
                if (var2 != null) {
                  LobbyConnectionMessages.field_o[17] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("no_rewards", (byte) 85);
                if (null != var2) {
                  PendingFoodItemCount.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = BuffVendorAnimation.readNamedClientTextResource("loading_phrase_failed", (byte) 96);
                if (var2 != null) {
                  PizzaArenaTheme.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                IsaacRandom.field_g = null;
            }
            void run() {
                var3 = BachelorFridge.field_y;
                try {
                  loadAchievementsInstructionsAndTurnLabels();
                  if (finished) return;
                  loadBattlePhasesMovesAndStatusEffects();
                  if (finished) return;
                  loadTileDescriptionsTutorialAndRewards();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_2085_0 = (RuntimeException) (var2_ref);
                  stackIn_2085_1 = new StringBuilder().append("aha.N(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2086_2 = "null";
                  } else {
                    stackIn_2086_2 = "{...}";
                  }
                  throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_2085_0), ((StringBuilder) (Object) stackIn_2085_1).append(stackIn_2086_2).append(')').toString());
                }
                if (GameAppletShell.field_a != 0) {
                  var3++;
                  BachelorFridge.field_y = var3;
                }
            }
        }
        GameTextLoader decompiledBody = new GameTextLoader(param0, param1);
        decompiledBody.run();
    }

    final void setHotspotTooltip(int param0, int param1, String param2) {
        String[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        var6 = BachelorFridge.field_y;
        try {
          if (param0 != 1) {
            field_D = (BinaryBitmapFont) null;
          }
          if (this.field_I == null ||
            param1 >= this.field_I.length) {
            var4 = new String[param1 + 1];
            if (this.field_I != null) {
              var5 = 0;
              while (var5 < this.field_I.length) {
                var4[var5] = this.field_I[var5];
                var5++;
                if (var6 != 0) {
                  return;
                }
              }
            }
            this.field_I = var4;
          }
          this.field_I[param1] = param2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_21_0 = var4_ref;
          stackIn_21_1 = new StringBuilder().append("aha.Q(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final void setTextBounds(int param0, int param1, int param2, byte param3) {
        try {
          this.setBounds(param2, ((WidgetMetrics) ((Object) this.renderer)).getPreferredHeight((UiWidget) (this), false), (byte) 59, param1, param0);
          if (param3 != -50) {
            this.draw((byte) 33, 18, 3, 92);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "aha.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    boolean acquireFocus(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -78) {
            field_F = (UiComponent) null;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("aha.W(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    private final TextLinkRegion findHotspotAt(int param0, int param1, int param2) {
        TextLinkRegion var4 = null;
        RuntimeException var4_ref = null;
        TextLinkRegion var5 = null;
        int var6 = 0;
        TextLinkRegion stackIn_22_0 = null;
        TextLinkRegion stackIn_25_0 = null;
        Object stackIn_27_0 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = BachelorFridge.field_y;
        try {
          if (param1 != 35) {
            this.updateMouseOver(54, 48, (UiWidget) null, 89);
          }
          var4 = (TextLinkRegion) (this.field_G.beginForward((byte) 90));
          scanLoop1: while (null != var4) {
            var5 = var4;
            while (true) {
              if (null != var5) {
                stackIn_25_0 = var5;
                if (var6 == 0) {
                  if (stackIn_25_0.field_f <= param2 &&
                    param0 >= var5.field_h &&
                    (var5.field_k + var5.field_f) > param2 &&
                    param0 <= (var5.field_h + var5.field_j)) {
                    stackIn_22_0 = var4;
                    return stackIn_22_0;
                  }
                  var5 = var5.field_i;
                  continue;
                }
              } else {
                stackIn_25_0 = (TextLinkRegion) (this.field_G.nextForward(0));
              }
              break;
            }
            var4 = stackIn_25_0;
            if (var6 == 0) {
              continue scanLoop1;
            }
            break;
          }
          stackIn_27_0 = null;
          return (TextLinkRegion) (stackIn_27_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var4_ref), "aha.C(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void rebuildHotspotBounds(int param0) {
        int stackIn_3_0 = 0;
        int stackIn_3_1 = 0;
        int stackIn_12_0 = 0;
        int stackIn_20_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        WidgetMetrics var3 = null;
        TextLayout var4 = null;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        Object var10 = null;
        int var11 = 0;
        TextLineMetrics var12 = null;
        int var13 = 0;
        int var14 = 0;
        TextLinkRegion var15 = null;
        int var16 = 0;
        int var7Lifetime1;
        var16 = BachelorFridge.field_y;
        try {
          this.field_G = new IntrusiveDeque();
          var2_int = 0;
          var3 = (WidgetMetrics) ((Object) this.renderer);
          var4 = var3.getTextLayout((UiWidget) (this), false);
          scanLoop1: while (true) {
            var5 = this.text.indexOf("<hotspot=", var2_int);
            stackIn_3_0 = -1;
            stackIn_3_1 = var5;
            scanLoop2: while (stackIn_3_0 != stackIn_3_1 ||
              var16 != 0) {
              var7 = this.text.indexOf(">", var5);
              var6 = this.text.substring(9 + var5, var7);
              var7Lifetime1 = Integer.parseInt(var6);
              var2_int = this.text.indexOf("</hotspot>", var5);
              var8 = var4.getLineIndexForTextOffset(101, var5);
              var9 = var4.getLineIndexForTextOffset(param0 ^ 21703, var2_int);
              var10 = null;
              var11 = var8;
              while (var11 <= var9) {
                var12 = var4.field_a[var11];
                stackIn_3_0 = var11;
                stackIn_3_1 = var8;
                if (var16 != 0) {
                  continue scanLoop2;
                }
                if (stackIn_3_0 != stackIn_3_1) {
                  stackIn_12_0 = var12.field_a[0];
                } else {
                  stackIn_12_0 = var4.getXForTextOffset(var5, (byte) -99);
                }
                var13 = stackIn_12_0;
                if (var9 == var11) {
                  stackIn_20_0 = var4.getXForTextOffset(var2_int, (byte) -99);
                } else {
                  if (var12 != null) {
                    stackIn_20_0 = var12.field_a[-1 + var12.field_a.length];
                  } else {
                    stackIn_20_0 = 0;
                  }
                }
                var14 = stackIn_20_0;
                var15 = new TextLinkRegion(var7Lifetime1, var13, var12.field_c, -var13 + var14, Math.max(var3.getFontLineHeight(-30983), var12.field_d - var12.field_c));
                if (null != var10) {
                  ((TextLinkRegion) (var10)).field_i = var15;
                }
                var10 = var15;
                this.field_G.addLast(var15, true);
                var11++;
              }
              if (var16 == 0) {
                continue scanLoop1;
              }
              break;
            }
            break;
          }
          if (param0 != 21646) {
            field_D = (BinaryBitmapFont) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "aha.F(" + param0 + ')');
        }
    }

    void updateMouseOver(int param0, int param1, UiWidget param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        try {
          super.updateMouseOver(param0, param1, param2, param3);
          this.field_E = null;
          if (this.mouseOver) {
            var5_int = -this.x + (-param0 + CreatureProfileDialog.field_p);
            var6 = -this.y - param1 + PointerYAndBoardTileState.field_m;
            this.field_E = this.findHotspotAt(var6, param3 ^ 55, var5_int);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("aha.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    void draw(byte param0, int param1, int param2, int param3) {
        RuntimeException runtimeException = null;
        int var5_int = 0;
        WidgetMetrics var6 = null;
        TextLinkRegion var7 = null;
        RuntimeException decompiledCaughtException = null;
        int var8 = 0;
        int var9 = 0;
        try {
          super.draw((byte) 89, param1, param2, param3);
          if (param2 != 0) {
            return;
          }
          var5_int = -110 % ((-20 - param0) / 54);
          var6 = (WidgetMetrics) ((Object) this.renderer);
          var7 = this.field_E;
          if (var7 != null) {
            var8 = var6.getTextOriginX(param3, 0, (UiWidget) (this));
            var9 = var6.getTextOriginY((UiWidget) (this), param1, (byte) -54);
            do {
              HorizontalGradientOperator.drawClippedDottedRectangle(var7.field_k + 2, -2 + var9 + var7.field_h, var7.field_j + 2, var8 + var7.field_f - 2, false);
              var7 = var7.field_i;
            } while (null != var7);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "aha.K(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    String getTooltip(byte param0) {
        RuntimeException var2 = null;
        Object stackIn_7_0 = null;
        String stackIn_10_0 = null;
        Object stackIn_15_0 = null;
        String stackIn_17_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != this.field_E &&
            this.field_I != null) {
            if (param0 != 16) {
              stackIn_10_0 = (String) null;
              return stackIn_10_0;
            }
            if (this.field_E.field_g >= this.field_I.length) {
              stackIn_15_0 = null;
              return (String) (stackIn_15_0);
            }
            stackIn_17_0 = this.field_I[this.field_E.field_g];
            return stackIn_17_0;
          }
          stackIn_7_0 = null;
          return (String) (stackIn_7_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "aha.U(" + param0 + ')');
        }
    }

    public static void clearLinkWidgetSharedAssets(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_A = (int[][]) null;
          field_H = null;
          if (!param0) {
            LinkTextWidget.loadGameInterfaceText((byte) 76, (ResourceArchive) null);
          }
          field_F = null;
          field_D = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "aha.G(" + param0 + ')');
        }
    }

    static {
        field_A = new int[][]{new int[]{7209476, 13763592}, new int[]{10679955, 4055617}, new int[]{9847300, 13212502}};
        field_H = "The game options are not all set.";
    }
}
