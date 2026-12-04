/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BacteriumFoodContactAnimation extends BacteriumAnimation {
    static Sprite[] field_j;

    public static void releaseStatics(int param0) {
        field_j = null;
        int var1 = 11 % ((param0 - 15) / 60);
    }

    final static void initializeCreatureTable(byte param0, int param1) {
        int var2;
        int var3;
        var3 = BachelorFridge.field_y;
        FridgeCreature.field_q[param1] = new FridgeFoodGroup(param1);
        var2 = 27 % ((-30 - param0) / 46);
        if (param1 == 0) {
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -128, FoodDefinitionTableState.field_h[0]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -124, FoodDefinitionTableState.field_h[1]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -112, FoodDefinitionTableState.field_h[2]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -124, FoodDefinitionTableState.field_h[3]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -110, FoodDefinitionTableState.field_h[4]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -105, FoodDefinitionTableState.field_h[5]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -124, FoodDefinitionTableState.field_h[6]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -107, FoodDefinitionTableState.field_h[7]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -107, FoodDefinitionTableState.field_h[8]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -107, FoodDefinitionTableState.field_h[9]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -94, FoodDefinitionTableState.field_h[10]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -105, FoodDefinitionTableState.field_h[11]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -102, FoodDefinitionTableState.field_h[12]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -109, FoodDefinitionTableState.field_h[13]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -113, FoodDefinitionTableState.field_h[14]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -94, FoodDefinitionTableState.field_h[15]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -106, FoodDefinitionTableState.field_h[16]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -128, FoodDefinitionTableState.field_h[17]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -110, FoodDefinitionTableState.field_h[18]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -106, FoodDefinitionTableState.field_h[19]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -116, FoodDefinitionTableState.field_h[20]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -118, FoodDefinitionTableState.field_h[21]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -94, FoodDefinitionTableState.field_h[22]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -100, FoodDefinitionTableState.field_h[23]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -118, FoodDefinitionTableState.field_h[24]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -97, FoodDefinitionTableState.field_h[25]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -113, FoodDefinitionTableState.field_h[26]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -108, FoodDefinitionTableState.field_h[27]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -113, FoodDefinitionTableState.field_h[28]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -120, FoodDefinitionTableState.field_h[29]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -123, FoodDefinitionTableState.field_h[30]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -99, FoodDefinitionTableState.field_h[31]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -96, FoodDefinitionTableState.field_h[32]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -125, FoodDefinitionTableState.field_h[33]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -126, FoodDefinitionTableState.field_h[34]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -114, FoodDefinitionTableState.field_h[35]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -118, FoodDefinitionTableState.field_h[36]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -118, FoodDefinitionTableState.field_h[37]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -110, FoodDefinitionTableState.field_h[38]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -105, FoodDefinitionTableState.field_h[39]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -121, FoodDefinitionTableState.field_h[40]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -102, FoodDefinitionTableState.field_h[41]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -119, FoodDefinitionTableState.field_h[42]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -120, FoodDefinitionTableState.field_h[43]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -110, FoodDefinitionTableState.field_h[44]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -109, FoodDefinitionTableState.field_h[45]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -101, FoodDefinitionTableState.field_h[46]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -124, FoodDefinitionTableState.field_h[47]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -114, FoodDefinitionTableState.field_h[48]);
          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -123, FoodDefinitionTableState.field_h[49]);
        } else {
          if (1 == param1) {
            FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -116, FoodDefinitionTableState.field_h[16]);
            FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -105, FoodDefinitionTableState.field_h[26]);
            FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -118, FoodDefinitionTableState.field_h[35]);
            FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -95, FoodDefinitionTableState.field_h[39]);
            FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -96, FoodDefinitionTableState.field_h[42]);
            FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -115, FoodDefinitionTableState.field_h[49]);
            FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -114, FoodDefinitionTableState.field_h[47]);
          } else {
            if (param1 == 4) {
              FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -101, FoodDefinitionTableState.field_h[4]);
              FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -126, FoodDefinitionTableState.field_h[6]);
              FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -114, FoodDefinitionTableState.field_h[7]);
              FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -97, FoodDefinitionTableState.field_h[8]);
              FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -96, FoodDefinitionTableState.field_h[11]);
              FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -124, FoodDefinitionTableState.field_h[48]);
            } else {
              if (param1 != 6) {
                if (param1 != 3) {
                  if (param1 != 5) {
                    if (2 == param1) {
                      FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -95, FoodDefinitionTableState.field_h[0]);
                      FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -96, FoodDefinitionTableState.field_h[1]);
                      FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -104, FoodDefinitionTableState.field_h[9]);
                      FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -120, FoodDefinitionTableState.field_h[10]);
                      FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -128, FoodDefinitionTableState.field_h[34]);
                      FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -122, FoodDefinitionTableState.field_h[36]);
                      FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -120, FoodDefinitionTableState.field_h[28]);
                    } else {
                      if (7 != param1) {
                        if (8 == param1) {
                          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -114, FoodDefinitionTableState.field_h[21]);
                          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -124, FoodDefinitionTableState.field_h[31]);
                          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -104, FoodDefinitionTableState.field_h[23]);
                          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -115, FoodDefinitionTableState.field_h[13]);
                          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -115, FoodDefinitionTableState.field_h[27]);
                          FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -122, FoodDefinitionTableState.field_h[41]);
                        }
                      } else {
                        FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -112, FoodDefinitionTableState.field_h[2]);
                        FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -111, FoodDefinitionTableState.field_h[3]);
                        FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -113, FoodDefinitionTableState.field_h[12]);
                        FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -115, FoodDefinitionTableState.field_h[14]);
                        FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -127, FoodDefinitionTableState.field_h[30]);
                        FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -122, FoodDefinitionTableState.field_h[37]);
                        FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -103, FoodDefinitionTableState.field_h[25]);
                      }
                    }
                  } else {
                    FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -111, FoodDefinitionTableState.field_h[5]);
                    FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -111, FoodDefinitionTableState.field_h[22]);
                    FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -105, FoodDefinitionTableState.field_h[24]);
                    FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -110, FoodDefinitionTableState.field_h[33]);
                    FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -114, FoodDefinitionTableState.field_h[40]);
                    FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -103, FoodDefinitionTableState.field_h[46]);
                  }
                } else {
                  FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -102, FoodDefinitionTableState.field_h[15]);
                  FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -122, FoodDefinitionTableState.field_h[17]);
                  FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -110, FoodDefinitionTableState.field_h[32]);
                  FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -105, FoodDefinitionTableState.field_h[44]);
                  FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -122, FoodDefinitionTableState.field_h[43]);
                }
              } else {
                FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -99, FoodDefinitionTableState.field_h[18]);
                FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -104, FoodDefinitionTableState.field_h[19]);
                FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -128, FoodDefinitionTableState.field_h[20]);
                FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -119, FoodDefinitionTableState.field_h[29]);
                FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -115, FoodDefinitionTableState.field_h[38]);
                FridgeCreature.field_q[param1].addCreatureTableEntry((byte) -108, FoodDefinitionTableState.field_h[45]);
              }
            }
          }
        }
    }

    final static Sprite[] buildDecodedRgbSprites(int param0) {
        int var2 = 0;
        byte[] var4 = null;
        int[] var5 = null;
        int var6 = 0;
        int var3 = 0;
        int var7 = BachelorFridge.field_y;
        Sprite[] var1 = new Sprite[LobbyRosterPanel.field_vb];
        int var3Lifetime1;
        for (var2 = 0; var2 < LobbyRosterPanel.field_vb; var2++) {
          var3 = ArrayWidgetContainer.field_A[var2] * InsanoSauceSpecial.field_s[var2];
          var4 = BananarangAnimation.field_P[var2];
          var5 = new int[var3];
          for (var6 = 0; var6 < var3; var6++) {
            var5[var6] = LoginIdentifierType.field_f[MissileLaunchTileReveal.bitwiseAnd(255, (int) var4[var6])];
          }
          var1[var2] = new Sprite(LobbyRosterPanel.field_Bb, MassPoisonEvent.field_r, MartyrDefeatAnimation.field_j[var2], AirstrikeAnimation.field_D[var2], ArrayWidgetContainer.field_A[var2], InsanoSauceSpecial.field_s[var2], var5);
        }
        var3Lifetime1 = 60 / ((-56 - param0) / 46);
        CreaturePartAnimationReference.releaseStatics(-18073);
        return var1;
    }

    final boolean advanceBacteriumAnimation(boolean param0) {
        if (!param0) {
          return true;
        }
        int fieldTemp$0 = this.field_g + 1;
        this.field_g = this.field_g + 1;
        if (!(fieldTemp$0 <= this.getFoodContactAnimationDuration(2))) {
          return true;
        }
        if (this.field_g == 1) {
          this.field_f.field_v.setCreatureAnimationState((byte) 23, this.field_f.field_g.field_o.field_b, 17);
        }
        return false;
    }

    private final int getFoodContactAnimationDuration(int param0) {
        int var2 = -23 / ((param0 - 86) / 32);
        return 50;
    }

    final static void showLoginDialog(byte param0, boolean param1, boolean param2, String param3) {
        try {
          if (param0 != -6) {
            field_j = (Sprite[]) null;
          }
          InsanoSauceSpecial.resetLobbyChatFilters(false);
          DirectionalCreatureSpriteReveal.field_m.closeAllDialogs((byte) -66);
          FridgeScreen.field_e = new LoginPanel(IncomingSpecial.field_p, (String) null, CreaturePartTransform.field_i, param2, param1);
          ClientSurfaceAndLobbyLabels.field_l = new StandardContentDialog(DirectionalCreatureSpriteReveal.field_m, FridgeScreen.field_e);
          DirectionalCreatureSpriteReveal.field_m.showDialog((UiWidget) (ClientSurfaceAndLobbyLabels.field_l), (byte) 63);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vma.F(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    BacteriumFoodContactAnimation(FridgeCreature param0, FridgeFoodItem param1) {
        try {
          this.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vma.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void showLoginDialogWithIntGuard(int param0, boolean param1, boolean param2, String param3) {
        try {
          if (param0 != -6) {
            field_j = (Sprite[]) null;
          }
          InsanoSauceSpecial.resetLobbyChatFilters(false);
          DirectionalCreatureSpriteReveal.field_m.closeAllDialogs((byte) -66);
          FridgeScreen.field_e = new LoginPanel(IncomingSpecial.field_p, (String) null, CreaturePartTransform.field_i, param2, param1);
          ClientSurfaceAndLobbyLabels.field_l = new StandardContentDialog(DirectionalCreatureSpriteReveal.field_m, FridgeScreen.field_e);
          DirectionalCreatureSpriteReveal.field_m.showDialog((UiWidget) (ClientSurfaceAndLobbyLabels.field_l), (byte) 63);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vma.F(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }
}
