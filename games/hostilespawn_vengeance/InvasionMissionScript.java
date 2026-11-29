/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InvasionMissionScript extends MissionScript {
    static RgbSprite field_p;
    static FrameTimer field_v;
    private GridPoint field_f;
    private GridPoint[] field_x;
    static RgbSprite[] field_h;
    static SceneryObject[] field_w;
    static RgbSprite[] field_e;
    static String[] field_j;
    static int field_g;
    static String field_u;
    private GridPoint[] field_k;
    static int field_s;
    private ObjectiveWaypointIndicator[] field_d;
    private ObjectiveWaypointIndicator[] field_q;
    private MissionTextPrompt field_r;
    private int field_n;
    private boolean[] field_t;
    private int field_m;
    private boolean field_l;
    private MissionTextPrompt field_o;
    private SceneryObject field_i;

    final boolean drawMarkersAndAllowDefaultOverlay(int param0) {
        int var2;
        int var3;
        int var4;
        int var3Lifetime1;
        var4 = HostileSpawn.field_I ? 1 : 0;
        var2 = -51 % ((param0 - 38) / 53);
        var3 = StatefulWidgetRenderer.field_t;
        if (var3 == 15) {
          for (var3 = 0; var3 < this.field_x.length; var3++) {
            if (null != this.field_x[var3]) {
              this.field_d[var3].drawWaypoint((byte) -46);
            }
          }
          return false;
        }
        if (var3 != 16) {
          return true;
        }
        for (var3Lifetime1 = 0; this.field_k.length > var3Lifetime1; var3Lifetime1++) {
          if (!this.field_t[var3Lifetime1]) {
            this.field_q[var3Lifetime1].drawWaypoint((byte) -46);
          }
        }
        return false;
    }

    final void onMissionPickupCollected(int param0, WorldObject param1) {
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5_int = 0;
        GridPoint var5 = null;
        int var6 = 0;
        int var7 = 0;
        var7 = HostileSpawn.field_I ? 1 : 0;
        try {
          var3_int = 108 / ((36 - param0) / 63);
          if (param1.field_h == 3) {
            var4 = -1;
            var5_int = 0;
            while (true) {
              if (var5_int < this.field_x.length) {
                if (this.field_x[var5_int] != null &&
                  this.field_x[var5_int].hasSameCoordinates(param1.field_j, -119)) {
                  var4 = var5_int;
                } else {
                  var5_int++;
                  continue;
                }
              }
              boolean decompiledFrameRemainder0 = true;
              ImageProducerRasterBuffer.field_p = ImageProducerRasterBuffer.field_p + 1;
              if (this.field_m + ImageProducerRasterBuffer.field_p >= 3 &&
                15 == StatefulWidgetRenderer.field_t) {
                CrossfadingMidiPcmStream.selectObjectiveWaypoint(16, 1);
                LabeledWidgetContainer.field_E.setCoordinates(-1, 8360, -1);
                var5 = this.field_x[var4];
                this.field_o.field_a = 1;
                var6 = var4;
                if (var6 != 0 &&
                  var6 != 2) {
                  if (var6 == 1) {
                    this.field_o.field_d = 24 * var5.field_g + 48;
                    this.field_o.field_l = -100 + 24 * var5.field_e;
                  } else {
                    if ((var6 == 3)) {
                      this.field_o.field_d = -this.field_o.field_h + (var5.field_g - 2) * 24;
                      this.field_o.field_l = 24 * var5.field_e - 100;
                    }
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  this.field_o.field_l = 24 * var5.field_e - 100;
                  this.field_o.field_d = -this.field_o.field_h + 24 * (var5.field_g - 2);
                }
              }
              if (0 > var4) {
                break;
              }
              this.field_x[var4] = null;
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_26_0 = var3;
          stackIn_26_1 = new StringBuilder().append("vj.S(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    final void onMissionEnded(int param0) {
        if (!this.field_l) {
          LinkTextWidgetRenderer.unlockAchievement(228, (byte) 38, 27);
        }
        if (param0 != 0) {
          field_h = (RgbSprite[]) null;
        }
    }

    final String getMissionBriefingText(boolean param0) {
        int var2;
        if (param0) {
          InvasionMissionScript.sleepMillis(85L, (byte) 61);
        }
        var2 = StatefulWidgetRenderer.field_t;
        if (var2 == 15) {
          return PlanetsideMissionScript.field_n;
        }
        if (var2 == 16) {
          return GameMenuInputDispatcher.field_c;
        }
        return NameSuggestionsPanel.field_L;
    }

    final static byte[] loadNamedMessageData(String param0, int param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 24) {
            field_s = -91;
          }
          stackIn_3_0 = ReflectionCheckPacketReader.field_b.getFileByName(param0, "", param1 ^ 24);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("vj.I(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final void drawMissionPrompts(byte param0) {
        int var3;
        int var4;
        GridPoint var5;
        var4 = HostileSpawn.field_I ? 1 : 0;
        var5 = TextHotspotBounds.field_m[0].field_j;
        if (this.field_o.field_a == 1) {
          if (this.field_o.drawIfVisible((byte) -65)) {
            if (this.field_o.field_l + this.field_o.field_m > var5.field_e * 24 - 96) {
              if (24 * (2 + var5.field_e) < this.field_o.field_l) {
                this.field_o.field_a = 2;
              } else {
                if (this.field_o.field_d <= 24 * var5.field_g &&
                  24 * var5.field_g <= this.field_o.field_h + this.field_o.field_d) {
                  this.field_o.field_a = 2;
                }
              }
            } else {
              this.field_o.field_a = 2;
            }
          } else {
            this.field_o.field_a = 2;
          }
        }
        this.field_r.drawActivePromptOrMarkOffscreen(-127);
        if (this.field_m + ImageProducerRasterBuffer.field_p > 0) {
          SoftwareRasterizer.fillRectangleAlpha(100, 40, 90, 20, 0, 128);
          SoftwareRasterizer.drawRectangleOutline(100, 40, 90, 20, 16776960);
          MissionMap.field_A.drawString(InteractiveWidget.field_z + ImageProducerRasterBuffer.field_p, 105, 55, 16776960, -1);
        }
        var3 = 81 / ((-48 - param0) / 38);
        if (this.field_m > 0 ||
          StatefulWidgetRenderer.field_t == 16) {
          SoftwareRasterizer.fillRectangleAlpha(410, 40, 140, 20, 0, 128);
          SoftwareRasterizer.drawRectangleOutline(410, 40, 140, 20, 16776960);
          MissionMap.field_A.drawString(KeyboardInput.field_a + this.field_m, 415, 55, 16776960, -1);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_j = null;
        field_u = null;
        field_w = null;
        field_v = null;
        field_h = null;
        field_e = null;
        field_p = null;
        if (param0 != 140) {
          InvasionMissionScript.clearStaticReferences(39);
        }
    }

    final static void sleepMillis(long param0, byte param1) {
        if (param1 != -49) {
          return;
        }
        if (param0 <= 0L) {
          return;
        }
        if (0L != param0 % 10L) {
          PlanetsideMissionScript.sleepIgnoringInterrupts(207, param0);
        } else {
          PlanetsideMissionScript.sleepIgnoringInterrupts(207, param0 - 1L);
          PlanetsideMissionScript.sleepIgnoringInterrupts(207, 1L);
        }
    }

    final void updateMission(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        GridPoint var3;
        GridPoint var4_ref_oc;
        int var4;
        int var5_int;
        GridPoint var5;
        int var6_int;
        WorldEntity var6;
        int var7;
        int var8;
        int var9;
        WorldEntity var10;
        int var4Lifetime1;
        int var5_intLifetime1;
        var7 = HostileSpawn.field_I ? 1 : 0;
        var10 = TextHotspotBounds.field_m[0];
        var3 = var10.field_j;
        if (this.field_i != null) {
          this.field_i.field_j.copyCoordinatesFrom((byte) 46, var3);
          this.field_i.field_l.setCoordinates(var10.field_l.field_a - 0.5, var10.field_l.field_f - 0.5, param0 ^ -2);
          this.field_i.field_c = var10.field_c;
          if (!(32.0 > var10.field_c) &&
            !(var10.field_c > 224.0)) {
            if (var10.field_c < 96.0) {
              this.field_i.field_c = 64.0;
            } else if (!(var10.field_c < 160.0)) {
              this.field_i.field_c = 192.0;
            } else {
              this.field_i.field_c = 128.0;
            }
          } else {
            this.field_i.field_c = 0.0;
          }
          this.field_i.field_l.offsetAlongHeading(25, (byte) 94, var10.field_c);
          this.field_i.normalizeSubtilePosition((byte) 117);
        }
        if (ImageProducerRasterBuffer.field_p > 1) {
          this.field_l = true;
        }
        if (this.field_n >= 0 &&
          WeightedObjectCache.field_i != ClientLookupTables.field_d) {
          this.field_i = null;
          this.field_m = this.field_m + 1;
          ImageProducerRasterBuffer.field_p = ImageProducerRasterBuffer.field_p - 1;
          this.field_t[this.field_n] = true;
          if (this.field_m == 3) {
            CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
            LabeledWidgetContainer.field_E.copyCoordinatesFrom((byte) 46, this.field_f);
            var4_ref_oc = this.field_k[this.field_n];
            this.field_r.field_a = 1;
            var5_int = this.field_n;
            if (0 != var5_int) {
              if (var5_int == 1) {
                this.field_r.field_l = -100 + var4_ref_oc.field_e * 24;
                this.field_r.field_d = 24 * (3 + var4_ref_oc.field_g);
              } else {
                if (var5_int == 2) {
                  this.field_r.field_l = var4_ref_oc.field_e * 24 - 100;
                  this.field_r.field_d = -this.field_r.field_h + (var4_ref_oc.field_g * 24 - 72);
                }
              }
            } else {
              this.field_r.field_d = 24 * var4_ref_oc.field_g - 96 - this.field_r.field_h;
              this.field_r.field_l = 24 * var4_ref_oc.field_e;
            }
          }
          if (MenuWidget.field_D == 0) {
            MenuWidget.field_D = 15000;
            AccountNameAvailabilityValidator.field_o = true;
          }
          this.field_n = -1;
        }
        if (~this.field_n > param0 &&
          ImageProducerRasterBuffer.field_p > 0 && (StatefulWidgetRenderer.field_t == 15 ||
          StatefulWidgetRenderer.field_t == 16)) {
          var8 = 0;
          var5_intLifetime1 = var8;
          while (this.field_k.length > var8) {
            if (!this.field_t[var8]) {
              var4 = SocketArchiveNetworkClient.manhattanDistance(var3, (byte) -102, this.field_k[var8]);
              if (var4 < 2) {
                var6_int = (int)ProxySocketFactory.getHeadingBetweenPoints((double)var3.field_e, (double)this.field_k[var8].field_e, param0 + 17, (double)var3.field_g, (double)this.field_k[var8].field_g);
                this.field_n = var8;
                LoginCredentials.startScriptedPlayerSequence((double)(this.field_k[var8].field_e + 1), 0, (double)(this.field_k[var8].field_g + 1), true, var6_int);
                this.field_i = new SceneryObject(AccountSessionSnapshot.field_a, var3, 230, MissionSelectionAndResourceAccess.field_c, 0, false);
                this.field_i.field_c = var10.field_c;
                fieldTemp$0 = DualLinkNode.field_o;
                DualLinkNode.field_o = DualLinkNode.field_o + 1;
                field_w[fieldTemp$0] = this.field_i;
              }
            }
            var8++;
          }
        }
        if ((31 & ReflectionCheckRequest.field_u) == 0) {
          var9 = 0;
          var4Lifetime1 = var9;
          while (var9 < this.field_k.length) {
            var5 = this.field_k[var9];
            if (ScoreLookupAndRoutefindingState.field_c[var5.getClampedTileIndex(-4)] > 0 && (!(var3.field_e - 20 <= var5.field_e) ||
              !(20 + var3.field_e >= var5.field_e) ||
              !(var5.field_g >= -17 + var3.field_g) ||
              !(var5.field_g <= 17 + var3.field_g))) {
              var6 = new WorldEntity(var5, 18, MissionSelectionAndResourceAccess.field_c);
              var6.field_M = 0;
              var6.field_n = true;
              fieldTemp$1 = ProxySocketFactory.field_j;
              ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
              TextHotspotBounds.field_m[fieldTemp$1] = var6;
            }
            var9++;
          }
        }
        super.updateMission(-1);
    }

    final void initializeMission(int param0) {
        int[] var2;
        int var3;
        int var4;
        int var5;
        int[] var6;
        int[] var7;
        int[] var8;
        int var4Lifetime1;
        int[] var6Lifetime1;
        int[] var6Lifetime2;
        var5 = HostileSpawn.field_I ? 1 : 0;
        var8 = AccountSessionSnapshot.field_a.field_v;
        var7 = var8;
        var6 = var7;
        var2 = var6;
        this.field_f = new GridPoint(var8[0], var8[1]);
        var3 = 0;
        for (var4 = 0; var4 < AccountValidationError.field_a; var4++) {
          if (DestructibleTileSupport.field_b[var4].field_i == 2 &&
            DestructibleTileSupport.field_b[var4].field_h == 3) {
            this.field_x[var3] = new GridPoint(DestructibleTileSupport.field_b[var4].field_j);
            this.field_d[var3] = new ObjectiveWaypointIndicator(this.field_x[var3]);
            var3++;
          }
        }
        var6Lifetime1 = var2;
        var4Lifetime1 = 0;
        while (true) {
          var6Lifetime2 = var2;
          if (var4Lifetime1 < 3) {
            this.field_k[var4Lifetime1] = new GridPoint(var6Lifetime2[10 + 2 * var4Lifetime1], var6Lifetime2[2 * (5 + var4Lifetime1) + 1]);
            this.field_q[var4Lifetime1] = new ObjectiveWaypointIndicator(this.field_k[var4Lifetime1]);
            var4Lifetime1++;
            continue;
          }
          break;
        }
        ImageProducerRasterBuffer.field_p = 0;
        this.field_n = -1;
        this.field_m = 0;
        this.field_o = new MissionTextPrompt(CrossfadingMidiPcmStream.field_E, 0, 0, 200);
        this.field_r = new MissionTextPrompt(CanvasInputAndScoreSubmissionSupport.field_b, param0, 0, 200);
        this.field_l = false;
        CrossfadingMidiPcmStream.selectObjectiveWaypoint(15, 1);
        LabeledWidgetContainer.field_E.setCoordinates(-1, 8360, -1);
        return;
    }

    public InvasionMissionScript() {
        this.field_x = new GridPoint[4];
        this.field_k = new GridPoint[3];
        this.field_d = new ObjectiveWaypointIndicator[this.field_x.length];
        this.field_q = new ObjectiveWaypointIndicator[this.field_k.length];
        this.field_t = new boolean[3];
    }

    static {
        field_g = 2;
        field_u = "You have 1 unread message!";
        field_j = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
    }
}
