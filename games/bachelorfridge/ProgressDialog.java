/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressDialog extends ResizableModalDialog {
    private boolean field_X;
    private StripedProgressWidget field_T;
    private String field_V;
    static RasterBuffer field_U;
    private boolean field_W;
    private String field_S;

    ProgressDialog(ModalDialogHost param0, String param1) {
        super(param0, 300, 120);
        int var3_int = 0;
        try {
          this.field_V = param1;
          if (null != this.field_V) {
            var3_int = GameConnectionPhase.field_a.measureWrappedHeight(this.field_V, 260, GameConnectionPhase.field_a.field_u);
            this.setCenteredSize(-93, var3_int + 150, 300);
          }
          this.field_T = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_X = false;
          this.field_T.field_P = true;
          this.field_W = false;
          this.addChild(this.field_T, 25);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hga.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 8405024) {
          field_U = (RasterBuffer) null;
          field_U = null;
          return;
        }
        field_U = null;
    }

    final void freezeNormalProgressAnimation(byte param0) {
        this.field_T.field_P = false;
        if (param0 != 47) {
          ProgressDialog.createFridgeScreen(-84);
          this.field_W = true;
          return;
        }
        this.field_W = true;
    }

    final void setProgress(int param0, boolean param1, float param2, String param3) {
        RuntimeException var5 = null;
        String var6 = null;
        int stackIn_3_0 = 0;
        int stackIn_6_1 = 0;
        boolean stackIn_10_1 = false;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          stackIn_3_0 = (this.field_X) ? 0 : 1;
          if (param1) {
            stackIn_6_1 = 0;
          } else {
            stackIn_6_1 = 1;
          }
          if (stackIn_3_0 != stackIn_6_1) {
            stackIn_10_1 = (param1);
            this.field_X = stackIn_10_1;
            if (!this.field_X) {
              this.field_T.setColours(1705304705, 2113632, 4210752);
              if (this.field_W) {
                this.field_T.field_P = false;
              }
            } else {
              this.field_T.setColours(1705304705, 8405024, 4210752);
              this.field_T.field_P = true;
            }
          }
          this.field_T.field_M = (int)(65536.0f * (param2 / 100.0f));
          this.field_S = param3;
          if (param0 > 18) {
            return;
          }
          var6 = (String) null;
          this.setProgress(-90, false, -1.9980103969573975f, (String) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("hga.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final static void decodeMoveDefinitionCatalog(boolean param0, byte[] param1) {
        int stackIn_7_0 = 0;
        boolean stackIn_8_1 = false;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        String var4 = null;
        String var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        var22 = BachelorFridge.field_y;
        try {
          TextInputWidget.field_E = CreatureArtworkAndCatalogState.readStringTable(false, new PacketBuffer(param1));
          WhirlpoolDigest.field_e = new MoveDefinition[TextInputWidget.field_E.length - 1];
          VerticalGradientOperator.field_m = 0;
          var2_int = 1;
          if (!param0) {
            field_U = (RasterBuffer) null;
          }
          while (TextInputWidget.field_E.length > var2_int) {
            var3 = -1 + var2_int;
            var4 = TextInputWidget.field_E[var2_int][1];
            var5 = TextInputWidget.field_E[var2_int][2];
            var6 = SetTileTerrainEffect.lookupCatalogLabelIndex(80, var2_int);
            var7 = GameStartedAndIgnoreListState.readCatalogIntegerOrMissing(var2_int, 3, -16306);
            var8 = CurvePoint.lookupFoodCatalogColumn16((byte) -38, var2_int);
            var9 = FridgeCreature.readStatModifierIndex(false, var2_int);
            var10 = GameStartedAndIgnoreListState.readCatalogIntegerOrMissing(var2_int, 15, -16306);
            if (1 != var6) {
              if (2 != var6) {
                if (var6 == 4) {
                  var11 = TabbedWidgetContainer.lookupCreatureFamilyId(var2_int, false);
                  var12 = BomberTileDropAnimation.lookupCatalogAbilityIndex(var2_int, (byte) 65);
                  var13 = GameStartedAndIgnoreListState.readCatalogIntegerOrMissing(var2_int, 8, -16306);
                  var14 = GameStartedAndIgnoreListState.readCatalogIntegerOrMissing(var2_int, 9, -16306);
                  var15 = GameStartedAndIgnoreListState.readCatalogIntegerOrMissing(var2_int, 10, -16306);
                  var16 = SmallFoodCategoryIcons.lookupCatalogValueByName(13, 207, var2_int);
                  var8 = CurvePoint.lookupFoodCatalogColumn16((byte) -113, var2_int);
                  ClamsEvent.registerExtendedMoveDefinition(var15, var10, var12, var16, var11, var3, -52, var14, var13, var8, var9, var4, var5);
                } else {
                  if (var6 == 3) {
                    var11 = GameStartedAndIgnoreListState.readCatalogIntegerOrMissing(var2_int, 10, -16306);
                    var12 = BomberTileDropAnimation.lookupCatalogAbilityIndex(var2_int, (byte) -53);
                    IncomingAnimation.registerThirdCategoryMoveDefinition(var9, var3, 12635, var7, var8, var11, var4, var5, var12);
                  }
                }
              } else {
                TileFlameBorderAnimation.registerSimpleMoveDefinition((byte) -120, var9, var10, var8, var4, var5, var7, var3);
              }
            } else {
              var11 = MusicPatch.lookupCatalogEffectIndex((byte) 125, var2_int);
              stackIn_7_0 = var2_int;
              stackIn_8_1 = !(param0);
              var12 = TabbedWidgetContainer.lookupCreatureFamilyId(stackIn_7_0, stackIn_8_1);
              var13 = BomberTileDropAnimation.lookupCatalogAbilityIndex(var2_int, (byte) 64);
              var14 = GameStartedAndIgnoreListState.readCatalogIntegerOrMissing(var2_int, 8, -16306);
              var15 = GameStartedAndIgnoreListState.readCatalogIntegerOrMissing(var2_int, 9, -16306);
              var16 = GameStartedAndIgnoreListState.readCatalogIntegerOrMissing(var2_int, 10, -16306);
              var17 = GameStartedAndIgnoreListState.readCatalogIntegerOrMissing(var2_int, 11, -16306);
              var18 = GameStartedAndIgnoreListState.readCatalogIntegerOrMissing(var2_int, 12, -16306);
              var19 = SmallFoodCategoryIcons.lookupCatalogValueByName(13, 207, var2_int);
              var20 = TileFlameAndSharedArtwork.lookupCatalogNameIndex(-74, var2_int);
              var21 = PasswordValidator.lookupCreatureCatalogColumn19(var2_int, (byte) 83);
              TileOperator.registerTimedMoveDefinition(var7, var4, var16, var15, var5, var19, var10, var13, var20, var21, var14, var12, var6, var8, var11, var9, var17, var3, var18, -4313);
            }
            var2_int++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("hga.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final void drawDialogBackground(int param0, byte param1, int param2) {
        int var4 = 26 % ((param1 + 16) / 56);
        super.drawDialogBackground(param0, (byte) -79, param2);
        GameConnectionPhase.field_a.drawCentred(this.field_S, param2 + (this.width >> 1), param0 + 103, 16777215, -1);
        if (null != this.field_V) {
          SoftwareRasterizer.drawHorizontalLine(param2 + 20, param0 + 120 - 7, 260, 8421504);
          GameConnectionPhase.field_a.drawParagraph(this.field_V, param2 + 20, 120 + param0 + 8, 260, 100, 16777215, -1, 1, 0, GameConnectionPhase.field_a.field_u);
          return;
        }
    }

    final static FridgeScreen createFridgeScreen(int param0) {
        int var1 = -44 % ((param0 + 54) / 61);
        return new FridgeScreen();
    }

    static {
    }
}
