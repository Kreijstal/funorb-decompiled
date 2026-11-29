/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DropTargetWidgetContainer extends SingleChildWidgetContainer {
    static int field_G;
    static int field_F;

    final static void replaceLoginPanel(String param0, int param1, String param2) {
        RuntimeException var3 = null;
        String var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (IntrusiveNode.field_c != null) {
            IntrusiveNode.field_c.closeDialog(77);
          }
          MidiPcmStream.field_O = new LoginPanel(param2, param0, false, true, true);
          LabeledWidgetContainer.field_K.replaceContent(0, MidiPcmStream.field_O);
          if (param1 < -27) {
            return;
          }
          var4 = (String) null;
          DropTargetWidgetContainer.replaceLoginPanel((String) null, -113, (String) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("wk.S(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static AccountServiceResult createAccountSuggestionsResult(String[] args, int param1) {
        AccountServiceResult var2 = null;
        RuntimeException var2_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new AccountServiceResult(false);
          if (param1 != -1) {
            DropTargetWidgetContainer.drawCharacterPreviewPair(false);
          }
          var2.suggestions = args;
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("wk.P(");
          if (args == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final void pointerReleased(int param0, byte param1, UiComponent param2, int param3, int param4, int param5) {
        DraggableWidgetContainer var9 = null;
        try {
          int var8 = 16 / ((param1 + 29) / 39);
          super.pointerReleased(param0, (byte) -124, param2, param3, param4, param5);
          var9 = SocketConnector.field_b;
          if (var9 != null &&
            this.containsPointer(param5, param4, param0, -29991, param3)) {
            if (this.field_k instanceof WidgetDropListener) {
              ((WidgetDropListener) (this.field_k)).widgetDropped(var9, this, false);
              SocketConnector.field_b = null;
              return;
            }
            if (!(var9.field_k instanceof WidgetDropListener)) {
              return;
            }
            ((WidgetDropListener) (var9.field_k)).widgetDropped(var9, this, false);
            SocketConnector.field_b = null;
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "wk.Q(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static void drawCharacterPreviewPair(boolean param0) {
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        Sprite var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        String[] var11 = null;
        int var12 = 0;
        Sprite var13 = null;
        Sprite var14 = null;
        Sprite var15 = null;
        Sprite var16 = null;
        Sprite var7Lifetime1;
        Sprite var7Lifetime2;
        Sprite var7Lifetime3;
        Sprite var7Lifetime4;
        Sprite var7Lifetime5;
        Sprite var15Lifetime1;
        Sprite var15Lifetime2;
        int var1_intLifetime1;
        int var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          var6 = 8;
          if (null == AchievementStateRequest.field_l) {
            AchievementStateRequest.field_l = new int[2];
            var3 = SoundEffectPlayback.nextGameRandomInt((byte) 57, 3);
            var4 = SoundEffectPlayback.nextGameRandomInt((byte) 57, 2);
            var8 = -1;
            AchievementStateRequest.field_l[0] = var3;
            for (var9 = 0; var9 < 3; var9++) {
              if (~var3 != ~var9) {
                var8++;
              }
              if (var8 != var4) {
                continue;
              }
              var4 = var9;
              break;
            }
            AchievementStateRequest.field_l[1] = var4;
          }
          stackIn_14_0 = (null != CommonInterfaceAssets.field_d) ? 0 : 1;
          var8Lifetime1 = stackIn_14_0;
          if (var8Lifetime1 == 0) {
            var12 = 0;
            var9Lifetime1 = var12;
            while (CommonInterfaceAssets.field_d.length > var12) {
              if (CommonInterfaceAssets.field_d[var12] == null) {
                var8Lifetime1 = 1;
              }
              var12++;
            }
          }
          if (var8Lifetime1 != 0) {
            SoundEffectPlayback.buildCharacterPreviewGlowSprites((byte) -99, var6);
          }
          var3Lifetime1 = AchievementStateRequest.field_l[0];
          var13 = CommonInterfaceAssets.field_d[var3Lifetime1];
          var15 = var13;
          var7 = var15;
          var15Lifetime1 = var13;
          var7Lifetime1 = var15Lifetime1;
          var7Lifetime2 = var13;
          var5 = AccountRegistrationPanel.field_M[var3Lifetime1][0][2];
          var2 = AccountRegistrationPanel.field_M[var3Lifetime1][0][1];
          var1_int = AccountRegistrationPanel.field_M[var3Lifetime1][0][0];
          if (var5 < 0) {
            TowerAndMenuAssets.field_g.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            var13.drawFlippedHorizontal(0, 0);
            SectorCacheStore.field_f.bindAsTarget(117);
            var7Lifetime2 = TowerAndMenuAssets.field_g;
          }
          var7Lifetime2.drawAdditiveWithIntensity(var1_int - var6, -var6 + var2, 256);
          var14 = AsyncUrlDownload.field_m[1 + var3Lifetime1];
          var7Lifetime3 = var14;
          if (var5 >= 0) {
            var14.drawTransparent(var1_int, var2);
          } else {
            var14.drawFlippedHorizontal(var1_int, var2);
          }
          var4Lifetime1 = AchievementStateRequest.field_l[1];
          var2Lifetime1 = AccountRegistrationPanel.field_M[var4Lifetime1][1][1];
          var1_intLifetime1 = AccountRegistrationPanel.field_M[var4Lifetime1][1][0];
          var15Lifetime2 = CommonInterfaceAssets.field_d[var4Lifetime1];
          var7Lifetime4 = var15Lifetime2;
          var5Lifetime1 = AccountRegistrationPanel.field_M[var4Lifetime1][1][2];
          if (var5Lifetime1 < 0) {
            TowerAndMenuAssets.field_g.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            var15Lifetime2.drawFlippedHorizontal(0, 0);
            SectorCacheStore.field_f.bindAsTarget(126);
            var7Lifetime4 = TowerAndMenuAssets.field_g;
          }
          var7Lifetime4.drawAdditiveWithIntensity(-var6 + var1_intLifetime1, -var6 + var2Lifetime1, 256);
          var16 = AsyncUrlDownload.field_m[var4Lifetime1 + 1];
          var7Lifetime5 = var16;
          if (!param0) {
            var11 = (String[]) null;
            DropTargetWidgetContainer.createAccountSuggestionsResult((String[]) null, -30);
          }
          if (var5Lifetime1 >= 0) {
            var16.drawTransparent(var1_intLifetime1, var2Lifetime1);
          } else {
            var16.drawFlippedHorizontal(var1_intLifetime1, var2Lifetime1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "wk.R(" + param0 + ')');
        }
    }

    private DropTargetWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5, UiComponent param6) {
        super(param0, param1, param2, param3, param4, param5);
        try {
          this.field_A = param6;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "wk.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_F = 0;
    }
}
