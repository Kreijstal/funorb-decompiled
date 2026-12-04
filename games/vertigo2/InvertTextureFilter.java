/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InvertTextureFilter extends TextureOperator {
    static String field_z;
    static long field_y;
    static int field_B;

    public InvertTextureFilter() {
        super(1, false);
    }

    final static void initializeLobbyCollections(UiPanel param0, int param1, int param2, int param3, UiPanel param4, byte[] param5, UiPanel param6, int param7, int param8, int param9) {
        int var11 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var10_int = 0;
        RuntimeException var10 = null;
        int var12 = 0;
        var12 = Vertigo2.field_L ? 1 : 0;
        try {
          FullscreenStatusDialog.field_Z = param1;
          ArchiveSourceManager.field_c = param5;
          RadialSelectorWidget.field_N = -1L;
          BrickPatternTextureFilter.field_A = param5.length;
          BezierTexturePrimitive.field_j = null;
          WeightedCacheEntry.field_w = new byte[(FullscreenStatusDialog.field_Z + 7) / 8];
          EmailLocalPartValidation.field_q = false;
          MultiplayerRejectionOverlayState.field_d = null;
          var10_int = 0;
          for (var11 = 0; ArchiveSourceManager.field_c.length > var11; var11++) {
            var10_int = var10_int + (255 & ArchiveSourceManager.field_c[var11]);
          }
          if (param8 <= 34) {
            field_z = (String) null;
          }
          var10_int = (var10_int + 7) / 8;
          SharedPanelAndClientSettingsResources.field_a = new byte[var10_int];
          if (null == param6.field_M) {
            param6.field_M = new IntrusiveDeque();
          }
          AccountRegistrationPanel.field_J = param6.field_M;
          AccountRegistrationPanel.field_J.clear(0);
          GameShell.field_l = new SecondaryNodeHashTable(param7);
          ValidatedTextField.field_Q = 0;
          SpriteTextureMeshRenderer.field_a = -1;
          ColorImageRowCache.field_j = 0;
          EmailLocalPartValidation.field_w = -1;
          if (param4.field_M == null) {
            param4.field_M = new IntrusiveDeque();
          }
          CachedMaterialTextureSource.field_p = param4.field_M;
          CachedMaterialTextureSource.field_p.clear(0);
          LobbyConnectionState.field_b = new SecondaryNodeHashTable(param3);
          if (null == param0.field_M) {
            param0.field_M = new IntrusiveDeque();
          }
          ContextMenuWidget.field_Rb = param0.field_M;
          ContextMenuWidget.field_Rb.clear(0);
          ToggleButton.field_I = new SecondaryNodeHashTable(param9);
          ConstantMonochromeTextureFilter.field_D = param2;
          Archive.field_h = 0L;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_17_0 = var10;
          stackIn_17_1 = new StringBuilder().append("so.A(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param5 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param6 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int var5 = 0;
        int var6 = Vertigo2.field_L ? 1 : 0;
        int[] var7 = this.field_x.getMonochromeRow(param0, (byte) -113);
        int[] var3 = var7;
        if (!this.field_x.field_i) {
          if (param1 >= 91) {
            return var3;
          }
          return (int[]) null;
        }
        int[] var4 = this.getInputMonochromeRow(0, -1, param0);
        for (var5 = 0; StripedProgressWidget.field_M > var5; var5++) {
          var7[var5] = -var4[var5] + 4096;
        }
        if (param1 >= 91) {
          return var3;
        }
        return (int[]) null;
    }

    public static void resetStaticState(int param0) {
        if (param0 != -13533) {
          field_y = 22L;
          field_z = null;
          return;
        }
        field_z = null;
    }

    final void decodeTextureParameter(byte param0, int param1, PacketBuffer param2) {
        RuntimeException var4 = null;
        UiPanel var5 = null;
        boolean stackIn_5_1 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (0 == param1) {
            stackIn_5_1 = (param2.readUnsignedByte(param0 ^ -101) == 1);
            this.field_o = stackIn_5_1;
          }
          if (param0 == 110) {
            return;
          }
          var5 = (UiPanel) null;
          InvertTextureFilter.initializeLobbyCollections((UiPanel) null, 27, 57, 9, (UiPanel) null, (byte[]) null, (UiPanel) null, 16, -49, -71);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("so.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final int[][] getColorRow(int param0, int param1) {
        int var11 = 0;
        int[][] var3;
        int[] var8;
        int[] var9;
        int[] var10;
        int var12;
        int[][] var13;
        int[][] var15;
        int[][] var20;
        int[][] var28;
        int[] var29;
        int[] var30;
        int[] var31;
        var12 = Vertigo2.field_L ? 1 : 0;
        var20 = this.field_v.getColorRow(param1, -2);
        var15 = var20;
        var13 = var15;
        var3 = var13;
        if (this.field_v.field_c) {
          var28 = this.getInputColorRow(0, 3, param1);
          var29 = var28[0];
          var30 = var28[1];
          var31 = var28[2];
          var8 = var20[0];
          var9 = var20[1];
          var10 = var20[2];
          for (var11 = 0; StripedProgressWidget.field_M > var11; var11++) {
            var8[var11] = -var29[var11] + 4096;
            var9[var11] = -var30[var11] + 4096;
            var10[var11] = 4096 - var31[var11];
          }
        }
        if (param0 == -3780) {
          return var3;
        }
        field_y = 66L;
        return var3;
    }

    static {
        field_z = "Play free version";
        field_B = 0;
    }
}
