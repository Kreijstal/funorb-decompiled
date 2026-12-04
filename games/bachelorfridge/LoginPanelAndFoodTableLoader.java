/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPanelAndFoodTableLoader extends LobbySpectateAndArchiveState {
    static int field_l;

    final static int integerPower(int param0, int param1, byte param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_8_0 = 0;
        int stackIn_10_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var5 = BachelorFridge.field_y;
        try {
          var3_int = 1;
          while (1 < param1) {
            if ((1 & param1) != 0) {
              var3_int = var3_int * param0;
            }
            param1 = param1 >> 1;
            param0 = param0 * param0;
          }
          if (1 == param1) {
            stackIn_8_0 = var3_int * param0;
            return stackIn_8_0;
          }
          var4 = 50 / ((-46 - param2) / 52);
          stackIn_10_0 = var3_int;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "sp.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static int pollAccountIdentifierValidation(AccountRequestField param0, boolean param1, AccountRequestField param2) {
        RuntimeException var3 = null;
        String var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            LoginPanelAndFoodTableLoader.openStandardLoginPanel(-122);
          }
          var4 = (String) null;
          stackIn_3_0 = DamageEffect.pollAccountServiceRequest(-15, 0, 0, param0, (String) null, false, param2);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("sp.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void openStandardLoginPanel(int param0) {
        if (param0 != 1) {
          field_l = -10;
        }
        if (!CreaturePartTransform.field_i) {
          throw new IllegalStateException();
        }
        if (AccountDialogAndTextJoinState.field_b != null) {
          AccountDialogAndTextJoinState.field_b.closeDialog(-96);
        }
        String var1 = ClientModeAndKeyboardState.getLoginNamePrefill(97);
        FridgeScreen.field_e = new LoginPanel(var1, (String) null, true, false, false);
        DirectionalCreatureSpriteReveal.field_m.showDialog((UiWidget) (ClientSurfaceAndLobbyLabels.field_l), (byte) 82);
        ClientSurfaceAndLobbyLabels.field_l.replaceContent(FridgeScreen.field_e, 33);
        ClientSurfaceAndLobbyLabels.field_l.finishResize(param0 ^ 17311);
    }

    final static void decodeFoodCatalogTable(byte[] param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        AccountRequestField var5 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = BachelorFridge.field_y;
        try {
          TextInputWidget.field_E = CreatureArtworkAndCatalogState.readStringTable(false, new PacketBuffer(param0));
          ArchiveProceduralTextureProvider.field_h = new int[50][13];
          for (var2_int = 1; var2_int < TextInputWidget.field_E.length; var2_int++) {
            for (var3 = 2; 15 > var3; var3++) {
              if (var3 != 3 &&
                var3 != 6 &&
                var3 != 9 &&
                var3 != 12) {
                ArchiveProceduralTextureProvider.field_h[-1 + var2_int][-2 + var3] = ClientSurfaceAndLobbyLabels.lookupCatalogTextIndex(var2_int, 63, var3);
              }
            }
          }
          if (param1 != -7) {
            var5 = (AccountRequestField) null;
            LoginPanelAndFoodTableLoader.pollAccountIdentifierValidation((AccountRequestField) null, false, (AccountRequestField) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_18_0 = var2;
          stackIn_18_1 = new StringBuilder().append("sp.D(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_l = -1;
    }
}
