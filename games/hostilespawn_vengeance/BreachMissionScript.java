/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BreachMissionScript extends MissionScript {
    private MissionTextPrompt[] field_i;
    static int field_q;
    private ObjectiveWaypointIndicator[] field_k;
    static RgbSprite field_d;
    private boolean field_o;
    static RgbSprite field_l;
    static int[] field_r;
    private GridPoint[] field_m;
    private GridPoint[] field_e;
    private GridPoint[] field_h;
    private MissionTextPrompt[] field_p;
    static String field_f;
    static RgbSprite field_j;
    static float field_n;
    private GridPoint field_g;

    final boolean drawMarkersAndAllowDefaultOverlay(int param0) {
        int var2;
        boolean stackIn_7_0 = false;
        var2 = -81 / ((38 - param0) / 53);
        if (9 == StatefulWidgetRenderer.field_t) {
          this.field_k[0].drawWaypoint((byte) -46);
          this.field_k[1].drawWaypoint((byte) -46);
          return false;
        }
        stackIn_7_0 = (TickedSliderWidget.field_N == 0) && (!this.field_o);
        return stackIn_7_0;
    }

    final void drawMissionPrompts(byte param0) {
        int var2 = 0;
        int var3;
        int var4;
        var4 = HostileSpawn.field_I ? 1 : 0;
        var3 = -74 / ((param0 + 48) / 38);
        for (var2 = 0; var2 < 2; var2++) {
          if (this.field_p[var2].field_l > 0) {
            if (!this.field_p[var2].drawIfVisible((byte) -87) &&
              !AccountSessionSnapshot.field_a.field_e[this.field_m[var2].getClampedTileIndex(-4)]) {
              this.field_p[var2].field_l = -1;
            } else {
              if (AccountSessionSnapshot.field_a.field_e[this.field_m[var2].getClampedTileIndex(-4)] &&
                TextHotspotBounds.field_m[0].field_j.field_g > this.field_m[var2].field_g + 1) {
                this.field_p[var2].field_l = -1;
              }
            }
          }
          if (0 < this.field_i[var2].field_l &&
            TickedSliderWidget.field_N == 0 &&
            !this.field_o &&
            !this.field_i[var2].drawIfVisible((byte) -54)) {
            this.field_i[var2].field_l = -1;
          }
        }
    }

    final void updateMission(int param0) {
        int var9_int = 0;
        int var10 = 0;
        int stackIn_19_0 = 0;
        int stackIn_28_0 = 0;
        double stackIn_30_0 = 0.0;
        int stackIn_31_1 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        GridPoint var9;
        int var11;
        WorldEntity var12;
        int var3Lifetime1;
        int var4Lifetime1;
        var11 = HostileSpawn.field_I ? 1 : 0;
        if (param0 != -1) {
          this.field_g = (GridPoint) null;
        }
        var12 = TextHotspotBounds.field_m[0];
        var3 = 0;
        scanLoop1: while (true) {
          if (var3 < 2) {
            if (0 == this.field_p[var3].field_l) {
              var4 = this.field_m[var3].getClampedTileIndex(param0 - 3);
              if (AccountSessionSnapshot.field_a.field_e[var4]) {
                this.field_p[var3].field_l = -100 + 24 * this.field_m[var3].field_e;
                this.field_p[var3].field_d = 48 + this.field_m[var3].field_g * 24;
                this.field_p[-var3 + 1].field_l = -1;
                break scanLoop1;
              }
            }
            var3++;
            continue;
          }
          break;
        }
        if (9 == StatefulWidgetRenderer.field_t) {
          for (var3Lifetime1 = 0; 2 > var3Lifetime1; var3Lifetime1++) {
            stackIn_19_0 = this.field_e[var3Lifetime1].field_e;
            if (stackIn_19_0 >= 0) {
              var4Lifetime1 = SocketArchiveNetworkClient.manhattanDistance(var12.field_j, (byte) -78, this.field_e[var3Lifetime1]);
              if (var4Lifetime1 < 2) {
                stackIn_28_0 = (this.field_e[1 - var3Lifetime1].field_e >= 0) ? 0 : 1;
                var5 = stackIn_28_0;
                stackIn_30_0 = (double)(this.field_e[var3Lifetime1].field_e + 1);
                if (var5 == 0) {
                  stackIn_31_1 = 0;
                } else {
                  stackIn_31_1 = 1;
                }
                LoginCredentials.startScriptedPlayerSequence(stackIn_30_0, stackIn_31_1, (double)this.field_e[var3Lifetime1].field_g + 0.5, true, 0);
                this.field_e[var3Lifetime1].field_e = -1;
                this.field_o = true;
                var6 = this.field_h[var3Lifetime1].getClampedTileIndex(param0 ^ 3);
                AccountSessionSnapshot.field_a.field_c[var6 + AccountSessionSnapshot.field_a.field_d] = 4;
                AccountSessionSnapshot.field_a.field_c[-AccountSessionSnapshot.field_a.field_d + var6] = 4;
                AccountSessionSnapshot.field_a.field_c[var6] = 4;
                CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
                LabeledWidgetContainer.field_E.copyCoordinatesFrom((byte) 46, this.field_g);
                this.field_i[var3Lifetime1].field_l = 24 * var12.field_j.field_e - 100;
                this.field_i[var3Lifetime1].field_d = var12.field_j.field_g * 24 - 98;
                if (var3Lifetime1 == 0) {
                  var7 = this.field_h[2].getClampedTileIndex(-4) - AccountSessionSnapshot.field_a.field_d * 2;
                  var8 = -(AccountSessionSnapshot.field_a.field_d * 2) + var6;
                  for (var9_int = -2; var9_int <= 1; var9_int++) {
                    for (var10 = -6; var10 <= 4; var10++) {
                      AccountSessionSnapshot.field_a.field_c[var8 + var10] = AccountSessionSnapshot.field_a.field_c[var7 + var10];
                      AccountSessionSnapshot.field_a.field_y[var10 + var8] = AccountSessionSnapshot.field_a.field_y[var7 + var10];
                      AccountSessionSnapshot.field_a.field_B[var8 + var10] = AccountSessionSnapshot.field_a.field_B[var7 + var10];
                      AccountSessionSnapshot.field_a.field_e[var8 + var10] = AccountSessionSnapshot.field_a.field_e[var10 + var7];
                      AccountSessionSnapshot.field_a.field_o[var10 + var8] = AccountSessionSnapshot.field_a.field_o[var7 + var10];
                    }
                    var8 = var8 + AccountSessionSnapshot.field_a.field_d;
                    var7 = var7 + AccountSessionSnapshot.field_a.field_d;
                  }
                  var9 = new GridPoint(this.field_h[var3Lifetime1]);
                  TextHotspotBounds.field_m[ProxySocketFactory.field_j] = new WorldEntity(var9, 2, MissionSelectionAndResourceAccess.field_c);
                  var9.field_g = var9.field_g - 1;
                  var9.field_e = var9.field_e - 1;
                  ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
                  TextHotspotBounds.field_m[ProxySocketFactory.field_j] = new WorldEntity(var9, 2, MissionSelectionAndResourceAccess.field_c);
                  var9.field_e = var9.field_e + 2;
                  ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
                  var9.field_g = var9.field_g - 1;
                  TextHotspotBounds.field_m[ProxySocketFactory.field_j] = new WorldEntity(var9, 2, MissionSelectionAndResourceAccess.field_c);
                  var9.field_g = var9.field_g + 3;
                  var9.field_e = var9.field_e - 3;
                  ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
                  TextHotspotBounds.field_m[ProxySocketFactory.field_j] = new WorldEntity(var9, 2, MissionSelectionAndResourceAccess.field_c);
                  ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
                } else {
                  AccountSessionSnapshot.field_a.field_c[AccountSessionSnapshot.field_a.field_d + var6] = 4;
                  AccountSessionSnapshot.field_a.field_c[-AccountSessionSnapshot.field_a.field_d + var6] = 4;
                  InvasionMissionScript.field_w[DualLinkNode.field_o] = new SceneryObject(AccountSessionSnapshot.field_a, this.field_h[var3Lifetime1], 147, MissionSelectionAndResourceAccess.field_c, 0, false);
                  DualLinkNode.field_o = DualLinkNode.field_o + 1;
                }
              }
            }
          }
        }
        if (this.field_o &&
          WeightedObjectCache.field_i != ClientLookupTables.field_d) {
          this.field_o = false;
          TickedSliderWidget.field_N = 150;
        }
        if (0 == StatefulWidgetRenderer.field_t) {
          super.updateMission(-1);
        }
        return;
    }

    final static AccountServiceResult createAccountErrorResult(int param0, int param1, String param2) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new AccountServiceResult(false);
          if (param1 != -10) {
            field_n = -0.3971230387687683f;
          }
          var3.message = param2;
          var3.statusCode = param0;
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("an.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void initializeMission(int param0) {
        int var2 = 0;
        int var3 = HostileSpawn.field_I ? 1 : 0;
        int var2Lifetime1;
        this.field_g = new GridPoint(AccountSessionSnapshot.field_a.field_v[param0], AccountSessionSnapshot.field_a.field_v[1]);
        this.field_e = new GridPoint[2];
        this.field_e[0] = new GridPoint(AccountSessionSnapshot.field_a.field_v[2], AccountSessionSnapshot.field_a.field_v[3]);
        this.field_e[1] = new GridPoint(AccountSessionSnapshot.field_a.field_v[4], AccountSessionSnapshot.field_a.field_v[5]);
        this.field_k[0] = new ObjectiveWaypointIndicator(this.field_e[0]);
        this.field_k[1] = new ObjectiveWaypointIndicator(this.field_e[1]);
        this.field_h = new GridPoint[3];
        this.field_h[0] = new GridPoint(AccountSessionSnapshot.field_a.field_v[6], AccountSessionSnapshot.field_a.field_v[7]);
        this.field_h[1] = new GridPoint(AccountSessionSnapshot.field_a.field_v[8], AccountSessionSnapshot.field_a.field_v[9]);
        this.field_h[2] = new GridPoint(AccountSessionSnapshot.field_a.field_v[14], AccountSessionSnapshot.field_a.field_v[15]);
        this.field_m = new GridPoint[2];
        this.field_m[0] = new GridPoint(AccountSessionSnapshot.field_a.field_v[10], AccountSessionSnapshot.field_a.field_v[11]);
        this.field_m[1] = new GridPoint(AccountSessionSnapshot.field_a.field_v[12], AccountSessionSnapshot.field_a.field_v[13]);
        this.field_p = new MissionTextPrompt[2];
        for (var2 = 0; var2 < 2; var2++) {
          this.field_p[var2] = new MissionTextPrompt(MissionBriefingScreen.field_l, 0, 0, 200, false);
          this.field_p[var2].field_l = 0;
        }
        this.field_i = new MissionTextPrompt[2];
        for (var2Lifetime1 = 0; var2Lifetime1 < 2; var2Lifetime1++) {
          this.field_i[var2Lifetime1] = new MissionTextPrompt(RadialSelectorRenderer.field_f, 0, 0, 200, false);
        }
        CrossfadingMidiPcmStream.selectObjectiveWaypoint(9, 1);
        LabeledWidgetContainer.field_E.setCoordinates(-1, 8360, -1);
        this.field_o = false;
    }

    final String getMissionBriefingText(boolean param0) {
        int var2;
        if (param0) {
          return (String) null;
        }
        var2 = StatefulWidgetRenderer.field_t;
        if (var2 == 9) {
          return SocketArchiveNetworkClient.field_u;
        }
        if (var2 == 0) {
          return ActiveMissionAndAudioState.field_a;
        }
        return null;
    }

    final void onMissionEnded(int param0) {
        if (!BinarySubmissionAndPickupResources.field_h) {
          LinkTextWidgetRenderer.unlockAchievement(232, (byte) -123, 23);
        }
        if (param0 != 0) {
          String var3 = (String) null;
          BreachMissionScript.createAccountErrorResult(84, -101, (String) null);
        }
    }

    public static void resetDeclaredStaticState(int param0) {
        field_j = null;
        field_d = null;
        if (param0 != 2) {
          field_q = -117;
        }
        field_l = null;
        field_f = null;
        field_r = null;
    }

    final static int integerPower(byte param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_8_0 = 0;
        int stackIn_12_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          var3_int = 1;
          while (param2 > 1) {
            if (0 != (param2 & 1)) {
              var3_int = var3_int * param1;
            }
            param2 = param2 >> 1;
            param1 = param1 * param1;
          }
          if (param0 < 97) {
            stackIn_8_0 = 73;
            return stackIn_8_0;
          }
          if (param2 != 1) {
            return var3_int;
          }
          stackIn_12_0 = var3_int * param1;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var3), "an.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public BreachMissionScript() {
        this.field_k = new ObjectiveWaypointIndicator[2];
    }

    static {
        field_n = 0.0f;
        field_q = 20;
        field_r = new int[8];
        field_f = "to return to the normal view.";
        field_r[6] = 2;
        field_r[5] = 3;
        field_r[3] = 1;
        field_r[0] = -1;
        field_r[7] = 3;
        field_r[2] = 0;
        field_r[4] = 2;
        field_r[1] = 0;
    }
}
